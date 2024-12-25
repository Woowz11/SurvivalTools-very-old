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
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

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

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;shouldShowName(Lnet/minecraft/world/entity/LivingEntity;)Z")
    private void shouldShowName(T ent, CallbackInfoReturnable<Boolean> info) {
        info.cancel();
        info.setReturnValue(false);
    }

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V")
    private void render(T entity, float p_115309_, float eyeheight, PoseStack p_115311_, MultiBufferSource p_115312_, int p_115313_, CallbackInfo info) {
        info.cancel();

        LivingEntityRenderer LER = (LivingEntityRenderer)((Object)this);

        if (!ForgeEventFactoryClient.onRenderLivingPre(entity, LER, eyeheight, p_115311_, p_115312_, p_115313_)) {
            p_115311_.pushPose();
            LER.getModel().attackTime = getAttackAnim(entity, eyeheight);
            boolean shouldSit = entity.isPassenger() && entity.getVehicle() != null && entity.getVehicle().shouldRiderSit();
            LER.getModel().riding = shouldSit;
            LER.getModel().young = entity.isBaby();
            float f = Mth.rotLerp(eyeheight, entity.yBodyRotO, entity.yBodyRot);
            float f1 = Mth.rotLerp(eyeheight, entity.yHeadRotO, entity.yHeadRot);
            float f2 = f1 - f;
            float f7;
            if (shouldSit) {
                Entity var12 = entity.getVehicle();
                if (var12 instanceof LivingEntity) {
                    LivingEntity livingentity = (LivingEntity)var12;
                    f = Mth.rotLerp(eyeheight, livingentity.yBodyRotO, livingentity.yBodyRot);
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

            float f6 = Mth.lerp(eyeheight, entity.xRotO, entity.getXRot());

            f2 = Mth.wrapDegrees(f2);
            float f9;
            if (entity.hasPose(Pose.SLEEPING)) {
                Direction direction = entity.getBedOrientation();
                if (direction != null) {
                    f9 = entity.getEyeHeight(Pose.STANDING) - 0.1F;
                    p_115311_.translate((float)(-direction.getStepX()) * f9, 0.0F, (float)(-direction.getStepZ()) * f9);
                }
            }

            f7 = entity.getScale();
            p_115311_.scale(f7, f7, f7);
            f9 = getBob(entity, eyeheight);
            setupRotations(entity, p_115311_, f9, f, eyeheight, f7);
            p_115311_.scale(-1.0F, -1.0F, 1.0F);
            p_115311_.translate(0.0F, -1.501F, 0.0F);
            float f4 = 0.0F;
            float f5 = 0.0F;
            if (!shouldSit && entity.isAlive()) {
                f4 = entity.walkAnimation.speed(eyeheight);
                f5 = entity.walkAnimation.position(eyeheight);
                if (entity.isBaby()) {
                    f5 *= 3.0F;
                }

                if (f4 > 1.0F) {
                    f4 = 1.0F;
                }
            }

            LER.getModel().prepareMobModel(entity, f5, f4, eyeheight);
            LER.getModel().setupAnim(entity, f5, f4, f9, f2, f6);
            Minecraft minecraft = Minecraft.getInstance();
            boolean flag = isBodyVisible(entity);
            boolean flag1 = !flag && !entity.isInvisibleTo(minecraft.player);
            boolean flag2 = minecraft.shouldEntityAppearGlowing(entity);
            RenderType rendertype = getRenderType(entity, flag, flag1, flag2);
            if (rendertype != null) {
                VertexConsumer vertexconsumer = p_115312_.getBuffer(rendertype);
                int i = LivingEntityRenderer.getOverlayCoords(entity, 0);
                LER.getModel().renderToBuffer(p_115311_, vertexconsumer, p_115313_, i, flag1 ? 654311423 : -1);
            }

            if (!entity.isSpectator()) {
                Iterator var26 = layers.iterator();

                while(var26.hasNext()) {
                    RenderLayer<T, M> renderlayer = (RenderLayer)var26.next();
                    renderlayer.render(p_115311_, p_115312_, p_115313_, entity, f5, f4, eyeheight, f9, f2, f6);
                }
            }

            p_115311_.popPose();
            super.render(entity, p_115309_, eyeheight, p_115311_, p_115312_, p_115313_);
            ForgeEventFactoryClient.onRenderLivingPost(entity, LER, eyeheight, p_115311_, p_115312_, p_115313_);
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
