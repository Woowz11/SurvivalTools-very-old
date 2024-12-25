package woowz.lib.survivaltools.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerModel.class)
public class MixinPlayerModel<T extends LivingEntity> extends HumanoidModel<T> {
    public MixinPlayerModel(ModelPart p_170677_) {
        super(p_170677_);
    }

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/client/model/PlayerModel;renderEars(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;II)V")
    private void renderEars(PoseStack p_103402_, VertexConsumer p_103403_, int p_103404_, int p_103405_, CallbackInfo info) {
        info.cancel();
    }

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/client/model/PlayerModel;renderCloak(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;II)V")
    private void renderCloak(PoseStack p_103412_, VertexConsumer p_103413_, int p_103414_, int p_103415_,CallbackInfo info) {
        info.cancel();
    }
}
