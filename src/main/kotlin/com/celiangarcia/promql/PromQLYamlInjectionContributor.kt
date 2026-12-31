package com.celiangarcia.promql

import com.intellij.lang.injection.general.Injection
import com.intellij.lang.injection.general.LanguageInjectionContributor
import com.intellij.lang.injection.general.SimpleInjection
import com.intellij.psi.PsiElement
import org.jetbrains.yaml.psi.YAMLKeyValue
import org.jetbrains.yaml.psi.YAMLScalar

class PromQLYamlInjectionContributor : LanguageInjectionContributor {
    override fun getInjection(context: PsiElement): Injection? {
        val scalar = context as? YAMLScalar ?: return null
        val expression = scalar.parent as? YAMLKeyValue ?: return null
        if (expression.keyText != "expr" || !isUnderPrometheusRules(expression)) return null
        return SimpleInjection(PromQLLanguage, "", "", null)
    }

    private fun isUnderPrometheusRules(expression: YAMLKeyValue): Boolean {
        var current: PsiElement? = expression.parent
        var foundRules = false
        while (current != null) {
            if (current is YAMLKeyValue) {
                when (current.keyText) {
                    "rules" -> foundRules = true
                    "groups" -> return foundRules
                }
            }
            current = current.parent
        }
        return false
    }
}
