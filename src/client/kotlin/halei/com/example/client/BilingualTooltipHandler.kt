package halei.com.example.client

import halei.com.example.BilingualConfig
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback
import net.minecraft.network.chat.Component
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.TooltipFlag

object BilingualTooltipHandler {
    fun register() {
        ItemTooltipCallback.EVENT.register(
            ItemTooltipCallback { stack: ItemStack, _: Item.TooltipContext, _: TooltipFlag, lines: List<Component> ->
                val mutableLines = lines as MutableList<Component>
                val config = BilingualConfig.data
                if (!config.enabled || mutableLines.isEmpty()) return@ItemTooltipCallback

                val code = config.secondaryLanguage
                if (code.isEmpty()) return@ItemTooltipCallback

                BilingualLanguageHandler.reload(code)

                val descId = stack.item.descriptionId
                val secondaryName = BilingualLanguageHandler.getTranslation(descId)
                if (secondaryName == null || secondaryName.isEmpty() || secondaryName == descId) return@ItemTooltipCallback

                val original = mutableLines[0]
                val style = original.style
                val primaryName = original.string

                if (primaryName == secondaryName) return@ItemTooltipCallback

                mutableLines[0] = Component.literal("")
                    .append(Component.literal(primaryName).withStyle(style))
                    .append(Component.literal("  "))
                    .append(Component.literal(secondaryName).withStyle(style))
            }
        )
    }
}
