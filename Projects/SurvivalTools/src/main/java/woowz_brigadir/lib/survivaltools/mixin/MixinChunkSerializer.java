package woowz_brigadir.lib.survivaltools.mixin;

import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.core.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.*;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.chunk.status.ChunkType;
import net.minecraft.world.level.chunk.storage.ChunkSerializer;
import net.minecraft.world.level.chunk.storage.RegionStorageInfo;
import net.minecraft.world.level.levelgen.BelowZeroRetrogen;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.blending.BlendingData;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.lighting.LevelLightEngine;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.ticks.LevelChunkTicks;
import net.minecraft.world.ticks.ProtoChunkTicks;
import net.minecraftforge.event.ForgeEventFactory;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import woowz_brigadir.lib.survivaltools.MI;
import woowz_brigadir.lib.survivaltools.Resources;

import javax.annotation.Nullable;
import java.util.*;

@Mixin(ChunkSerializer.class)
public class MixinChunkSerializer {
    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/world/level/chunk/storage/ChunkSerializer;read(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/ai/village/poi/PoiManager;Lnet/minecraft/world/level/chunk/storage/RegionStorageInfo;Lnet/minecraft/world/level/ChunkPos;Lnet/minecraft/nbt/CompoundTag;)Lnet/minecraft/world/level/chunk/ProtoChunk;")
    private static void read(ServerLevel p_188231_, PoiManager p_188232_, RegionStorageInfo p_345127_, ChunkPos p_188233_, CompoundTag p_188234_, CallbackInfoReturnable<ProtoChunk> info) {
        info.cancel();

        Logger LOGGER = LogUtils.getLogger();
        Block IfNullBlockEtc = Resources.REGISTERED_BLOCKS.get(MI.IfNotFoundBlockToPlaceThisBlock).get();
        Codec<PalettedContainer<BlockState>> BLOCK_STATE_CODEC = PalettedContainer.codecRW(Block.BLOCK_STATE_REGISTRY, BlockState.CODEC, PalettedContainer.Strategy.SECTION_STATES, IfNullBlockEtc.defaultBlockState());

        ChunkPos chunkpos = new ChunkPos(p_188234_.getInt("xPos"), p_188234_.getInt("zPos"));
        if (!Objects.equals(p_188233_, chunkpos)) {
            LOGGER.error("Chunk file at {} is in the wrong location; relocating. (Expected {}, got {})", new Object[]{p_188233_, p_188233_, chunkpos});
            p_188231_.getServer().reportMisplacedChunk(chunkpos, p_188233_, p_345127_);
        }

        UpgradeData upgradedata = p_188234_.contains("UpgradeData", 10) ? new UpgradeData(p_188234_.getCompound("UpgradeData"), p_188231_) : UpgradeData.EMPTY;
        boolean flag = p_188234_.getBoolean("isLightOn");
        ListTag listtag = p_188234_.getList("sections", 10);
        int i = p_188231_.getSectionsCount();
        LevelChunkSection[] alevelchunksection = new LevelChunkSection[i];
        boolean flag1 = p_188231_.dimensionType().hasSkyLight();
        ChunkSource chunksource = p_188231_.getChunkSource();
        LevelLightEngine levellightengine = ((ChunkSource)chunksource).getLightEngine();
        Registry<Biome> registry = p_188231_.registryAccess().registryOrThrow(Registries.BIOME);
        Codec<PalettedContainerRO<Holder<Biome>>> codec = makeBiomeCodec(registry);
        boolean flag2 = false;

        for(int j = 0; j < listtag.size(); ++j) {
            CompoundTag compoundtag = listtag.getCompound(j);
            int k = compoundtag.getByte("Y");
            int l = p_188231_.getSectionIndexFromSectionY(k);
            if (l >= 0 && l < alevelchunksection.length) {
                PalettedContainer palettedcontainer;
                if (compoundtag.contains("block_states", 10)) {
                    palettedcontainer = (PalettedContainer)BLOCK_STATE_CODEC.parse(NbtOps.INSTANCE, compoundtag.getCompound("block_states")).promotePartial((p_188283_) -> {
                        logErrors(p_188233_, k, p_188283_, LOGGER);
                    }).getOrThrow(ChunkSerializer.ChunkReadException::new);
                } else {
                    palettedcontainer = new PalettedContainer(Block.BLOCK_STATE_REGISTRY, Blocks.AIR.defaultBlockState(), PalettedContainer.Strategy.SECTION_STATES);
                }

                Object palettedcontainerro;
                if (compoundtag.contains("biomes", 10)) {
                    palettedcontainerro = (PalettedContainerRO)codec.parse(NbtOps.INSTANCE, compoundtag.getCompound("biomes")).promotePartial((p_188274_) -> {
                        logErrors(p_188233_, k, p_188274_, LOGGER);
                    }).getOrThrow(ChunkSerializer.ChunkReadException::new);
                } else {
                    palettedcontainerro = new PalettedContainer(registry.asHolderIdMap(), registry.getHolderOrThrow(Biomes.PLAINS), PalettedContainer.Strategy.SECTION_BIOMES);
                }

                LevelChunkSection levelchunksection = new LevelChunkSection(palettedcontainer, (PalettedContainerRO)palettedcontainerro);
                alevelchunksection[l] = levelchunksection;
                SectionPos sectionpos = SectionPos.of(p_188233_, k);
                p_188232_.checkConsistencyWithBlocks(sectionpos, levelchunksection);
            }

            boolean flag3 = compoundtag.contains("BlockLight", 7);
            boolean flag4 = flag1 && compoundtag.contains("SkyLight", 7);
            if (flag3 || flag4) {
                if (!flag2) {
                    levellightengine.retainData(p_188233_, true);
                    flag2 = true;
                }

                if (flag3) {
                    levellightengine.queueSectionData(LightLayer.BLOCK, SectionPos.of(p_188233_, k), new DataLayer(compoundtag.getByteArray("BlockLight")));
                }

                if (flag4) {
                    levellightengine.queueSectionData(LightLayer.SKY, SectionPos.of(p_188233_, k), new DataLayer(compoundtag.getByteArray("SkyLight")));
                }
            }
        }

        long k1 = p_188234_.getLong("InhabitedTime");
        ChunkType chunktype = ChunkSerializer.getChunkTypeFromTag(p_188234_);
        DataResult var10000;
        Logger bzrLOGGER;
        BlendingData blendingdata;
        if (p_188234_.contains("blending_data", 10)) {
            var10000 = BlendingData.CODEC.parse(new Dynamic(NbtOps.INSTANCE, p_188234_.getCompound("blending_data")));
            bzrLOGGER = LOGGER;
            Objects.requireNonNull(bzrLOGGER);
            Logger finalBzrLOGGER = bzrLOGGER;
            blendingdata = (BlendingData)var10000.resultOrPartial(str -> finalBzrLOGGER.error((String)str)).orElse((Object)null);
        } else {
            blendingdata = null;
        }

        Object chunkaccess;
        if (chunktype == ChunkType.LEVELCHUNK) {
            LevelChunkTicks<Block> levelchunkticks = LevelChunkTicks.load(p_188234_.getList("block_ticks", 10), (p_258988_) -> {
                return BuiltInRegistries.BLOCK.getOptional(ResourceLocation.tryParse(p_258988_));
            }, p_188233_);
            LevelChunkTicks<Fluid> levelchunkticks1 = LevelChunkTicks.load(p_188234_.getList("fluid_ticks", 10), (p_258990_) -> {
                return BuiltInRegistries.FLUID.getOptional(ResourceLocation.tryParse(p_258990_));
            }, p_188233_);
            chunkaccess = new LevelChunk(p_188231_.getLevel(), p_188233_, upgradedata, levelchunkticks, levelchunkticks1, k1, alevelchunksection, postLoadChunk(p_188231_, p_188234_), blendingdata);
            if (p_188234_.contains("ForgeCaps")) {
                ((LevelChunk)chunkaccess).readCapsFromNBT(p_188231_.registryAccess(), p_188234_.getCompound("ForgeCaps"));
            }
        } else {
            ProtoChunkTicks<Block> protochunkticks = ProtoChunkTicks.load(p_188234_.getList("block_ticks", 10), (p_258992_) -> {
                return BuiltInRegistries.BLOCK.getOptional(ResourceLocation.tryParse(p_258992_));
            }, p_188233_);
            ProtoChunkTicks<Fluid> protochunkticks1 = ProtoChunkTicks.load(p_188234_.getList("fluid_ticks", 10), (p_258991_) -> {
                return BuiltInRegistries.FLUID.getOptional(ResourceLocation.tryParse(p_258991_));
            }, p_188233_);
            ProtoChunk protochunk = new ProtoChunk(p_188233_, upgradedata, alevelchunksection, protochunkticks, protochunkticks1, p_188231_, registry, blendingdata);
            chunkaccess = protochunk;
            protochunk.setInhabitedTime(k1);
            if (p_188234_.contains("below_zero_retrogen", 10)) {
                var10000 = BelowZeroRetrogen.CODEC.parse(new Dynamic(NbtOps.INSTANCE, p_188234_.getCompound("below_zero_retrogen")));
                bzrLOGGER = LOGGER;
                Objects.requireNonNull(bzrLOGGER);
                Logger finalBzrLOGGER = bzrLOGGER;
                Optional var33 = var10000.resultOrPartial(str -> finalBzrLOGGER.error((String)str));
                Objects.requireNonNull(protochunk);
                var33.ifPresent(bzr -> protochunk.setBelowZeroRetrogen((BelowZeroRetrogen)bzr));
            }

            ChunkStatus chunkstatus = ChunkStatus.byName(p_188234_.getString("Status"));
            protochunk.setPersistedStatus(chunkstatus);
            if (chunkstatus.isOrAfter(ChunkStatus.INITIALIZE_LIGHT)) {
                protochunk.setLightEngine(levellightengine);
            }
        }

        ((ChunkAccess)chunkaccess).setLightCorrect(flag);
        CompoundTag compoundtag2 = p_188234_.getCompound("Heightmaps");
        EnumSet<Heightmap.Types> enumset = EnumSet.noneOf(Heightmap.Types.class);
        Iterator var47 = ((ChunkAccess)chunkaccess).getPersistedStatus().heightmapsAfter().iterator();

        while(var47.hasNext()) {
            Heightmap.Types heightmap$types = (Heightmap.Types)var47.next();
            String s = heightmap$types.getSerializationKey();
            if (compoundtag2.contains(s, 12)) {
                ((ChunkAccess)chunkaccess).setHeightmap(heightmap$types, compoundtag2.getLongArray(s));
            } else {
                enumset.add(heightmap$types);
            }
        }

        Heightmap.primeHeightmaps((ChunkAccess)chunkaccess, enumset);
        CompoundTag compoundtag3 = p_188234_.getCompound("structures");
        ((ChunkAccess)chunkaccess).setAllStarts(unpackStructureStart(StructurePieceSerializationContext.fromLevel(p_188231_), compoundtag3, p_188231_.getSeed(),LOGGER));
        ((ChunkAccess)chunkaccess).setAllReferences(unpackStructureReferences(p_188231_.registryAccess(), p_188233_, compoundtag3,LOGGER));
        if (p_188234_.getBoolean("shouldSave")) {
            ((ChunkAccess)chunkaccess).setUnsaved(true);
        }

        ListTag listtag2 = p_188234_.getList("PostProcessing", 9);

        ListTag listtag3;
        int i2;
        for(int l1 = 0; l1 < listtag2.size(); ++l1) {
            listtag3 = listtag2.getList(l1);

            for(i2 = 0; i2 < listtag3.size(); ++i2) {
                ((ChunkAccess)chunkaccess).addPackedPostProcess(listtag3.getShort(i2), l1);
            }
        }

        if (chunktype == ChunkType.LEVELCHUNK) {
            ForgeEventFactory.onChunkDataLoad((ChunkAccess)chunkaccess, p_188234_, chunktype);
            info.setReturnValue(new ImposterProtoChunk((LevelChunk)chunkaccess, false));
        } else {
            ProtoChunk protochunk1 = (ProtoChunk)chunkaccess;
            listtag3 = p_188234_.getList("entities", 10);

            for(i2 = 0; i2 < listtag3.size(); ++i2) {
                protochunk1.addEntity(listtag3.getCompound(i2));
            }

            ListTag listtag4 = p_188234_.getList("block_entities", 10);

            for(int j1 = 0; j1 < listtag4.size(); ++j1) {
                CompoundTag compoundtag1 = listtag4.getCompound(j1);
                ((ChunkAccess)chunkaccess).setBlockEntityNbt(compoundtag1);
            }

            CompoundTag compoundtag4 = p_188234_.getCompound("CarvingMasks");
            Iterator var55 = compoundtag4.getAllKeys().iterator();

            while(var55.hasNext()) {
                String s1 = (String)var55.next();
                GenerationStep.Carving generationstep$carving = GenerationStep.Carving.valueOf(s1);
                protochunk1.setCarvingMask(generationstep$carving, new CarvingMask(compoundtag4.getLongArray(s1), ((ChunkAccess)chunkaccess).getMinBuildHeight()));
            }

            ForgeEventFactory.onChunkDataLoad((ChunkAccess)chunkaccess, p_188234_, chunktype);
            info.setReturnValue(protochunk1);
        }
    }

