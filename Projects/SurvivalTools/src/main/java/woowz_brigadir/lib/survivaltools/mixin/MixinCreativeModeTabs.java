package woowz_brigadir.lib.survivaltools.mixin;

import com.mojang.logging.LogUtils;
import net.minecraft.core.Registry;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.registries.RegistryObject;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import woowz_brigadir.lib.survivaltools.Resources;
import woowz_brigadir.lib.survivaltools.hack.Private;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

@Mixin(CreativeModeTabs.class)
public class MixinCreativeModeTabs {

    private static final ResourceLocation INVENTORY_BACKGROUND = CreativeModeTab.createTextureLocation("inventory");
    private static final ResourceLocation SEARCH_BACKGROUND = CreativeModeTab.createTextureLocation("item_search");

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/world/item/CreativeModeTabs;bootstrap(Lnet/minecraft/core/Registry;)Lnet/minecraft/world/item/CreativeModeTab;")
    private static void bootstrap(Registry<CreativeModeTab> pRegistry, CallbackInfoReturnable<CreativeModeTab> info) {
        info.cancel();

        Registry.register(pRegistry, CreativeModeTabs.BUILDING_BLOCKS, CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0).title(Component.translatable("itemGroup.buildingBlocks")).icon(() -> {
            return new ItemStack(Blocks.BARRIER);
        }).displayItems((p_271005_, CATEGORY) -> {
            /* Природные блоки */
            CATEGORY = ADDCATEGORY(CATEGORY, Resources.CATEGORY_NatBlocks);
        }).build());
        Registry.register(pRegistry, CreativeModeTabs.COLORED_BLOCKS, CreativeModeTab.builder(CreativeModeTab.Row.TOP, 1).title(Component.translatable("itemGroup.coloredBlocks")).icon(() -> {
            return new ItemStack(Blocks.BARRIER);
        }).displayItems((p_341535_, CATEGORY) -> {
            /* Природные блоки (расширенные) */
            CATEGORY = ADDCATEGORY(CATEGORY, Resources.CATEGORY_NatBlocksPlus);
        }).build());
        Registry.register(pRegistry, CreativeModeTabs.NATURAL_BLOCKS, CreativeModeTab.builder(CreativeModeTab.Row.TOP, 2).title(Component.translatable("itemGroup.natural")).icon(() -> {
            return new ItemStack(Resources.REGISTERED_ITEMS.get("concrete_block").get());
        }).displayItems((p_288945_, CATEGORY) -> {
            /* Строительные блоки */
            CATEGORY = ADDCATEGORY(CATEGORY, Resources.CATEGORY_BildBlocks);
        }).build());
        Registry.register(pRegistry, CreativeModeTabs.FUNCTIONAL_BLOCKS, CreativeModeTab.builder(CreativeModeTab.Row.TOP, 3).title(Component.translatable("itemGroup.functional")).icon(() -> {
            return new ItemStack(Items.BARRIER);
        }).displayItems((p_341524_, CATEGORY) -> {
            /* Строительные блоки (расширенные) */
            CATEGORY = ADDCATEGORY(CATEGORY, Resources.CATEGORY_BildBlocksPlus);
        }).build());
        Registry.register(pRegistry, CreativeModeTabs.REDSTONE_BLOCKS, CreativeModeTab.builder(CreativeModeTab.Row.TOP, 4).title(Component.translatable("itemGroup.redstone")).icon(() -> {
            return new ItemStack(Items.BARRIER);
        }).displayItems((p_270190_, CATEGORY) -> {
            /* Интерактивные блоки */
            CATEGORY = ADDCATEGORY(CATEGORY, Resources.CATEGORY_InterBlocks);
        }).build());
        CreativeModeTab.Builder HOTBAR_CMT = CreativeModeTab.builder(CreativeModeTab.Row.TOP, 5).title(Component.translatable("itemGroup.hotbar")).icon(() -> {
            return new ItemStack(Blocks.BOOKSHELF);
        }).alignedRight();
        SETTYPE(HOTBAR_CMT,CreativeModeTab.Type.HOTBAR);
        Registry.register(pRegistry, CreativeModeTabs.HOTBAR, HOTBAR_CMT.build());

