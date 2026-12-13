package com.fantasyfeudalism.building.mixin;

import com.fantasyfeudalism.building.RainMoss;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Block.class)
abstract class RainMossMixin {
    // Vanilla already samples the surface, including third-party vertical slabs.
    @Inject(method = "handlePrecipitation", at = @At("TAIL"))
    private void fantasyFeudalismRain(BlockState state, Level level, BlockPos pos,
                                       Biome.Precipitation type, CallbackInfo ci) {
        if (type == Biome.Precipitation.RAIN && level instanceof ServerLevel server) {
            RainMoss.tryGrow(server, pos, state);
        }
    }
}
