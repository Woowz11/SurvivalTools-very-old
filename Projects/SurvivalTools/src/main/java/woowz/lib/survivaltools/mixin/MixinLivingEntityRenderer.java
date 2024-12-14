package woowz.lib.survivaltools.mixin;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraftforge.client.event.ForgeEventFactoryClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.List;

@Mixin(LivingEntityRenderer.class)
public abstract class MixinLivingEntityRenderer<T extends LivingEntity, M extends EntityModel<T>> extends EntityRenderer<T> {
    protected MixinLivingEntityRenderer(EntityRendererProvider.Context p_174008_) {
        super(p_174008_);
    }

    @Shadow
    public abstract M getModel();

    @Shadow
    protected final List<RenderLayer<T, M>> layers = Lists.newArrayList();

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V")
    private void render(T p_115308_, float p_115309_, float p_115310_, PoseStack p_115311_, MultiBufferSource p_115312_, int p_115313_, CallbackInfo info) {
        info.cancel();

        LivingEntityRenderer LER = (LivingEntityRenderer)((Object)this);

        if (!ForgeEventFactoryClient.onRenderLivingPre(p_115308_, LER, p_115310_, p_115311_, p_115312_, p_115313_)) {
            p_115311_.pushPose();
            LER.getModel().attackTime = getAttackAnim(p_115308_, p_115310_);
            boolean shouldSit = p_115308_.isPassenger() && p_115308_.getVehicle() != null && p_115308_.getVehicle().shouldRiderSit();
            LER.getModel().riding = shouldSit;
            LER.getModel().young = p_115308_.isBaby();
            float f = Mth.rotLerp(p_115310_, p_115308_.yBodyRotO, p_115308_.yBodyRot);
            float f1 = Mth.rotLerp(p_115310_, p_115308_.yHeadRotO, p_115308_.yHeadRot);
            float f2 = f1 - f;
            float f7;
            if (shouldSit) {
                Entity var12 = p_115308_.getVehicle();
                if (var12 instanceof LivingEntity) {
                    LivingEntity livingentity = (LivingEntity)var12;
                    f = Mth.rotLerp(p_115310_, livingentity.yBodyRotO, livingentity.yBodyRot);
                    f2 = f1 - f;
                    f7 = Mth.wrapDegrees(f2);
                    if (f7 < -85.0F) {
                        f7 = -85.0F;
                    }

                    if (f7 >= 85.0F) {
                        f7 = 85.0F;
                    }

                    f = f1 - f7;
                    if (f7 * f7 > 2500.0F) {
                        f += f7 * 0.2F;
                    }

                    f2 = f1 - f;
                }
            }

            float f6 = Mth.lerp(p_115310_, p_115308_.xRotO, p_115308_.getXRot());

            f2 = Mth.wrapDegrees(f2);
            float f9;
            if (p_115308_.hasPose(Pose.SLEEPING)) {
                Direction direction = p_115308_.getBedOrientation();
                if (direction != null) {
                    f9 = p_115308_.getEyeHeight(Pose.STANDING) - 0.1F;
                    p_115311_.translate((float)(-direction.getStepX()) * f9, 0.0F, (float)(-direction.getStepZ()) * f9);
                }
            }

            f7 = p_115308_.getScale();
            p_115311_.scale(f7, f7, f7);
            f9 = getBob(p_115308_, p_115310_);
            setupRotations(p_115308_, p_115311_, f9, f, p_115310_, f7);
            p_115311_.scale(-1.0F, -1.0F, 1.0F);
            p_115311_.translate(0.0F, -1.501F, 0.0F);
            float f4 = 0.0F;
            float f5 = 0.0F;
            if (!shouldSit && p_115308_.isAlive()) {
                f4 = p_115308_.walkAnimation.speed(p_115310_);
                f5 = p_115308_.walkAnimation.position(p_115310_);
                if (p_115308_.isBaby()) {
                    f5 *= 3.0F;
                }

                if (f4 > 1.0F) {
                    f4 = 1.0F;
                }
            }

            LER.getModel().prepareMobModel(p_115308_, f5, f4, p_115310_);
            LER.getModel().setupAnim(p_115308_, f5, f4, f9, f2, f6);
            Minecraft minecraft = Minecraft.getInstance();
            boolean flag = isBodyVisible(p_115308_);
            boolean flag1 = !flag && !p_115308_.isInvisibleTo(minecraft.player);
            boolean flag2 = minecraft.shouldEntityAppearGlowing(p_115308_);
            RenderType rendertype = getRenderType(p_115308_, flag, flag1, flag2);
            if (rendertype != null) {
                VertexConsumer vertexconsumer = p_115312_.getBuffer(rendertype);
                int i = LivingEntityRenderer.getOverlayCoords(p_115308_, 0);
                LER.getModel().renderToBuffer(p_115311_, vertexconsumer, p_115313_, i, flag1 ? 654311423 : -1);
            }

            if (!p_115308_.isSpectator()) {
                Iterator var26 = layers.iterator();

                while(var26.hasNext()) {
                    RenderLayer<T, M> renderlayer = (RenderLayer)var26.next();
                    renderlayer.render(p_115311_, p_115312_, p_115313_, p_115308_, f5, f4, p_115310_, f9, f2, f6);
                }
            }

            p_115311_.popPose();
            super.render(p_115308_, p_115309_, p_115310_, p_115311_, p_115312_, p_115313_);
            ForgeEventFactoryClient.onRenderLivingPost(p_115308_, LER, p_115310_, p_115311_, p_115312_, p_115313_);
        }
    }

