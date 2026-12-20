package net.hyper.chiseled.content.block;

import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AmethystSoundUtils;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.NonNull;

public class AmethystStairBlock extends StairBlock {
    public AmethystStairBlock(BlockState baseState, Properties properties) {
        super(baseState, properties);
    }

    protected void onProjectileHit(@NonNull Level level, @NonNull BlockState state, @NonNull BlockHitResult hitResult, @NonNull Projectile projectile) {
        AmethystSoundUtils.onProjectileHit(level, state, hitResult);
    }
}
