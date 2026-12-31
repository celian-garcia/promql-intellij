package com.celiangarcia.promql

import com.intellij.ide.plugins.PluginManagerCore
import com.intellij.openapi.extensions.PluginId
import org.jetbrains.plugins.textmate.api.TextMateBundleProvider

class PromQLTextMateBundleProvider : TextMateBundleProvider {
    override fun getBundles(): List<TextMateBundleProvider.PluginBundle> {
        val plugin = requireNotNull(PluginManagerCore.getPlugin(PluginId.getId("com.celiangarcia.promql")))
        return listOf(TextMateBundleProvider.PluginBundle("PromQL", plugin.pluginPath.resolve("textmate")))
    }
}