    private static void logErrors(ChunkPos p_188240_, int p_188241_, String p_188242_, Logger LOGGER) {
        LOGGER.error("Recoverable errors when loading section [{}, {}, {}]: {}", new Object[]{p_188240_.x, p_188241_, p_188240_.z, p_188242_});
    }

    private static Codec<PalettedContainerRO<Holder<Biome>>> makeBiomeCodec(Registry<Biome> p_188261_) {
        return PalettedContainer.codecRO(p_188261_.asHolderIdMap(), p_188261_.holderByNameCodec(), PalettedContainer.Strategy.SECTION_BIOMES, p_188261_.getHolderOrThrow(Biomes.PLAINS));
    }

    @Nullable
    private static LevelChunk.PostLoadProcessor postLoadChunk(ServerLevel p_196891_, CompoundTag p_196892_) {
        ListTag listtag = getListOfCompoundsOrNull(p_196892_, "entities");
        ListTag listtag1 = getListOfCompoundsOrNull(p_196892_, "block_entities");
        return listtag == null && listtag1 == null ? null : (p_196904_) -> {
            if (listtag != null) {
                p_196891_.addLegacyChunkEntities(EntityType.loadEntitiesRecursive(listtag, p_196891_));
            }

            if (listtag1 != null) {
                for(int i = 0; i < listtag1.size(); ++i) {
                    CompoundTag compoundtag = listtag1.getCompound(i);
                    boolean flag = compoundtag.getBoolean("keepPacked");
                    if (flag) {
                        p_196904_.setBlockEntityNbt(compoundtag);
                    } else {
                        BlockPos blockpos = BlockEntity.getPosFromTag(compoundtag);
                        BlockEntity blockentity = BlockEntity.loadStatic(blockpos, p_196904_.getBlockState(blockpos), compoundtag, p_196891_.registryAccess());
                        if (blockentity != null) {
                            p_196904_.setBlockEntity(blockentity);
                        }
                    }
                }
            }

        };
    }

