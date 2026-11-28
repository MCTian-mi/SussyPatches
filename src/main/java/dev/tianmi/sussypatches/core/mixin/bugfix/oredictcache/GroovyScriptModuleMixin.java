package dev.tianmi.sussypatches.core.mixin.bugfix.oredictcache;

import dev.tianmi.sussypatches.api.annotation.Implemented;
import gregtech.api.recipes.ingredients.GTRecipeOreInput;
import gregtech.integration.groovy.GroovyScriptModule;
import net.minecraftforge.fml.common.FMLCommonHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/// Same as {@link CommonProxyMixin}, for scripts that change the ore dict on /gs reload.
/// The target only exists when GroovyScript is loaded, hence require = 0.
@Implemented(in = "https://github.com/GregTechCEu/GregTech/pull/2771")
@Mixin(value = GroovyScriptModule.class, remap = false)
public abstract class GroovyScriptModuleMixin {

    @Inject(method = "afterScriptLoad", at = @At("TAIL"), require = 0)
    private static void refreshOreInputsOnServer(CallbackInfo ci) {
        if (FMLCommonHandler.instance().getSide().isServer()) {
            GTRecipeOreInput.refreshStackCache();
        }
    }
}
