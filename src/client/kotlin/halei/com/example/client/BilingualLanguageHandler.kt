package halei.com.example.client

import com.google.gson.JsonParser
import net.minecraft.client.Minecraft
import net.minecraft.server.packs.resources.ResourceManager
import java.io.InputStreamReader

object BilingualLanguageHandler {
    private var translations: Map<String, String> = emptyMap()
    private var currentCode: String = ""

    fun getTranslation(key: String): String? = translations[key]

    fun reload(code: String) {
        if (code == currentCode || code.isEmpty()) return
        currentCode = code  // Remember what was requested (even if we fallback below)

        val mc = Minecraft.getInstance()
        val resourceManager = mc.resourceManager
        if (resourceManager == null) {
            translations = emptyMap()
            return
        }

        val result = HashMap<String, String>()
        loadCode(resourceManager, code, result)

        // If the requested language has no translation files at all, force fallback
        if (result.isEmpty()) {
            val primaryLang = mc.options.languageCode
            val fallbackCode = if (primaryLang == "zh_cn") "en_us" else "zh_cn"
            if (fallbackCode != code) {
                loadCode(resourceManager, fallbackCode, result)
            }
        }

        translations = result
    }

    fun getAvailableCodes(): List<String> {
        val mc = Minecraft.getInstance()
        val resourceManager = mc.resourceManager ?: return emptyList()
        val codes = LinkedHashSet<String>()
        val resources = resourceManager.listResources("lang") { loc ->
            loc.path.endsWith(".json")
        }
        for (entry in resources) {
            val path = entry.key.path // e.g. "lang/en_us.json"
            val code = path.substringAfterLast('/').removeSuffix(".json")
            if (code.isNotBlank()) codes.add(code)
        }
        return codes.toList().sorted()
    }

    private fun loadCode(manager: ResourceManager, code: String, target: MutableMap<String, String>) {
        val resources = manager.listResources("lang") { loc ->
            loc.path.endsWith("$code.json")
        }
        for (entry in resources) {
            val resource = entry.value
            try {
                resource.open().use { stream ->
                    val json = JsonParser.parseReader(InputStreamReader(stream)).asJsonObject
                    for (jsonEntry in json.entrySet()) {
                        target.putIfAbsent(jsonEntry.key, jsonEntry.value.asString)
                    }
                }
            } catch (_: Exception) { }
        }
    }
}
