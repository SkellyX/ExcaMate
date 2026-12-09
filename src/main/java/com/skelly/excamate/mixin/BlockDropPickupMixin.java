package com.skelly.excamate.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gamerules.GameRules;
import com.skelly.excamate.ExcaMateDropPickup;
import com.skelly.excamate.ExcaMateCascadePickup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.List;
import java.util.function.Consumer;

@Mixin(Block.class)
public abstract class BlockDropPickupMixin {
    @Redirect(
        method = "dropResources(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/entity/BlockEntity;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/item/ItemStack;)V",
        at = @At(value = "INVOKE", target = "Ljava/util/List;forEach(Ljava/util/function/Consumer;)V")
    )
    private static void excamate$pickUpBlockDrops(
        List<ItemStack> drops, Consumer<ItemStack> spawnDrop,
        BlockState state, Level level, BlockPos pos, BlockEntity blockEntity, Entity breaker, ItemStack tool
    ) {
        ServerPlayer player = null;
        if (level instanceof ServerLevel serverLevel && serverLevel.getGameRules().get(GameRules.BLOCK_DROPS)) {
            if (breaker instanceof ServerPlayer miner
                && ((ExcaMateDropPickup) miner.gameMode).excamate$shouldAutoPickupExcaMateDrops(state)) {
                player = miner;
            } else if (breaker == null) {
                player = ExcaMateCascadePickup.ownerForDrop(serverLevel, pos, state);
            }
        }
        if (player != null) {
            for (ItemStack drop : drops) {
                ItemStack remaining = drop.copy();
                player.getInventory().add(remaining);
                if (!remaining.isEmpty()) spawnDrop.accept(remaining);
            }
        } else {
            drops.forEach(spawnDrop);
        }
    }
}
