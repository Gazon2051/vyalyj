package vyalyj.vyalyj.mixin

import net.minecraft.world.entity.ai.goal.AvoidEntityGoal
import net.minecraft.world.entity.ai.goal.Goal
import net.minecraft.world.entity.ai.goal.GoalSelector
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal
import net.minecraft.world.entity.animal.pig.Pig
import net.minecraft.world.entity.monster.Creeper
import net.minecraft.world.entity.npc.villager.Villager
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Inject
import org.spongepowered.asm.mixin.injection.Redirect
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo

@Mixin(Creeper::class)
abstract class CreeperMixin {

    // Перехватываем ВСЕ вызовы addGoal для GoalSelector
    @Redirect(
        method = arrayOf("registerGoals"),
        at = At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/ai/goal/GoalSelector;addGoal(ILnet/minecraft/world/entity/ai/goal/Goal;)V"
        )
    )
    private fun redirectAllGoals(selector: GoalSelector, priority: Int, goal: Goal) {
        // Пропускаем все AvoidEntityGoal (цели избегания)
        if (goal is AvoidEntityGoal<*>) {
            return // Просто игнорируем — не добавляем
        }
        // Остальные цели добавляем как есть
        selector.addGoal(priority, goal)
    }

    // Добавляем цель избегания свиней
    @Inject(
        method = arrayOf("registerGoals"),
        at = [At("RETURN")]
    )
    private fun addPigAvoidGoal(callback: CallbackInfo) {
        val instance = this as Creeper
        // Добавляем цель избегания свиней с приоритетом 3
        instance.goalSelector.addGoal(3, AvoidEntityGoal(instance, Pig::class.java, 6.0F, 1.0, 1.2))
        println("Pig avoid goal added!")
    }

    @Inject(
        method = arrayOf("registerGoals"),
        at = [At("RETURN")]
    )
    private fun addVillagerAttackGoal(callback: CallbackInfo) {
        val instance = this as Creeper
        try {
            var field: java.lang.reflect.Field? = null
            var clazz: Class<*>? = Creeper::class.java

            while (clazz != null) {
                try {
                    field = clazz.getDeclaredField("targetSelector")
                    break
                } catch (e: NoSuchFieldException) {
                    clazz = clazz.superclass
                }
            }

            if (field != null) {
                field.isAccessible = true
                val selector = field.get(instance) as GoalSelector

                selector.addGoal(
                    0,
                    NearestAttackableTargetGoal(
                        instance,
                        Villager::class.java,
                        true
                    )
                )
                println("Villager attack goal added successfully!")
            }
        } catch (e: Exception) {
            println("Failed to add villager attack goal: ${e.message}")
        }
    }

    @Inject(
        method = arrayOf("tick"),
        at = [At("HEAD")]
    )
    private fun onTick(callback: CallbackInfo) {
        val instance = this as Creeper
        val target = instance.target

        if (target is Villager) {
            val distance = instance.distanceTo(target)
            if (distance < 1.0 && !instance.isIgnited) {
                instance.ignite()
                println("Creeper ignited near villager at distance: $distance")
            }
        }
    }
}