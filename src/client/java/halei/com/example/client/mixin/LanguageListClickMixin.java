package halei.com.example.client.mixin;

import halei.com.example.BilingualConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractSelectionList;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

/**
 * Handles language list clicks at the list level.
 * - Ctrl+Click → let vanilla run (select primary)
 * - Shift+Click → cancel vanilla, set secondary via config, update selection via reflection
 * - Plain click → cancel vanilla, just play sound (no language change)
 */
@Mixin(targets = "net.minecraft.client.gui.components.AbstractContainerEventHandler")
public class LanguageListClickMixin {

    @Unique
    private boolean bilingual$processing = false;

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void onLanguageListClick(double mouseX, double mouseY, int button,
                                     CallbackInfoReturnable<Boolean> cir) {
        if (!((Object) this instanceof AbstractSelectionList)) return;
        List<?> entries = ((AbstractSelectionList<?>) (Object) this).children();
        if (entries.isEmpty() || !(entries.get(0) instanceof LanguageEntryAccessor)) return;
        if (button != 0) return;
        if (bilingual$processing) return;
        bilingual$processing = true;
        try {

        for (int i = 0; i < entries.size(); i++) {
            int top = getRowTop(i);
            int bottom = getRowBottom(i);
            int left = getRowLeft();
            int right = left + getRowWidth();

            if (mouseY >= top && mouseY < bottom && mouseX >= left && mouseX < right) {
                Object entry = entries.get(i);
                if (!(entry instanceof LanguageEntryAccessor accessor)) continue;

                String code = accessor.getCode();
                if (code == null) break;

                Minecraft mc = Minecraft.getInstance();

                if (Screen.hasControlDown()) {
                    // Ctrl+Click → let vanilla run (select primary)
                    return;
                } else if (Screen.hasShiftDown()) {
                    // Shift+Click → set secondary, cancel vanilla
                    BilingualConfig.INSTANCE.getData().setSecondaryLanguage(code);
                    BilingualConfig.INSTANCE.save();
                    updateSelection(entry);
                    mc.getSoundManager().play(
                            SimpleSoundInstance.forUI(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F)
                    );
                    cir.setReturnValue(true);
                    return;
                } else {
                    // Plain click → cancel, just play sound
                    mc.getSoundManager().play(
                            SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F)
                    );
                    cir.setReturnValue(true);
                    return;
                }
            }
        }
        } finally {
            bilingual$processing = false;
        }
    }

    @Unique
    private int getRowTop(int index) {
        try { return (int) AbstractSelectionList.class.getDeclaredMethod("getRowTop", int.class).invoke(this, index); }
        catch (Exception e) { return 0; }
    }

    @Unique
    private int getRowBottom(int index) {
        try { return (int) AbstractSelectionList.class.getDeclaredMethod("getRowBottom", int.class).invoke(this, index); }
        catch (Exception e) { return 0; }
    }

    @Unique
    private int getRowLeft() {
        try { return (int) AbstractSelectionList.class.getDeclaredMethod("getRowLeft").invoke(this); }
        catch (Exception e) { return 0; }
    }

    @Unique
    private int getRowWidth() {
        try { return (int) AbstractSelectionList.class.getDeclaredMethod("getRowWidth").invoke(this); }
        catch (Exception e) { return 0; }
    }

    @Unique
    private void updateSelection(Object entry) {
        // Walk up class hierarchy to find setSelected (in case of overrides)
        Class<?> clz = this.getClass();
        while (clz != null && clz != Object.class) {
            try {
                java.lang.reflect.Method m = clz.getDeclaredMethod("setSelected", Object.class);
                m.setAccessible(true);
                m.invoke(this, entry);
                return;
            } catch (NoSuchMethodException e) {
                clz = clz.getSuperclass();
            } catch (Exception e) {
                return;
            }
        }
    }
}
