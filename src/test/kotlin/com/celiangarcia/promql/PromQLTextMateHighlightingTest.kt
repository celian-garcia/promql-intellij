package com.celiangarcia.promql

import com.intellij.testFramework.fixtures.BasePlatformTestCase
import org.jetbrains.plugins.textmate.language.syntax.lexer.TextMateElementType

class PromQLTextMateHighlightingTest : BasePlatformTestCase() {
    fun testSharedGrammarHighlightsPromQL() {
        val highlighter = PromQLSyntaxHighlighterFactory().getSyntaxHighlighter(project, null)
        val lexer = highlighter.highlightingLexer
        lexer.start("rate(http_requests_total[5m]) # traffic")

        val scopes = mutableMapOf<String, String>()
        while (lexer.tokenType != null) {
            val type = lexer.tokenType
            if (type is TextMateElementType) {
                scopes[lexer.tokenText.toString()] = type.scope.toString()
            }
            lexer.advance()
        }

        assertTrue("Expected a TextMate function scope: $scopes", scopes["rate"]?.contains("support.function.promql") == true)
        assertTrue("Expected a TextMate duration scope: $scopes", scopes["5m"]?.contains("constant.numeric.duration.promql") == true)
        assertTrue("Expected a TextMate comment scope: $scopes", scopes["# traffic"]?.contains("comment.line.number-sign.promql") == true)
    }
}