    @Nullable
    private static ListTag getListOfCompoundsOrNull(CompoundTag p_196898_, String p_196899_) {
        ListTag listtag = p_196898_.getList(p_196899_, 10);
        return listtag.isEmpty() ? null : listtag;
    }

    private static Map<Structure, StructureStart> unpackStructureStart(StructurePieceSerializationContext p_188255_, CompoundTag p_188256_, long p_188257_, Logger LOGGER) {
        Map<Structure, StructureStart> map = Maps.newHashMap();
        Registry<Structure> registry = p_188255_.registryAccess().registryOrThrow(Registries.STRUCTURE);
        CompoundTag compoundtag = p_188256_.getCompound("starts");
        Iterator var7 = compoundtag.getAllKeys().iterator();

        while(var7.hasNext()) {
            String s = (String)var7.next();
            ResourceLocation resourcelocation = ResourceLocation.tryParse(s);
            Structure structure = (Structure)registry.get(resourcelocation);
            if (structure == null) {
                LOGGER.error("Unknown structure start: {}", resourcelocation);
            } else {
                StructureStart structurestart = StructureStart.loadStaticStart(p_188255_, compoundtag.getCompound(s), p_188257_);
                if (structurestart != null) {
                    map.put(structure, structurestart);
                }
            }
        }

        return map;
    }

