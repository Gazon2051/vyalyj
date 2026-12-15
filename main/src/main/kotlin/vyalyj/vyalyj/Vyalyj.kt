package vyalyj.vyalyj

import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents
import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import net.minecraft.resources.Identifier
import org.slf4j.LoggerFactory

object Vyalyj : ModInitializer {
	const val MOD_ID: String = "vyalyj"

	private val LOGGER = LoggerFactory.getLogger(MOD_ID)

	override fun onInitialize() {
		LOGGER.info("Hello Fabric world!")

		// Регистрируем событие входа игрока
		ServerPlayConnectionEvents.JOIN.register { handler, sender, server ->
			val player = handler.player

			// Создаём сообщение с форматированием
			val message = Component.literal("")
				.append(Component.literal("Шах-Криперы ").withStyle(ChatFormatting.RED, ChatFormatting.BOLD))
				.append(Component.literal("захватили мир! ").withStyle(ChatFormatting.GOLD))
				.append(Component.literal("Они боятся ").withStyle(ChatFormatting.YELLOW))
				.append(Component.literal("СВИНЕЙ!").withStyle(ChatFormatting.GREEN, ChatFormatting.BOLD))

			// Отправляем сообщение игроку
			player.sendSystemMessage(message)
		}

		LOGGER.info("Player join listener registered!")
	}

	fun id(path: String): Identifier
			= Identifier.fromNamespaceAndPath(MOD_ID, path)
}