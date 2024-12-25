package woowz.lib.survivaltools.mixin;

import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;


@Mixin(EntityRenderer.class)
public class MixinEntityRenderer<T extends Entity> { }
