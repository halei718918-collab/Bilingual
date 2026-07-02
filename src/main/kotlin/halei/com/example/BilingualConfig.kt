package halei.com.example

import com.google.gson.GsonBuilder
import net.fabricmc.loader.api.FabricLoader
import java.io.File

class BilingualConfigData {
    var secondaryLanguage: String = "zh_cn"
    var enabled: Boolean = true
}

object BilingualConfig {
    private val gson = GsonBuilder().setPrettyPrinting().create()
    private val configFile = File(FabricLoader.getInstance().configDir.toFile(), "bilingual.json")

    val data = BilingualConfigData()

    fun load() {
        if (!configFile.exists()) {
            save()
            return
        }
        try {
            configFile.reader().use { reader ->
                val loaded = gson.fromJson(reader, BilingualConfigData::class.java) ?: return
                data.secondaryLanguage = loaded.secondaryLanguage
                data.enabled = loaded.enabled
            }
        } catch (e: Exception) {
            save()
        }
    }

    fun save() {
        configFile.parentFile.mkdirs()
        configFile.writer().use { gson.toJson(data, it) }
    }
}