        CreativeModeTab.Builder SEARCH_CMT = CreativeModeTab.builder(CreativeModeTab.Row.TOP, 6).title(Component.translatable("itemGroup.search")).icon(() -> {
            return new ItemStack(Items.COMPASS);
        }).displayItems((p_327118_, p_327119_) -> {
            Set<ItemStack> $$3 = ItemStackLinkedSet.createTypeAndComponentsSet();
            Iterator var4 = pRegistry.iterator();

            while(var4.hasNext()) {
                CreativeModeTab $$4 = (CreativeModeTab)var4.next();
                if ($$4.getType() != CreativeModeTab.Type.SEARCH) {
                    $$3.addAll($$4.getSearchTabDisplayItems());
                }
            }

            p_327119_.acceptAll($$3);
        }).backgroundTexture(SEARCH_BACKGROUND).alignedRight();
        SETTYPE(SEARCH_CMT,CreativeModeTab.Type.SEARCH);
        Registry.register(pRegistry, CreativeModeTabs.SEARCH, SEARCH_CMT.build());
        Registry.register(pRegistry, CreativeModeTabs.TOOLS_AND_UTILITIES, CreativeModeTab.builder(CreativeModeTab.Row.BOTTOM, 0).title(Component.translatable("itemGroup.tools")).icon(() -> {
            return new ItemStack(Items.BARRIER);
        }).displayItems((p_341543_, CATEGORY) -> {
            /* Ресурсы */
            CATEGORY = ADDCATEGORY(CATEGORY, Resources.CATEGORY_Resources);
        }).build());
        Registry.register(pRegistry, CreativeModeTabs.COMBAT, CreativeModeTab.builder(CreativeModeTab.Row.BOTTOM, 1).title(Component.translatable("itemGroup.combat")).icon(() -> {
            return new ItemStack(Items.BARRIER);
        }).displayItems((p_327142_, CATEGORY) -> {
            /* Еда и вода и лекарства */
            CATEGORY = ADDCATEGORY(CATEGORY, Resources.CATEGORY_FoodDrinkMed);
        }).build());
        Registry.register(pRegistry, CreativeModeTabs.FOOD_AND_DRINKS, CreativeModeTab.builder(CreativeModeTab.Row.BOTTOM, 2).title(Component.translatable("itemGroup.foodAndDrink")).icon(() -> {
            return new ItemStack(Items.BARRIER);
        }).displayItems((p_327134_, CATEGORY) -> {
            /* Инструменты и оружие */
            CATEGORY = ADDCATEGORY(CATEGORY, Resources.CATEGORY_ToolsWeapons);
        }).build());
        Registry.register(pRegistry, CreativeModeTabs.INGREDIENTS, CreativeModeTab.builder(CreativeModeTab.Row.BOTTOM, 3).title(Component.translatable("itemGroup.ingredients")).icon(() -> {
            return new ItemStack(Items.BARRIER);
        }).displayItems((p_270617_, CATEGORY) -> {
            /* Одежда */
            CATEGORY = ADDCATEGORY(CATEGORY, Resources.CATEGORY_Clothes);
        }).build());
        Registry.register(pRegistry, CreativeModeTabs.SPAWN_EGGS, CreativeModeTab.builder(CreativeModeTab.Row.BOTTOM, 4).title(Component.translatable("itemGroup.spawnEggs")).icon(() -> {
            return new ItemStack(Items.BARRIER);
        }).displayItems((p_270425_, CATEGORY) -> {
            /* Яйца призыва сущностей */

        }).build());
        Registry.register(pRegistry, CreativeModeTabs.OP_BLOCKS, CreativeModeTab.builder(CreativeModeTab.Row.BOTTOM, 5).title(Component.translatable("itemGroup.op")).icon(() -> {
            return new ItemStack(Resources.REGISTERED_ITEMS.get("debug_wip").get());
        }).alignedRight().displayItems((p_341532_, CATEGORY) -> {
            /* Отладка */
            CATEGORY = ADDCATEGORY(CATEGORY, Resources.CATEGORY_Debug);
        }).build());
        CreativeModeTab.Builder INVENTORY_CMT = CreativeModeTab.builder(CreativeModeTab.Row.BOTTOM, 6).title(Component.translatable("itemGroup.inventory")).icon(() -> {
            return new ItemStack(Blocks.CHEST);
        }).backgroundTexture(INVENTORY_BACKGROUND).hideTitle().alignedRight();
        SETTYPE(INVENTORY_CMT,CreativeModeTab.Type.INVENTORY);
        info.setReturnValue((CreativeModeTab)Registry.register(pRegistry, CreativeModeTabs.INVENTORY, INVENTORY_CMT.noScrollBar().build()));
    }

    private static CreativeModeTab.Output ADDCATEGORY(CreativeModeTab.Output CATEGORY, List<String> Items){
        if(Items.size()==0){
            CATEGORY.accept(net.minecraft.world.item.Items.DIAMOND);
        }else{
            Items.forEach(id -> {
                RegistryObject<Item> item = Resources.REGISTERED_ITEMS.get(id);
                if(item!=null) {
                    CATEGORY.accept(item.get());
                }else{
                    LogUtils.getLogger().error("ST+: ID ["+id+"] NOT FOUND IN CREATIVE CATEGORIES!");
                }
            });
        }
        return CATEGORY;
    }

    private static CreativeModeTab.Builder SETTYPE(CreativeModeTab.Builder builder, CreativeModeTab.Type pType){
        Private.Set(builder,"type",pType);
        return pType == CreativeModeTab.Type.SEARCH ? builder.withSearchBar() : builder;
    }
}