package kek.gazon2051.ksykek.procedures;

import net.minecraft.entity.Entity;

import kek.gazon2051.ksykek.KsykekModElements;
import kek.gazon2051.ksykek.KsykekMod;

import java.util.Map;

@KsykekModElements.ModElement.Tag
public class SosynOnInitialEntitySpawnProcedure extends KsykekModElements.ModElement {
	public SosynOnInitialEntitySpawnProcedure(KsykekModElements instance) {
		super(instance, 7);
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				KsykekMod.LOGGER.warn("Failed to load dependency entity for procedure SosynOnInitialEntitySpawn!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		if (((entity.getPosY()) >= 50)) {
			if (!entity.world.isRemote)
				entity.remove();
		}
	}
}
