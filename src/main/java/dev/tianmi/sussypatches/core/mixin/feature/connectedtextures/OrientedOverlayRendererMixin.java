package dev.tianmi.sussypatches.core.mixin.feature.connectedtextures;

import dev.tianmi.sussypatches.client.renderer.textures.ConnectedTextures;
import gregtech.client.renderer.texture.cube.OrientedOverlayRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

// A dirty workaround
@Mixin(value = OrientedOverlayRenderer.class, remap = false)
public abstract class OrientedOverlayRendererMixin {

    @ModifyArg(method = "renderOrientedState",
               at = @At(value = "INVOKE",
                        target = "Lgregtech/client/utils/RenderUtil;adjustTrans(Lcodechicken/lib/vec/Matrix4;Lnet/minecraft/util/EnumFacing;I)Lcodechicken/lib/vec/Matrix4;"))
    private int fixZFighting(int original) {
        return ConnectedTextures.isVisualBaseContext() ? 10 * original : original;
    }
}
