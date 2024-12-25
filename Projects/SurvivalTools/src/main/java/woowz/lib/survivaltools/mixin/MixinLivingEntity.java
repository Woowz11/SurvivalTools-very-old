package woowz.lib.survivaltools.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import woowz.lib.survivaltools.ST;
import woowz.lib.survivaltools.data.PlayerData;

import java.util.concurrent.atomic.AtomicReference;

@Mixin(LivingEntity.class)
public class MixinLivingEntity extends Entity {
    public MixinLivingEntity(EntityType<?> p_19870_, Level p_19871_) {
        super(p_19870_, p_19871_);
    }

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/world/entity/LivingEntity;getScale()F")
    private void getScale(CallbackInfoReturnable<Float> info) {
        info.cancel();

        LivingEntity LE = (LivingEntity)((Object)this);

        AtomicReference<Float> result = new AtomicReference<>((float) 1);
        /* Высота игрока */
        if(LE instanceof Player){
            Player plr = (Player)LE;
            if(ST.IsServer(plr)){
                PlayerData.Run((Player)LE,data->{
                    result.set(data.info.Height);
                });
            }else{
                String nickname = plr.getDisplayName().getString();
                if(PlayerData.clientinfos.get(nickname)!=null){
                    result.set(PlayerData.clientinfos.get(nickname).Height);
                }
            }
        }
        info.setReturnValue(result.get());
    }

    @Shadow
    protected void defineSynchedData(SynchedEntityData.Builder builder) {}

    @Shadow
    protected void readAdditionalSaveData(CompoundTag compoundTag) {}

    @Shadow
    protected void addAdditionalSaveData(CompoundTag compoundTag) {}
}
