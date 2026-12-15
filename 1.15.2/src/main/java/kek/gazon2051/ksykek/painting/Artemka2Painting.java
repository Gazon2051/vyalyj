
package kek.gazon2051.ksykek.painting;

import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.RegistryEvent;

import net.minecraft.entity.item.PaintingType;

import kek.gazon2051.ksykek.KsykekModElements;

@KsykekModElements.ModElement.Tag
public class Artemka2Painting extends KsykekModElements.ModElement {
	public Artemka2Painting(KsykekModElements instance) {
		super(instance, 5);
		FMLJavaModLoadingContext.get().getModEventBus().register(this);
	}

	@SubscribeEvent
	public void registerPaintingType(RegistryEvent.Register<PaintingType> event) {
		event.getRegistry().register(new PaintingType(32, 16).setRegistryName("artemka_2"));
	}
}
