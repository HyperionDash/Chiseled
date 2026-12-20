package net.hyper.chiseled.mixin.improvedBlockConnections;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.hyper.chiseled.ChiseledConfig;
import net.hyper.chiseled.reference.tag.ChiseledBlockTags;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(WallBlock.class)
public class WallBlockMixin {
    @ModifyReturnValue(method = "connectsTo", at = @At("TAIL"))
    private boolean chiseled$connectsToBars(boolean original, BlockState state, boolean faceSolid, Direction direction) {
        return original || (ChiseledConfig.improvedBlockConnections && ChiseledConfig.improvedWallConnections && ChiseledConfig.improvedBarConnections && (state.is(ChiseledBlockTags.BARS)));
    }
    @ModifyReturnValue(method = "connectsTo", at = @At("TAIL"))
    private boolean chiseled$connectsToFences(boolean original, BlockState state, boolean faceSolid, Direction direction) {
        return original || (ChiseledConfig.improvedBlockConnections && ChiseledConfig.improvedWallConnections && ChiseledConfig.improvedFenceConnections && (state.is(ChiseledBlockTags.FENCES)));
    }
    @ModifyReturnValue(method = "connectsTo", at = @At("TAIL"))
    private boolean chiseled$connectsToChains(boolean original, BlockState state, boolean faceSolid, Direction direction) {
        return original || (ChiseledConfig.improvedBlockConnections && ChiseledConfig.improvedWallConnections && ChiseledConfig.improvedChainConnections && (state.is(ChiseledBlockTags.CHAINS)) && state.getValue(BlockStateProperties.AXIS) == direction.getAxis());
    }
    @ModifyReturnValue(method = "connectsTo", at = @At("TAIL"))
    private boolean chiseled$connectsToRods(boolean original, BlockState state, boolean faceSolid, Direction direction) {
        return original || (ChiseledConfig.improvedBlockConnections && ChiseledConfig.improvedWallConnections && ChiseledConfig.improvedRodConnections && (state.is(ChiseledBlockTags.RODS)) && (state.getValue(BlockStateProperties.FACING) == direction.getOpposite() || state.getValue(BlockStateProperties.FACING) == Direction.get(direction.getAxisDirection(), direction.getAxis())));
    }
    @ModifyReturnValue(method = "connectsTo", at = @At("TAIL"))
    private boolean chiseled$connectsToSigns(boolean original, BlockState state, boolean faceSolid, Direction direction) {
        return original || (ChiseledConfig.improvedBlockConnections && ChiseledConfig.improvedWallConnections && ChiseledConfig.improvedSignConnections && (state.getBlock() instanceof WallSignBlock && state.getValue(WallSignBlock.FACING) == direction.getOpposite()));
    }
}
