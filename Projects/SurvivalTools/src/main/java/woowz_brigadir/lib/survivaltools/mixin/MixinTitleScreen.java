package woowz_brigadir.lib.survivaltools.mixin;

import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.AccessibilityOptionsScreen;
import net.minecraft.client.gui.screens.options.LanguageSelectScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraftforge.client.gui.ModListScreen;
import net.minecraftforge.client.gui.TitleScreenModUpdateIndicator;
import net.minecraftforge.internal.BrandingControl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import woowz_brigadir.lib.survivaltools.hack.Private;

import java.util.Objects;

@Mixin(TitleScreen.class)
public class MixinTitleScreen extends Screen {
    private static final Component COPYRIGHT_TEXT = Component.translatable("title.credits");

    protected MixinTitleScreen(Component p_96550_) {
        super(p_96550_);
    }

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/client/gui/screens/TitleScreen;init()V")
    private void init(CallbackInfo info) {
        info.cancel();

        TitleScreen TS = (TitleScreen)((Object)this);
        Font font = Minecraft.getInstance().font;

        int i = font.width(COPYRIGHT_TEXT);
        int j = this.width - i - 2;
        int l = this.height / 4 + 48;
        Button modButton = null;

        this.createNormalMenuOptions(l, 24);
        modButton = (Button)this.addRenderableWidget(Button.builder(Component.translatable("fml.menu.mods"), (p_340809_) -> {
            this.minecraft.setScreen(new ModListScreen(this));
        }).pos(this.width / 2 - 100, l + 48).size(98, 20).build());

        Private.Set(TS,"modUpdateNotification",TitleScreenModUpdateIndicator.init(TS, modButton));
        SpriteIconButton spriteiconbutton = (SpriteIconButton)this.addRenderableWidget(CommonButtons.language(20, (p_340808_) -> {
            this.minecraft.setScreen(new LanguageSelectScreen(this, this.minecraft.options, this.minecraft.getLanguageManager()));
        }, true));
        spriteiconbutton.setPosition(this.width / 2 - 124, l + 72 + 12);
        this.addRenderableWidget(Button.builder(Component.translatable("menu.options"), (p_280831_) -> {
            this.minecraft.setScreen(new OptionsScreen(this, this.minecraft.options));
        }).bounds(this.width / 2 - 100, l + 72 + 12, 98, 20).build());
        this.addRenderableWidget(Button.builder(Component.translatable("menu.quit"), (p_340810_) -> {
            this.minecraft.stop();
        }).bounds(this.width / 2 + 2, l + 72 + 12, 98, 20).build());
        SpriteIconButton spriteiconbutton1 = (SpriteIconButton)this.addRenderableWidget(CommonButtons.accessibility(20, (p_280834_) -> {
            this.minecraft.setScreen(new AccessibilityOptionsScreen(this, this.minecraft.options));
        }, true));
        spriteiconbutton1.setPosition(this.width / 2 + 104, l + 72 + 12);

        this.addRenderableWidget(new PlainTextButton(j, this.height - 10, i, 10, COPYRIGHT_TEXT, (p_280834_) -> {
            //this.minecraft.setScreen(new CreditsAndAttributionScreen(this));
        }, this.font));
    }

    private void createNormalMenuOptions(int p_96764_, int p_96765_) {
        this.addRenderableWidget(Button.builder(Component.translatable("menu.singleplayer"), (p_280833_) -> {
            this.minecraft.setScreen(new SelectWorldScreen(this));
        }).bounds(this.width / 2 - 100, p_96764_, 200, 20).build());
        Tooltip tooltip = null;
        ((Button)this.addRenderableWidget(Button.builder(Component.translatable("menu.multiplayer"), (p_325369_) -> {
            Screen screen = new JoinMultiplayerScreen(this);
            this.minecraft.setScreen((Screen)screen);
        }).bounds(this.width / 2 - 100, p_96764_ + p_96765_ * 1, 200, 20).tooltip(tooltip).build())).active = true;
    }

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/client/gui/screens/TitleScreen;render(Lnet/minecraft/client/gui/GuiGraphics;IIF)V")
    private void render(GuiGraphics p_282860_, int p_281753_, int p_283539_, float p_282628_, CallbackInfo info) {
        info.cancel();

        TitleScreen TS = (TitleScreen)((Object)this);

        if (Private.Get(TS,"fadeInStart", Long.class) == 0L && Private.Get(TS,"fading",Boolean.class)) {
            Private.Set(TS,"fadeInStart", Util.getMillis());
        }

        float f = 1.0F;
        if (Private.Get(TS,"fading",Boolean.class)) {
            float f1 = (float)(Util.getMillis() - Private.Get(TS,"fadeInStart", Long.class)) / 2000.0F;
            if (f1 > 1.0F) {
                Private.Set(TS,"fading",false);
                Private.Set(TS,"panoramaFade",1f);
            } else {
                f1 = Mth.clamp(f1, 0.0F, 1.0F);
                f = Mth.clampedMap(f1, 0.5F, 1.0F, 0.0F, 1.0F);
                Private.Set(TS,"panoramaFade",Mth.clampedMap(f1, 0.0F, 0.5F, 0.0F, 1.0F));
            }

            fadeWidgets(f);
        }

        this.renderPanorama(p_282860_, p_282628_);
        int i = Mth.ceil(f * 255.0F) << 24;
        if ((i & -67108864) != 0) {
            super.render(p_282860_, p_281753_, p_283539_, p_282628_);
            Private.Get(TS,"logoRenderer", LogoRenderer.class).renderLogo(p_282860_, this.width, f);

            /*BrandingControl.forEachLine(true, true, (brdline, brd) -> {
                Font var10001 = this.font;
                int var10004 = this.height;
                int var10006 = brdline;
                Objects.requireNonNull(this.font);
                p_282860_.drawString(var10001, brd, 2, var10004 - (10 + var10006 * (9 + 1)), 16777215 | i);
            });
            BrandingControl.forEachAboveCopyrightLine((brdline, brd) -> {
                Font var10001 = this.font;
                int var10003 = this.width - this.font.width(brd);
                int var10004 = this.height;
                int var10006 = brdline + 1;
                Objects.requireNonNull(this.font);
                p_282860_.drawString(var10001, brd, var10003, var10004 - (10 + var10006 * (9 + 1)), 16777215 | i);
            });*/
        }
    }

    @Shadow
    private void fadeWidgets(float f) {}
}
