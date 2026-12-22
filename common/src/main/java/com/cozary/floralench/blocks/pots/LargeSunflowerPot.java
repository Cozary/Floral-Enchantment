package com.cozary.floralench.blocks.pots;

import com.cozary.floralench.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.JukeboxBlock;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Optional;

public class LargeSunflowerPot extends LargePottedBlock {
    public LargeSunflowerPot() {
        super("large_sunflower_pot", () -> Items.SUNFLOWER, () -> ModBlocks.LARGE_POT.get());
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!level.isClientSide()) {
            Optional<BlockPos> jukeboxPos = findNearestJukebox(level, pos);
            if (jukeboxPos.isPresent()) {
                BlockState jukeboxState = level.getBlockState(jukeboxPos.get());
                if (jukeboxState.is(Blocks.JUKEBOX) && jukeboxState.getValue(JukeboxBlock.HAS_RECORD) && jukeboxPos.get().closerThan(pos, 11.0D)) {
                    Direction facing = state.getValue(FACING);
                    level.setBlockAndUpdate(pos, ModBlocks.DANCING_SUNFLOWER.get().defaultBlockState().setValue(FACING, facing));
                }
            }
        }
    }

    private Optional<BlockPos> findNearestJukebox(ServerLevel level, BlockPos pos) {
        return BlockPos.betweenClosedStream(pos.offset(-11, 0, -11), pos.offset(11, 0, 11))
                .filter(blockPos -> level.getBlockState(blockPos).is(Blocks.JUKEBOX))
                .map(BlockPos::immutable)
                .findFirst();
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return true;
    }
}
