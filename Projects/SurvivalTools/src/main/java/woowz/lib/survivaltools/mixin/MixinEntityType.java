package woowz.lib.survivaltools.mixin;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import woowz.lib.survivaltools.constants.MPlayerPoses;

@Mixin(EntityType.class)
public class MixinEntityType {
    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/world/entity/EntityType;register(Ljava/lang/String;Lnet/minecraft/world/entity/EntityType$Builder;)Lnet/minecraft/world/entity/EntityType;")
    private static <T extends Entity> void register(String id, EntityType.Builder<T> entdata, CallbackInfoReturnable<EntityType<T>> info) {
        info.cancel();
        if(id=="player"){
            entdata = (EntityType.Builder<T>) EntityType.Builder.createNothing(MobCategory.MISC).noSave().noSummon().sized(MPlayerPoses.PLAYER_WIDTH, MPlayerPoses.PLAYER_HEIGHT).eyeHeight(MPlayerPoses.PLAYER_EYEHEIGHT).vehicleAttachment(Player.DEFAULT_VEHICLE_ATTACHMENT).clientTrackingRange(32).updateInterval(2);
        }
        info.setReturnValue((EntityType) Registry.register(BuiltInRegistries.ENTITY_TYPE, id, entdata.build(id)));
    }
}
