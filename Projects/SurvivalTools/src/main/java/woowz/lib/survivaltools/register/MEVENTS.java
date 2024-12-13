package woowz.lib.survivaltools.register;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.common.Mod;
import woowz.lib.survivaltools.Base;
import woowz.lib.survivaltools.data.MPlayerData;
import woowz.lib.survivaltools.data.MPlayerDataProvider;

@Mod.EventBusSubscriber(modid = Base.ModID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class MEVENTS {
    @SubscribeEvent
    public static void onAttachCapabilitiesPlayer(AttachCapabilitiesEvent<Entity> event){
        if(event.getObject() instanceof Player){
            if(!event.getObject().getCapability(MPlayerDataProvider.PLAYER_DATA).isPresent()){
                event.addCapability(ResourceLocation.fromNamespaceAndPath(Base.ModID,"playerdata"), new MPlayerDataProvider());
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerCloned(PlayerEvent.Clone event){
        if(event.isWasDeath()){
            event.getOriginal().getCapability(MPlayerDataProvider.PLAYER_DATA).ifPresent(oldc -> {
                event.getOriginal().getCapability(MPlayerDataProvider.PLAYER_DATA).ifPresent(newc -> {
                    newc.copyFrom(oldc);
                });
            });
        }
    }

    @SubscribeEvent
    public static void onRegisterCapabilities(RegisterCapabilitiesEvent event){
        event.register(MPlayerData.class);
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event){
        if(event.side == LogicalSide.SERVER){
            event.player.getCapability(MPlayerDataProvider.PLAYER_DATA).ifPresent(data -> {
                data.MathTest(1);
                event.player.sendSystemMessage(Component.literal("TEST -> "+data.GetTest()));
            });
        }
    }
}
