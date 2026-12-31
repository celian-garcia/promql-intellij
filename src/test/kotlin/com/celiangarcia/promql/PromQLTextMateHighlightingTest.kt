package com.celiangarcia.promql

import com.intellij.testFramework.fixtures.BasePlatformTestCase
class PromQLTextMateHighlightingTest : BasePlatformTestCase() {
    fun testSharedGrammarHighlightsPromQL() {
        val highlighter = PromQLSyntaxHighlighterFactory().getSyntaxHighlighter(project, null)
        val lexer = highlighter.highlightingLexer
        lexer.start("last_over_time(http_requests_total[5m]) # traffic")

        val tokens = mutableMapOf<String, String>()
        while (lexer.tokenType != null) {
            tokens[lexer.tokenText] = lexer.tokenType.toString()
            lexer.advance()
        }

        assertEquals("FUNCTION", tokens["last_over_time"])
        assertEquals("NUMBER", tokens["5m"])
        assertEquals("COMMENT", tokens["# traffic"])
    }
}
