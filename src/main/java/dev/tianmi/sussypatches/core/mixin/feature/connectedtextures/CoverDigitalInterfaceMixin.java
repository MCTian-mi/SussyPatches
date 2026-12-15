package dev.tianmi.sussypatches.core.mixin.feature.connectedtextures;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.tianmi.sussypatches.client.renderer.textures.ConnectedTextures;
import gregtech.common.covers.CoverDigitalInterface;
import net.minecraft.util.EnumFacing;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/// The background is a [gregtech.client.renderer.texture.cube.SimpleOverlayRenderer],
/// while the graph and text are drawn by a TESR right in front of it.
/// When the background is offset, the TESR has to follow, or it ends up behind the background.
///
/// @see SimpleOverlayRendererMixin
@Mixin(value = CoverDigitalInterface.class, remap = false)
public abstract class CoverDigitalInterfaceMixin {

    /// 10 layers of [gregtech.client.utils.RenderUtil#adjustTrans], same as the background
    @Unique
    private static final double sus$OFFSET = 10 * 0.0005;

    /// Written by chunk rebuild threads, read by the render thread
    @Unique
    private volatile boolean sus$backgroundOffset = false;

    @Inject(method = "renderCover", at = @At("HEAD"))
    private void recordOffset(CallbackInfo ci) {
        this.sus$backgroundOffset = ConnectedTextures.isVisualBaseContext();
    }

    @WrapOperation(method = "renderMetaTileEntity",
                   at = @At(value = "INVOKE",
                            target = "Lgregtech/client/utils/RenderUtil;moveToFace(DDDLnet/minecraft/util/EnumFacing;)V"))
    private void followBackground(double x, double y, double z, EnumFacing face, Operation<Void> method) {
        double offset = this.sus$backgroundOffset ? sus$OFFSET : 0;
        method.call(x + offset * face.getXOffset(),
                y + offset * face.getYOffset(),
                z + offset * face.getZOffset(), face);
    }
}
