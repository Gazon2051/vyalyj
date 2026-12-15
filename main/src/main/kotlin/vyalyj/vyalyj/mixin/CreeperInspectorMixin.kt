package vyalyj.vyalyj.mixin

import net.minecraft.world.entity.monster.Creeper
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Inject
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo

@Mixin(Creeper::class)
abstract class CreeperInspectorMixin {

    @Inject(method = arrayOf("<init>"), at = [At("RETURN")])
    private fun inspect(callback: CallbackInfo) {
        val methods = this::class.java.declaredMethods.map { it.name }.sorted()

        System.out.println("=== ALL CREEPER METHODS ===")
        methods.forEach { System.out.println(it) }
        System.out.println("============================")
        System.out.println("Total methods: ${methods.size}")
        System.out.flush()

        val fearMethods = methods.filter {
            it.contains("fear", ignoreCase = true) ||
                    it.contains("creep", ignoreCase = true) ||
                    it.contains("scared", ignoreCase = true) ||
                    it.contains("cat", ignoreCase = true) ||
                    it.contains("feline", ignoreCase = true) ||
                    it.contains("run", ignoreCase = true) ||
                    it.contains("afraid", ignoreCase = true) ||
                    it.contains("escape", ignoreCase = true)
        }

        if (fearMethods.isNotEmpty()) {
            System.out.println("=== POTENTIAL FEAR METHODS ===")
            fearMethods.forEach { System.out.println(it) }
            System.out.println("================================")
            System.out.flush()
        }
    }
}