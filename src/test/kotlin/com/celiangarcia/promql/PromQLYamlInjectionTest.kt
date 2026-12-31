package com.celiangarcia.promql

import com.intellij.testFramework.fixtures.BasePlatformTestCase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull

class PromQLYamlInjectionTest : BasePlatformTestCase() {
    fun testInjectsPrometheusRuleExpressions() {
        val file = myFixture.configureByText(
            "prometheus.rules.yaml",
            """
                groups:
                  - name: example
                    rules:
                      - alert: HighErrorRate
                        expr: rate(http_requests_total[5m]) > 0
                      - record: http_requests:rate5m
                        expr: |
                          rate(http_requests_total[5m])
                """.trimIndent()
        )

        val inlineExpression = myFixture.findInjectedElementAt(file.text.indexOf("rate"))
        val blockExpression = myFixture.findInjectedElementAt(file.text.lastIndexOf("rate"))

        assertNotNull(inlineExpression)
        assertNotNull(blockExpression)
        assertEquals(PromQLLanguage, inlineExpression!!.language)
        assertEquals(PromQLLanguage, blockExpression!!.language)
    }

    fun testDoesNotInjectUnrelatedYamlExpressions() {
        val file = myFixture.configureByText(
            "config.yaml",
            """
                dashboard:
                  expr: some_other_language()
                """.trimIndent()
        )

        val expressionOffset = file.text.indexOf("some_other_language")

        assertNull(myFixture.findInjectedElementAt(expressionOffset))
    }

    override fun getTestDataPath() = ""
}