    private static Map<Structure, LongSet> unpackStructureReferences(RegistryAccess p_208155_, ChunkPos p_208156_, CompoundTag p_208157_, Logger LOGGER) {
        Map<Structure, LongSet> map = Maps.newHashMap();
        Registry<Structure> registry = p_208155_.registryOrThrow(Registries.STRUCTURE);
        CompoundTag compoundtag = p_208157_.getCompound("References");
        Iterator var6 = compoundtag.getAllKeys().iterator();

        while(var6.hasNext()) {
            String s = (String)var6.next();
            ResourceLocation resourcelocation = ResourceLocation.tryParse(s);
            Structure structure = (Structure)registry.get(resourcelocation);
            if (structure == null) {
                LOGGER.warn("Found reference to unknown structure '{}' in chunk {}, discarding", resourcelocation, p_208156_);
            } else {
                long[] along = compoundtag.getLongArray(s);
                if (along.length != 0) {
                    map.put(structure, new LongOpenHashSet(Arrays.stream(along).filter((p_208153_) -> {
                        ChunkPos chunkpos = new ChunkPos(p_208153_);
                        if (chunkpos.getChessboardDistance(p_208156_) > 8) {
                            LOGGER.warn("Found invalid structure reference [ {} @ {} ] for chunk {}.", new Object[]{resourcelocation, chunkpos, p_208156_});
                            return false;
                        } else {
                            return true;
                        }
                    }).toArray()));
                }
            }
        }

        return map;
    }
}
