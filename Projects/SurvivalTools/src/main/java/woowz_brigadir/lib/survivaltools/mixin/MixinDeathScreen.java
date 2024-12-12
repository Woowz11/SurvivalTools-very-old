package woowz_brigadir.lib.survivaltools.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import woowz_brigadir.lib.survivaltools.hack.Private;

@Mixin(DeathScreen.class)
public class MixinDeathScreen extends Screen {

    private static final ResourceLocation DRAFT_REPORT_SPRITE = ResourceLocation.withDefaultNamespace("icon/draft_report");

    protected MixinDeathScreen(Component p_96550_) {
        super(p_96550_);
    }

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/client/gui/screens/DeathScreen;render(Lnet/minecraft/client/gui/GuiGraphics;IIF)V")
    private void render(GuiGraphics p_283488_, int p_283551_, int p_283002_, float p_281981_, CallbackInfo info) {
        info.cancel();

        DeathScreen DS = (DeathScreen)((Object)this);

        super.render(p_283488_, p_283551_, p_283002_, 10);
        p_283488_.pose().pushPose();
        p_283488_.pose().scale(2.0F, 2.0F, 2.0F);
        p_283488_.drawCenteredString(this.font, this.title, this.width / 2 / 2, 30, 16777215);
        p_283488_.pose().popPose();
        if (Private.Get(DS,"causeOfDeath",Component.class) != null) {
            p_283488_.drawCenteredString(this.font, Private.Get(DS,"causeOfDeath",Component.class), this.width / 2, 85, 16777215);
        }

        if (Private.Get(DS,"exitToTitleButton", Button.class) != null && this.minecraft.getReportingContext().hasDraftReport()) {
            p_283488_.blitSprite(DRAFT_REPORT_SPRITE, Private.Get(DS,"exitToTitleButton", Button.class).getX() + Private.Get(DS,"exitToTitleButton", Button.class).getWidth() - 17, Private.Get(DS,"exitToTitleButton", Button.class).getY() + 3, 15, 15);
        }

    }
}