    protected float getAttackAnim(T p_115343_, float p_115344_) {
        return p_115343_.getAttackAnim(p_115344_);
    }

    protected float getBob(T p_115305_, float p_115306_) {
        return (float)p_115305_.tickCount + p_115306_;
    }

    protected boolean isBodyVisible(T p_115341_) {
        return !p_115341_.isInvisible();
    }

    @Nullable
    protected RenderType getRenderType(T p_115322_, boolean p_115323_, boolean p_115324_, boolean p_115325_) {
        ResourceLocation resourcelocation = this.getTextureLocation(p_115322_);
        if (p_115324_) {
            return RenderType.itemEntityTranslucentCull(resourcelocation);
        } else if (p_115323_) {
            return this.getModel().renderType(resourcelocation);
        } else {
            return p_115325_ ? RenderType.outline(resourcelocation) : null;
        }
    }

    protected boolean isShaking(T p_115304_) {
        return p_115304_.isFullyFrozen();
    }

    protected float getFlipDegrees(T p_115337_) {
        return 90.0F;
    }

    private static float sleepDirectionToRotation(Direction p_115329_) {
        switch (p_115329_) {
            case SOUTH -> {
                return 90.0F;
            }
            case WEST -> {
                return 0.0F;
            }
            case NORTH -> {
                return 270.0F;
            }
            case EAST -> {
                return 180.0F;
            }
            default -> {
                return 0.0F;
            }
        }
    }

    protected void setupRotations(T p_115317_, PoseStack p_115318_, float p_115319_, float p_115320_, float p_115321_, float p_334101_) {
        if (this.isShaking(p_115317_)) {
            p_115320_ += (float)(Math.cos((double)p_115317_.tickCount * 3.25) * Math.PI * 0.4000000059604645);
        }

        if (!p_115317_.hasPose(Pose.SLEEPING)) {
            p_115318_.mulPose(Axis.YP.rotationDegrees(180.0F - p_115320_));
        }

        /*if (p_115317_.deathTime > 0) {
            float f = ((float)p_115317_.deathTime + p_115321_ - 1.0F) / 20.0F * 1.6F;
            f = Mth.sqrt(f);
            if (f > 1.0F) {
                f = 1.0F;
            }

            p_115318_.mulPose(Axis.ZP.rotationDegrees(f * this.getFlipDegrees(p_115317_)));
        } else*/ if (p_115317_.isAutoSpinAttack()) {
            p_115318_.mulPose(Axis.XP.rotationDegrees(-90.0F - p_115317_.getXRot()));
            p_115318_.mulPose(Axis.YP.rotationDegrees(((float)p_115317_.tickCount + p_115321_) * -75.0F));
        } else if (p_115317_.hasPose(Pose.SLEEPING)) {
            Direction direction = p_115317_.getBedOrientation();
            float f1 = direction != null ? sleepDirectionToRotation(direction) : p_115320_;
            p_115318_.mulPose(Axis.YP.rotationDegrees(f1));
            p_115318_.mulPose(Axis.ZP.rotationDegrees(this.getFlipDegrees(p_115317_)));
            p_115318_.mulPose(Axis.YP.rotationDegrees(270.0F));
        }
    }
}
