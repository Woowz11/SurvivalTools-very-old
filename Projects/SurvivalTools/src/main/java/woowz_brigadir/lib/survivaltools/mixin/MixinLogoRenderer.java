package woowz_brigadir.lib.survivaltools.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.LogoRenderer;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import woowz_brigadir.lib.survivaltools.hack.Private;

@Mixin(LogoRenderer.class)
public class MixinLogoRenderer {
    private static final ResourceLocation MINECRAFT_LOGO = ResourceLocation.withDefaultNamespace("textures/gui/title/minecraft.png");

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/client/gui/components/LogoRenderer;renderLogo(Lnet/minecraft/client/gui/GuiGraphics;IFI)V")
    private void renderLogo(GuiGraphics p_281856_, int p_281512_, float p_281290_, int p_282296_, CallbackInfo info) {
        info.cancel();

        LogoRenderer LR = (LogoRenderer)((Object)this);

        p_281856_.setColor(1.0F, 1.0F, 1.0F, Private.Get(LR,"keepLogoThroughFade",Boolean.class) ? 1.0F : p_281290_);
        RenderSystem.enableBlend();
        int $$4 = p_281512_ / 2 - 128;
        p_281856_.blit(MINECRAFT_LOGO, $$4, p_282296_, 0.0F, 0.0F, 256, 44, 256, 64);
        RenderSystem.disableBlend();
    }
}
