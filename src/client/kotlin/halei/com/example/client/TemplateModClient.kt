package halei.com.example.client

import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper
import net.minecraft.client.KeyMapping
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.screens.options.LanguageSelectScreen
import org.lwjgl.glfw.GLFW

object TemplateModClient : ClientModInitializer {
	private lateinit var openLanguageKey: KeyMapping

	override fun onInitializeClient() {
		BilingualTooltipHandler.register()

		openLanguageKey = KeyBindingHelper.registerKeyBinding(
			KeyMapping(
				"key.template-mod.open_language",
				GLFW.GLFW_KEY_V,
				"key.category.template-mod"
			)
		)

		ClientTickEvents.END_CLIENT_TICK.register {
			while (openLanguageKey.consumeClick()) {
				val mc = Minecraft.getInstance()
				mc.setScreen(
					LanguageSelectScreen(
						mc.screen ?: return@register,
						mc.options,
						mc.languageManager
					)
				)
			}
		}
	}
}