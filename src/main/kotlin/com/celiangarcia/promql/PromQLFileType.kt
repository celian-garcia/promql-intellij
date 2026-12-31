package com.celiangarcia.promql

import com.intellij.openapi.fileTypes.LanguageFileType
import javax.swing.Icon

class PromQLFileType private constructor() : LanguageFileType(PromQLLanguage) {
    override fun getName() = "PromQL"
    override fun getDescription() = "Prometheus Query Language"
    override fun getDefaultExtension() = "promql"
    override fun getIcon(): Icon? = null

    companion object {
        @JvmField
        val INSTANCE = PromQLFileType()
    }
}
