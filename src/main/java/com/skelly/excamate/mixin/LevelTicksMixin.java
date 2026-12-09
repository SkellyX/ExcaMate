package com.skelly.excamate.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.skelly.excamate.ExcaMateCascadePickup;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.ticks.LevelChunkTicks;
import net.minecraft.world.ticks.LevelTicks;
import net.minecraft.world.ticks.ScheduledTick;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.BiConsumer;

@Mixin(LevelTicks.class)
public abstract class LevelTicksMixin<T> {
    // Per scheduler. The full tick key includes its unique sub-tick order. Discarded ticks
    // (such as those unloaded with a chunk) lose attribution when their original key is GC'd.
    @Unique private final Map<ScheduledTick<T>, ServerPlayer> excamate$cascadeOwners = new WeakHashMap<>();

    @WrapOperation(method = "schedule", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/world/ticks/LevelChunkTicks;schedule(Lnet/minecraft/world/ticks/ScheduledTick;)V"))
    private void excamate$recordCascadeOwner(LevelChunkTicks<T> chunkTicks, ScheduledTick<T> tick, Operation<Void> schedule) {
        if (!chunkTicks.hasScheduledTick(tick.pos(), tick.type())) {
            ServerPlayer owner = ExcaMateCascadePickup.ownerForScheduledBlock(this, tick.type(), tick.pos());
            if (owner != null) excamate$cascadeOwners.put(tick, owner);
        }
        schedule.call(chunkTicks, tick);
    }

    @WrapOperation(method = "runCollectedTicks", at = @At(value = "INVOKE",
        target = "Ljava/util/function/BiConsumer;accept(Ljava/lang/Object;Ljava/lang/Object;)V"))
    private void excamate$runAttributedTick(BiConsumer<BlockPos, T> callback, Object pos, Object type,
                                           Operation<Void> run, @Local ScheduledTick<T> tick) {
        ServerPlayer owner = excamate$cascadeOwners.remove(tick);
        if (owner != null && tick.type() instanceof Block block
            && ((Object) owner.level().getBlockTicks()) == this && !owner.isRemoved()) {
            ExcaMateCascadePickup.duringBreak(owner, owner.level(), tick.pos(), block, () -> run.call(callback, pos, type));
        } else {
            run.call(callback, pos, type);
        }
    }
}
