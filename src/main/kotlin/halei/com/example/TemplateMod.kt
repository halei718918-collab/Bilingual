package halei.com.example

import com.mojang.brigadier.arguments.StringArgumentType
import com.mojang.brigadier.context.CommandContext
import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback
import net.minecraft.commands.CommandSourceStack
import net.minecraft.commands.Commands
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import org.slf4j.LoggerFactory

object TemplateMod : ModInitializer {
	const val MOD_ID: String = "template-mod"

	private val LOGGER = LoggerFactory.getLogger(MOD_ID)

	override fun onInitialize() {
		BilingualConfig.load()
		registerCommands()
		LOGGER.info("Bilingual Mod initialized!")
	}

	private fun registerCommands() {
		CommandRegistrationCallback.EVENT.register { dispatcher, _, _ ->
			dispatcher.register(
				Commands.literal("bilingual")
					.then(
						Commands.literal("language")
							.then(
								Commands.argument("code", StringArgumentType.word())
									.executes { ctx -> setLanguage(ctx, StringArgumentType.getString(ctx, "code")) }
							)
							.executes { ctx ->
								ctx.source.sendSuccess({
									Component.literal("Current secondary language: ${BilingualConfig.data.secondaryLanguage}")
								}, false)
								1
							}
					)
					.then(
						Commands.literal("toggle")
							.executes { ctx -> toggleBilingual(ctx) }
					)
			)
		}
	}

	private fun setLanguage(ctx: CommandContext<CommandSourceStack>, code: String): Int {
		BilingualConfig.data.secondaryLanguage = code
		BilingualConfig.save()
		ctx.source.sendSuccess({
			Component.literal("Secondary language set to: §a$code")
		}, false)
		return 1
	}

	private fun toggleBilingual(ctx: CommandContext<CommandSourceStack>): Int {
		BilingualConfig.data.enabled = !BilingualConfig.data.enabled
		BilingualConfig.save()
		val status = if (BilingualConfig.data.enabled) "§aenabled" else "§cdisabled"
		ctx.source.sendSuccess({
			Component.literal("Bilingual display is now $status")
		}, false)
		return 1
	}

	fun id(path: String): ResourceLocation
		= ResourceLocation.fromNamespaceAndPath(MOD_ID, path)
}
