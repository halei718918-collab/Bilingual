package halei.com.example.client.mixin;

/**
 * Accessor interface for LanguageSelectScreen.LanguageSelectionList.Entry
 * to access the private 'code' (language code) field.
 */
@org.spongepowered.asm.mixin.Mixin(targets = "net.minecraft.client.gui.screens.options.LanguageSelectScreen$LanguageSelectionList$Entry")
public interface LanguageEntryAccessor {

    @org.spongepowered.asm.mixin.gen.Accessor("code")
    String getCode();
}
