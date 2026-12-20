package net.hyper.chiseled.mixin.improvedBlockConnections;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hyper.chiseled.ChiseledConfig;
import net.hyper.chiseled.reference.tag.ChiseledBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(IronBarsBlock.class)
public class IronBarsBlockMixin {
    @ModifyReturnValue(method = "attachsTo", at = @At("TAIL"))
    private boolean chiseled$attachToFences(boolean original, BlockState state, boolean faceSolid) {
        return original || (ChiseledConfig.improvedBlockConnections && ChiseledConfig.improvedBarConnections && ChiseledConfig.improvedFenceConnections && (state.is(ChiseledBlockTags.FENCES)));
    }
    @WrapOperation(method = {"getStateForPlacement", "updateShape"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;isFaceSturdy(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Z"))
    private boolean chiseled$attachToChains(BlockState state, BlockGetter level, BlockPos pos, Direction side, Operation<Boolean> original) {
        return original.call(state, level, pos, side) || (ChiseledConfig.improvedBlockConnections && ChiseledConfig.improvedBarConnections && ChiseledConfig.improvedChainConnections && (state.is(ChiseledBlockTags.CHAINS)) && state.getValue(BlockStateProperties.AXIS) == side.getAxis());
    }
    @WrapOperation(method = {"getStateForPlacement", "updateShape"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;isFaceSturdy(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Z"))
    private boolean chiseled$attachToRods(BlockState state, BlockGetter level, BlockPos pos, Direction side, Operation<Boolean> original) {
        return original.call(state, level, pos, side) || (ChiseledConfig.improvedBlockConnections && ChiseledConfig.improvedBarConnections && ChiseledConfig.improvedRodConnections && (state.is(ChiseledBlockTags.RODS)) && (state.getValue(BlockStateProperties.FACING) == side.getOpposite() || state.getValue(BlockStateProperties.FACING) == Direction.get(side.getAxisDirection(), side.getAxis())));
    }
    @WrapOperation(method = {"getStateForPlacement", "updateShape"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;isFaceSturdy(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Z"))
    private boolean chiseled$attachToWallSigns(BlockState state, BlockGetter level, BlockPos pos, Direction side, Operation<Boolean> original) {
        return original.call(state, level, pos, side) || (ChiseledConfig.improvedBlockConnections && ChiseledConfig.improvedBarConnections && ChiseledConfig.improvedSignConnections && (state.getBlock() instanceof WallSignBlock && state.getValue(WallSignBlock.FACING) == side.getOpposite()));
    }
}
