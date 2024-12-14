package woowz.lib.survivaltools.register;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import woowz.lib.survivaltools.Base;
import woowz.lib.survivaltools.data.*;
import woowz.lib.survivaltools.data.providers.*;

@Mod.EventBusSubscriber(modid = Base.ModID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class MCAPABILITIES {

    /* загрузка capabilities на карту */
    @SubscribeEvent
    public static void onAttachCapabilitiesWorld(AttachCapabilitiesEvent<Level> event){
        if(event.getObject().dimension().location().toString().equals("minecraft:overworld")){
            if (!event.getObject().getCapability(GlobalDataProvider.GLOBAL_DATA).isPresent()) {
                event.addCapability(ResourceLocation.fromNamespaceAndPath(Base.ModID,"globaldata"), new GlobalDataProvider());
            }
        }
    }

    /* загрузка capabilities на игрока */
    @SubscribeEvent
    public static void onAttachCapabilitiesPlayer(AttachCapabilitiesEvent<Entity> event){
        if(!event.getObject().getCapability(EntityDataProvider.ENTITY_DATA).isPresent()){
            event.addCapability(ResourceLocation.fromNamespaceAndPath(Base.ModID,"entitydata"), new EntityDataProvider());
        }

        if(event.getObject() instanceof LivingEntity){
            if(!event.getObject().getCapability(LivingEntityDataProvider.LENTITY_DATA).isPresent()){
                event.addCapability(ResourceLocation.fromNamespaceAndPath(Base.ModID,"livingentitydata"), new LivingEntityDataProvider());
            }
        }

        if(event.getObject() instanceof Player){
            if(!event.getObject().getCapability(PlayerDataProvider.PLAYER_DATA).isPresent()){
                event.addCapability(ResourceLocation.fromNamespaceAndPath(Base.ModID,"playerdata"), new PlayerDataProvider());
            }
            if(!event.getObject().getCapability(PlayerDataPermanentProvider.PLAYER_DATA_PERMANENT).isPresent()){
                event.addCapability(ResourceLocation.fromNamespaceAndPath(Base.ModID,"playerdatapermanent"), new PlayerDataPermanentProvider());
            }
        }
    }

    /* Клонирование capabilities после смерти игрока (только permanent) */
    @SubscribeEvent
    public static void onPlayerCloned(PlayerEvent.Clone event){
        if(event.isWasDeath()){
            event.getOriginal().reviveCaps();
            event.getOriginal().getCapability(PlayerDataPermanentProvider.PLAYER_DATA_PERMANENT).ifPresent(oldc -> {
                event.getEntity().getCapability(PlayerDataPermanentProvider.PLAYER_DATA_PERMANENT).ifPresent(newc -> {
                    newc.copyFrom((PlayerDataPermanent)oldc);
                });
            });
            event.getOriginal().invalidateCaps();
        }
    }

    /* Регистрация capabilities */
    @SubscribeEvent
    /* Мне похуй на ошибку 'net. minecraftforge. common. capabilities. RegisterCapabilitiesEvent' is deprecated since version 1.21 and marked for removal 😎😎😎
    *  Наверное просто потому-что я не знаю альтернатив... */
    public static void onRegisterCapabilities(RegisterCapabilitiesEvent event){
        event.register(GlobalData.class);

        event.register(EntityData.class);
        event.register(LivingEntityData.class);

        event.register(PlayerDataPermanent.class);
        event.register(PlayerData.class);
    }
}
