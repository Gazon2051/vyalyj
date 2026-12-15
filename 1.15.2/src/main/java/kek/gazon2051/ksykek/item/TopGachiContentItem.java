
package kek.gazon2051.ksykek.item;

import net.minecraftforge.registries.ObjectHolder;

import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Rarity;
import net.minecraft.item.MusicDiscItem;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.Item;

import kek.gazon2051.ksykek.KsykekModElements;

@KsykekModElements.ModElement.Tag
public class TopGachiContentItem extends KsykekModElements.ModElement {
	@ObjectHolder("ksykek:top_gachi_content")
	public static final Item block = null;
	public TopGachiContentItem(KsykekModElements instance) {
		super(instance, 3);
	}

	@Override
	public void initElements() {
		elements.items.add(() -> new MusicDiscItemCustom());
	}
	public static class MusicDiscItemCustom extends MusicDiscItem {
		public MusicDiscItemCustom() {
			super(0, KsykekModElements.sounds.get(new ResourceLocation("ksykek:dead_blonde_right_9ka")),
					new Item.Properties().group(ItemGroup.MISC).maxStackSize(1).rarity(Rarity.RARE));
			setRegistryName("top_gachi_content");
		}
	}
}
