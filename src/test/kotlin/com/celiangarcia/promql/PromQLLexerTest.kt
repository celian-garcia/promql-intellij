package com.celiangarcia.promql

import com.intellij.psi.TokenType
import org.junit.Assert.assertEquals
import org.junit.Test

class PromQLLexerTest {
    @Test
    fun `tokenizes the common query constructs`() {
        val lexer = PromQLLexer()
        lexer.start("""rate(http_requests_total{status="500"}[5m]) > 0 # alert""")

        val tokens = mutableListOf<Pair<String, String>>()
        while (lexer.tokenType != null) {
            tokens += lexer.tokenType!!.toString() to lexer.tokenText.toString()
            lexer.advance()
        }

        assertEquals(
            listOf(
                "IDENTIFIER" to "rate",
                "BRACKET" to "(",
                "IDENTIFIER" to "http_requests_total",
                "BRACKET" to "{",
                "IDENTIFIER" to "status",
                "OPERATOR" to "=",
                "STRING" to "\"500\"",
                "BRACKET" to "}",
                "BRACKET" to "[",
                "NUMBER" to "5m",
                "BRACKET" to "]",
                "BRACKET" to ")",
                "WHITE_SPACE" to " ",
                "OPERATOR" to ">",
                "WHITE_SPACE" to " ",
                "NUMBER" to "0",
                "WHITE_SPACE" to " ",
                "COMMENT" to "# alert"
            ),
            tokens
        )
    }
}
