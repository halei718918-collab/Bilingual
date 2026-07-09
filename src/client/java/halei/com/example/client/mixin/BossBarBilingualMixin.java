package halei.com.example.client.mixin;

import halei.com.example.BilingualConfig;
import halei.com.example.client.BilingualLanguageHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.BossHealthOverlay;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.BossEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BossHealthOverlay.class)
public class BossBarBilingualMixin {

    @Inject(method = "drawBar", at = @At("TAIL"))
    private void onDrawBar(GuiGraphics guiGraphics, int x, int y, BossEvent bossEvent, CallbackInfo ci) {
        if (!BilingualConfig.INSTANCE.getData().getEnabled()) return;
        String secondaryCode = BilingualConfig.INSTANCE.getData().getSecondaryLanguage();
        if (secondaryCode == null || secondaryCode.isEmpty()) return;

        Component name = bossEvent.getName();
        String key = null;
        if (name instanceof MutableComponent mc && mc.getContents() instanceof TranslatableContents t) {
            key = t.getKey();
        }
        if (key == null) return;

        BilingualLanguageHandler.INSTANCE.reload(secondaryCode);
        String secondaryName = BilingualLanguageHandler.INSTANCE.getTranslation(key);
        if (secondaryName == null || secondaryName.isEmpty() || secondaryName.equals(key)) return;

        Font font = Minecraft.getInstance().font;
        String primaryName = name.getString();
        if (primaryName.equals(secondaryName)) return;
        // Draw the secondary name right after the primary, at the same y level
        guiGraphics.drawString(font, Component.literal("  " + secondaryName),
                x + 91 + font.width(primaryName) / 2 + 4, y - 10, 0xFFFFFF, false);
    }
}
