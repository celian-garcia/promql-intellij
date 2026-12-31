package com.celiangarcia.promql

import com.intellij.lexer.LexerBase
import com.intellij.psi.tree.IElementType

class PromQLLexer : LexerBase() {
    private var buffer: CharSequence = ""
    private var endOffset = 0
    private var tokenStart = 0
    private var tokenEnd = 0
    private var tokenType: IElementType? = null

    override fun start(buffer: CharSequence, startOffset: Int, endOffset: Int, initialState: Int) {
        this.buffer = buffer
        this.endOffset = endOffset
        tokenStart = startOffset
        tokenEnd = startOffset
        tokenType = null
        advance()
    }

    override fun getState() = 0
    override fun getTokenType() = tokenType
    override fun getTokenStart() = tokenStart
    override fun getTokenEnd() = tokenEnd
    override fun getBufferSequence() = buffer
    override fun getBufferEnd() = endOffset

    override fun advance() {
        tokenStart = tokenEnd
        if (tokenStart >= endOffset) {
            tokenType = null
            return
        }

        val current = buffer[tokenStart]
        tokenType = when {
            current.isWhitespace() -> {
                tokenEnd++
                while (tokenEnd < endOffset && buffer[tokenEnd].isWhitespace()) tokenEnd++
                PromQLTokenTypes.WHITE_SPACE
            }
            current == '#' -> {
                tokenEnd++
                while (tokenEnd < endOffset && buffer[tokenEnd] != '\n' && buffer[tokenEnd] != '\r') tokenEnd++
                PromQLTokenTypes.COMMENT
            }
            current == '"' || current == '\'' || current == '`' -> scanString(current)
            current.isDigit() || current == '.' && hasNextDigit(tokenStart) -> scanNumber()
            current.isLetter() || current == '_' || current == ':' -> scanIdentifier()
            current in "(){}[],;" -> {
                tokenEnd++
                PromQLTokenTypes.BRACKET
            }
            current in "+-*/%^=<>!" -> scanOperator()
            else -> {
                tokenEnd++
                PromQLTokenTypes.BAD_CHARACTER
            }
        }
    }

    private fun scanString(quote: Char): IElementType {
        tokenEnd++
        while (tokenEnd < endOffset) {
            val current = buffer[tokenEnd++]
            if (current == '\\' && tokenEnd < endOffset) {
                tokenEnd++
            } else if (current == quote) {
                break
            }
        }
        return PromQLTokenTypes.STRING
    }

    private fun scanNumber(): IElementType {
        tokenEnd = tokenStart
        while (tokenEnd < endOffset && (buffer[tokenEnd].isDigit() || buffer[tokenEnd] == '.')) tokenEnd++
        if (tokenEnd < endOffset && buffer[tokenEnd] in "eE") {
            val exponentStart = tokenEnd
            tokenEnd++
            if (tokenEnd < endOffset && buffer[tokenEnd] in "+-") tokenEnd++
            val digitStart = tokenEnd
            while (tokenEnd < endOffset && buffer[tokenEnd].isDigit()) tokenEnd++
            if (digitStart == tokenEnd) tokenEnd = exponentStart
        }
        while (tokenEnd < endOffset && buffer[tokenEnd] in "smhdwy") tokenEnd++
        return PromQLTokenTypes.NUMBER
    }

    private fun scanIdentifier(): IElementType {
        tokenEnd++
        while (tokenEnd < endOffset &&
            (buffer[tokenEnd].isLetterOrDigit() || buffer[tokenEnd] == '_' || buffer[tokenEnd] == ':')
        ) {
            tokenEnd++
        }
        return PromQLTokenTypes.classifyIdentifier(buffer.subSequence(tokenStart, tokenEnd).toString())
    }

    private fun scanOperator(): IElementType {
        tokenEnd++
        if (tokenEnd < endOffset &&
            (buffer[tokenStart] == '=' || buffer[tokenStart] == '!' ||
                buffer[tokenStart] == '>' || buffer[tokenStart] == '<') &&
            (buffer[tokenEnd] == '=' || buffer[tokenEnd] == '~')
        ) {
            tokenEnd++
        }
        return PromQLTokenTypes.OPERATOR
    }

    private fun hasNextDigit(offset: Int) = offset + 1 < endOffset && buffer[offset + 1].isDigit()
}
