package halei.com.example.client.mixin;

import halei.com.example.BilingualConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Mixin into LanguageSelectScreen.LanguageSelectionList.Entry
 * to draw blue/yellow borders on primary/secondary languages.
 */
@Mixin(targets = "net.minecraft.client.gui.screens.options.LanguageSelectScreen$LanguageSelectionList$Entry")
public class LanguageEntryMixin {

    @Inject(method = "render", at = @At("TAIL"))
    private void onRenderBorder(GuiGraphics guiGraphics, int index, int top, int left, int width,
                                int height, int mouseX, int mouseY, boolean hovering, float partialTick,
                                CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        String primary = mc.getLanguageManager().getSelected();
        String secondary = BilingualConfig.INSTANCE.getData().getSecondaryLanguage();
        if (secondary == null || secondary.isEmpty()) return;

        String code = ((LanguageEntryAccessor) this).getCode();
        if (code == null) return;

        if (code.equals(primary)) {
            guiGraphics.renderOutline(left, top, width, height, 0xFF4488FF);
        } else if (code.equals(secondary)) {
            guiGraphics.renderOutline(left, top, width, height, 0xFFFFDD44);
        }
    }
}
