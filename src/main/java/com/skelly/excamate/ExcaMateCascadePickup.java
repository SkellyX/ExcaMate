package com.skelly.excamate;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.Supplier;

public final class ExcaMateCascadePickup {
    private record Source(ServerPlayer player, ServerLevel level, BlockPos pos, Block block) {}

    private static final ThreadLocal<Source> SOURCE = new ThreadLocal<>();

    private ExcaMateCascadePickup() {}

    public static <T> T duringBreak(ServerPlayer player, ServerLevel level, BlockPos pos, Block block, Supplier<T> action) {
        Source previous = SOURCE.get();
        SOURCE.set(new Source(player, level, pos, block));
        try {
            return action.get();
        } finally {
            if (previous == null) SOURCE.remove();
            else SOURCE.set(previous);
        }
    }

    public static ServerPlayer ownerForScheduledBlock(Object scheduler, Object target, BlockPos pos) {
        Source source = SOURCE.get();
        if (source == null || source.player() == null || !(target instanceof Block block)) return null;
        ServerLevel level = source.level();
        if (scheduler != level.getBlockTicks()) return null;
        if (pos.distManhattan(source.pos()) != 1 || !level.hasChunkAt(pos)) return null;
        BlockState state = level.getBlockState(pos);
        return state.is(block) && ExcaMateMiningRules.isCascadingPlantBlock(state) && !state.canSurvive(level, pos)
            ? source.player() : null;
    }

    public static ServerPlayer ownerForDrop(ServerLevel level, BlockPos pos, BlockState state) {
        Source source = SOURCE.get();
        if (source == null || source.level() != level || !source.pos().equals(pos) || !state.is(source.block())) {
            return null;
        }
        ServerPlayer player = source.player();
        var config = ExcaMate.config;
        return player != null && !player.isRemoved() && player.level() == level
            && config != null && config.autoPickup && !config.isAutoPickupBlockBlocked(state.getBlock()) ? player : null;
    }
}
