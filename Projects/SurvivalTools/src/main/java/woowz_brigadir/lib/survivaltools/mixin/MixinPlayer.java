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

    /*@Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/world/entity/player/Player;aiStep()V")
    private void aiStep(CallbackInfo info) {
        info.cancel();

        Player P = (Player)((Object)this);

        if(Private.Get(P,"jumpTriggerTime", Integer.class)!=null&&Private.Get(P, "inventory", Inventory.class)!=null&&Private.Get(P, "abilities", Abilities.class)!=null) {
            if (Private.Get(P, "jumpTriggerTime", Integer.class) > 0) {
                Private.Set(P, "jumpTriggerTime", (int) Private.Get(P, "jumpTriggerTime", Integer.class) - 1);
            }

            Private.Get(P, "inventory", Inventory.class).tick();
            P.oBob = P.bob;
            super.aiStep();
            this.setSpeed((float) this.getAttributeValue(Attributes.MOVEMENT_SPEED));
            float FallingFloat;
            if (this.onGround() && !this.isDeadOrDying() && !this.isSwimming()) {
                FallingFloat = Math.min(0.1F, (float) this.getDeltaMovement().horizontalDistance());
            } else {
                FallingFloat = 0.0F;
            }

            P.bob += (FallingFloat - P.bob) * 0.4F;
            if (this.getHealth() > 0.0F && !this.isSpectator()) {
                AABB aabb;
                if (this.isPassenger() && !this.getVehicle().isRemoved()) {
                    aabb = this.getBoundingBox().minmax(this.getVehicle().getBoundingBox()).inflate(1.0, 0.0, 1.0);
                } else {
                    aabb = this.getBoundingBox().inflate(1.0, 0.5, 1.0);
                }

                List<Entity> list = this.level().getEntities(this, aabb);
                List<Entity> list1 = Lists.newArrayList();
                Iterator var5 = list.iterator();

                while (var5.hasNext()) {
                    Entity entity = (Entity) var5.next();
                    if (entity.getType() == EntityType.EXPERIENCE_ORB) {
                        list1.add(entity);
                    } else if (!entity.isRemoved()) {
                        this.touch(entity);
                    }
                }

                if (!list1.isEmpty()) {
                    this.touch((Entity) Util.getRandom(list1, this.random));
                }
            }

            this.playShoulderEntityAmbientSound(P.getShoulderEntityLeft());
            this.playShoulderEntityAmbientSound(P.getShoulderEntityRight());
            if (!this.level().isClientSide && (this.fallDistance > 0.5F || this.isInWater()) || Private.Get(P, "abilities", Abilities.class).flying || this.isSleeping() || this.isInPowderSnow) {
                this.removeEntitiesOnShoulder();
            }
        }
    }*/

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
