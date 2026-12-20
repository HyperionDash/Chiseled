package net.hyper.chiseled.content.block;

import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AmethystSoundUtils;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.NonNull;

public class AmethystWallBlock extends WallBlock {
    public AmethystWallBlock(Properties properties) {
        super(properties);
    }

    protected void onProjectileHit(@NonNull Level level, @NonNull BlockState state, @NonNull BlockHitResult hitResult, @NonNull Projectile projectile) {
        AmethystSoundUtils.onProjectileHit(level, state, hitResult);
    }
}
