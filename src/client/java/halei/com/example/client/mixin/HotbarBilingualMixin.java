package halei.com.example.client.mixin;

import halei.com.example.BilingualConfig;
import halei.com.example.client.BilingualLanguageHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Gui.class)
public class HotbarBilingualMixin {

    @Redirect(
        method = "renderSelectedItemName",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getHoverName()Lnet/minecraft/network/chat/Component;")
    )
    private Component appendBilingualToHotbar(ItemStack stack) {
        Component original = stack.getHoverName();
        if (!BilingualConfig.INSTANCE.getData().getEnabled()) return original;

        String code = BilingualConfig.INSTANCE.getData().getSecondaryLanguage();
        if (code.isEmpty()) return original;

        BilingualLanguageHandler.INSTANCE.reload(code);

        if (Minecraft.getInstance().player == null) return original;

        String descId = stack.getItem().getDescriptionId();
        String secondaryName = BilingualLanguageHandler.INSTANCE.getTranslation(descId);
        if (secondaryName == null || secondaryName.isEmpty() || secondaryName.equals(descId)) return original;

        if (original.getString().equals(secondaryName)) return original;

        return Component.literal("")
                .append(original)
                .append(Component.literal("  "))
                .append(Component.literal(secondaryName).withStyle(original.getStyle()));
    }
}
