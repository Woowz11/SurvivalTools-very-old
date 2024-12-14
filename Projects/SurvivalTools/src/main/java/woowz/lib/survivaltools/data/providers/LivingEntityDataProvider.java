package woowz.lib.survivaltools.data.providers;

import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import woowz.lib.survivaltools.data.LivingEntityData;

public class LivingEntityDataProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static Capability<LivingEntityData> LENTITY_DATA = CapabilityManager.get(new CapabilityToken<LivingEntityData>() {});

    private LivingEntityData data = null;
    private final LazyOptional<LivingEntityData> optional = LazyOptional.of(this::createMPlayerData);

    private LivingEntityData createMPlayerData(){
        if(data == null){
            data = new LivingEntityData();
        }
        return data;
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> capability, @Nullable Direction direction) {
        if(capability == LENTITY_DATA){
            return optional.cast();
        }
        return LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT(HolderLookup.Provider provider) {
        CompoundTag tag = new CompoundTag();
        createMPlayerData().saveNBTData(tag);
        return tag;
    }

    @Override
    public void deserializeNBT(HolderLookup.Provider provider, CompoundTag tag) {
        createMPlayerData().loadNBTData(tag);
    }
}
