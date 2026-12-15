
package kek.gazon2051.ksykek.painting;

import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.RegistryEvent;

import net.minecraft.entity.item.PaintingType;

import kek.gazon2051.ksykek.KsykekModElements;

@KsykekModElements.ModElement.Tag
public class ArtemkaPainting extends KsykekModElements.ModElement {
	public ArtemkaPainting(KsykekModElements instance) {
		super(instance, 4);
		FMLJavaModLoadingContext.get().getModEventBus().register(this);
	}

	@SubscribeEvent
	public void registerPaintingType(RegistryEvent.Register<PaintingType> event) {
		event.getRegistry().register(new PaintingType(16, 32).setRegistryName("artemka"));
	}
}
