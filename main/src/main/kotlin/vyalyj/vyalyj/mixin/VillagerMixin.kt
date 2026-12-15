package vyalyj.vyalyj.mixin

import net.minecraft.world.entity.ai.goal.AvoidEntityGoal
import net.minecraft.world.entity.monster.Creeper
import net.minecraft.world.entity.npc.villager.Villager
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Inject
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo

@Mixin(Villager::class)
abstract class VillagerMixin {

    @Inject(
        method = arrayOf("<init>"),
        at = [At("RETURN")]
    )
    private fun addAvoidCreeperGoal(callback: CallbackInfo) {
        val instance = this as Villager
        instance.goalSelector.addGoal(1, AvoidEntityGoal(instance, Creeper::class.java, 8.0F, 1.0, 1.2))
        println("Villager fear of creepers added!")
    }
}