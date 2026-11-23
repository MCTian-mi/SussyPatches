package dev.tianmi.sussypatches.core.mixin.bugfix.oredictcache;

import dev.tianmi.sussypatches.api.annotation.Implemented;
import gregtech.api.recipes.ingredients.GTRecipeOreInput;
import gregtech.common.CommonProxy;
import net.minecraftforge.fml.common.FMLCommonHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/// With JEI installed, GT leaves the ore dict ingredient refresh to its JEI plugin,
/// which is never registered on a dedicated server.
@Implemented(in = "https://github.com/GregTechCEu/GregTech/pull/2771")
@Mixin(value = CommonProxy.class, remap = false)
public abstract class CommonProxyMixin {

    @Inject(method = "onLoadComplete", at = @At("TAIL"))
    private void refreshOreInputsOnServer(CallbackInfo ci) {
        if (FMLCommonHandler.instance().getSide().isServer()) {
            GTRecipeOreInput.refreshStackCache();
        }
    }
}
