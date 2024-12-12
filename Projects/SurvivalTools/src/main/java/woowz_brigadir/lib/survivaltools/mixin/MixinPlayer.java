package woowz_brigadir.lib.survivaltools.mixin;

import com.google.common.collect.Lists;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import woowz_brigadir.lib.survivaltools.ST;
import woowz_brigadir.lib.survivaltools.hack.Private;

import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.List;

@Mixin(Player.class)
public class MixinPlayer extends LivingEntity {
    protected MixinPlayer(EntityType<? extends LivingEntity> p_20966_, Level p_20967_) {
        super(p_20966_, p_20967_);
    }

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
            Private.Get(P,"inventory", Inventory.class).dropAll();
        }
    }

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/world/entity/player/Player;shouldShowName()Z")
    private void shouldShowName(CallbackInfoReturnable<Boolean> info) {
        info.cancel(); info.setReturnValue(false);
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
