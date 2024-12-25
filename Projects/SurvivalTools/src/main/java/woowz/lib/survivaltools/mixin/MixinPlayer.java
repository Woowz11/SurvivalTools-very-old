package woowz.lib.survivaltools.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import woowz.lib.survivaltools.ST;
import woowz.lib.survivaltools.hack.Private;
import woowz.lib.survivaltools.constants.MPlayerPoses;

import javax.annotation.Nullable;

@Mixin(Player.class)
public class MixinPlayer extends LivingEntity {
    protected MixinPlayer(EntityType<? extends LivingEntity> p_20966_, Level p_20967_) {
        super(p_20966_, p_20967_);
    }

    @Shadow
    final Inventory inventory = new Inventory((Player)((Object)this));

    /*======================================================================*/

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/world/entity/player/Player;blockUsingShield(Lnet/minecraft/world/entity/LivingEntity;)V")
    private void blockUsingShield(LivingEntity le, CallbackInfo info) {
        info.cancel();
    }

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/world/entity/player/Player;hasCorrectToolForDrops(Lnet/minecraft/world/level/block/state/BlockState;)Z")
    private void hasCorrectToolForDrops(BlockState bs, CallbackInfoReturnable<Boolean> info) {
        info.cancel();
        info.setReturnValue(ST.BlockFromST(bs.getBlock()));
    }

    @Inject(at = @At(value = "HEAD"), cancellable = true, remap = false, method = "Lnet/minecraft/world/entity/player/Player;getDestroySpeed(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)F")
    private void getDestroySpeed(BlockState bs, @Nullable BlockPos pos, CallbackInfoReturnable<Float> info) {
        info.cancel();
        boolean ThatSTBlock = ST.BlockFromST(bs.getBlock());
        info.setReturnValue(ThatSTBlock?1f:0f);
    }

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/world/entity/player/Player;dropEquipment()V")
    private void dropEquipment(CallbackInfo info) {
        super.dropEquipment();
        Player P = (Player)((Object)this);
        if (!P.level().getGameRules().getBoolean(GameRules.RULE_KEEPINVENTORY)) {
            inventory.dropAll();
        }
    }

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/world/entity/player/Player;getDefaultDimensions(Lnet/minecraft/world/entity/Pose;)Lnet/minecraft/world/entity/EntityDimensions;")
    private void getDefaultDimensions(Pose p_36166_, CallbackInfoReturnable<EntityDimensions> info) {
        info.cancel();
        info.setReturnValue((EntityDimensions) MPlayerPoses.POSES.getOrDefault(p_36166_, MPlayerPoses.STANDING_DIMENSIONS));
    }

    /*======================================================================*/

    @Shadow
    private void touch(Entity ent) {}

    @Shadow
    private void playShoulderEntityAmbientSound(@Nullable CompoundTag ct) {}

    @Shadow
    protected void removeEntitiesOnShoulder() {}

    @Shadow
    public Iterable<ItemStack> getArmorSlots() {return null;}

    @Shadow
    public ItemStack getItemBySlot(EquipmentSlot equipmentSlot) {return null;}

    @Shadow
    public void setItemSlot(EquipmentSlot equipmentSlot, ItemStack itemStack) {}

    @Shadow
    public HumanoidArm getMainArm() {return null;}
}
