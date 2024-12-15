package woowz.lib.survivaltools.mixin;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.border.WorldBorder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import woowz.lib.survivaltools.Base;
import woowz.lib.survivaltools.data.PlayerDataPermanent;
import woowz.lib.survivaltools.data.sync.ModSync;

import javax.annotation.Nullable;

@Mixin(Gui.class)
public class MixinGui {
    @Shadow
    private Minecraft minecraft;
    @Shadow
    private float scopeScale;
    @Shadow
    public float vignetteBrightness = 1.0F;

    private static final ResourceLocation VIGNETTE_LOCATION = ResourceLocation.withDefaultNamespace("textures/misc/vignette.png");

    private static final ResourceLocation DEBUGOVERLAY_LOCATION = ResourceLocation.fromNamespaceAndPath(Base.ModID,"textures/gui/debugoverlay.png");

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/client/gui/Gui;renderCameraOverlays(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V")
    private void renderCameraOverlays(GuiGraphics guigraph, DeltaTracker dtracker, CallbackInfo info) {
        info.cancel();

        if (Minecraft.useFancyGraphics()) {
            this.renderVignette(guigraph, this.minecraft.getCameraEntity());
        }

        float dt = dtracker.getGameTimeDeltaTicks();
        this.scopeScale = Mth.lerp(0.5F * dt, this.scopeScale, 1.125F);
        if (this.minecraft.options.getCameraType().isFirstPerson()) {
            this.scopeScale = 0.5F;
        }

        /*PlayerDataPermanent.Run(this.minecraft.player,data -> {
            this.minecraft.player.sendSystemMessage(Component.literal("OVERLAY ID = "+data.DebugOverlayID));
            if(data.DebugOverlayID>-1){
                this.renderTextureOverlay(guigraph, DEBUGOVERLAY_LOCATION, 1.0F);
            }
        });*/
    }

    private void renderVignette(GuiGraphics guigraph, @Nullable Entity ent) {
        WorldBorder worldborder = this.minecraft.level.getWorldBorder();
        float dt = 0.0F;
        float f2;
        if (ent != null) {
            f2 = (float)worldborder.getDistanceToBorder(ent);
            double d0 = Math.min(worldborder.getLerpSpeed() * (double)worldborder.getWarningTime() * 1000.0, Math.abs(worldborder.getLerpTarget() - worldborder.getSize()));
            double d1 = Math.max((double)worldborder.getWarningBlocks(), d0);
            if ((double)f2 < d1) {
                dt = 1.0F - (float)((double)f2 / d1);
            }
        }

        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.ZERO, GlStateManager.DestFactor.ONE_MINUS_SRC_COLOR, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        if (dt > 0.0F) {
            dt = Mth.clamp(dt, 0.0F, 1.0F);
            guigraph.setColor(0.0F, dt, dt, 1.0F);
        } else {
            f2 = this.vignetteBrightness;
            f2 = Mth.clamp(f2, 0.0F, 1.0F);
            guigraph.setColor(f2, f2, f2, 1.0F);
        }

        guigraph.blit(VIGNETTE_LOCATION, 0, 0, -90, 0.0F, 0.0F, guigraph.guiWidth(), guigraph.guiHeight(), guigraph.guiWidth(), guigraph.guiHeight());
        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        guigraph.setColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
    }

    private void renderTextureOverlay(GuiGraphics guigraph, ResourceLocation overlaytexture, float alpha) {
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.enableBlend();
        guigraph.setColor(1.0F, 1.0F, 1.0F, alpha);
        guigraph.blit(overlaytexture, 0, 0, -90, 0.0F, 0.0F, guigraph.guiWidth(), guigraph.guiHeight(), guigraph.guiWidth(), guigraph.guiHeight());
        RenderSystem.disableBlend();
        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        guigraph.setColor(1.0F, 1.0F, 1.0F, 1.0F);
    }
}
