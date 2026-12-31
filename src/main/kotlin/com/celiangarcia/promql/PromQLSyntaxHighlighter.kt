package com.celiangarcia.promql

import com.intellij.lexer.Lexer
import com.intellij.lexer.LexerBase
import com.intellij.openapi.editor.DefaultLanguageHighlighterColors
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase
import com.intellij.openapi.fileTypes.SyntaxHighlighterFactory
import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.VirtualFile
import com.intellij.psi.tree.IElementType
import com.intellij.testFramework.LightVirtualFile
import org.jetbrains.plugins.textmate.language.syntax.highlighting.TextMateSyntaxHighlighterFactory
import org.jetbrains.plugins.textmate.language.syntax.lexer.TextMateElementType

class PromQLSyntaxHighlighterFactory : SyntaxHighlighterFactory() {
    override fun getSyntaxHighlighter(project: Project?, virtualFile: VirtualFile?) = PromQLSyntaxHighlighter(project)
}

class PromQLSyntaxHighlighter(private val project: Project?) : SyntaxHighlighterBase() {
    override fun getHighlightingLexer(): Lexer {
        val textMate = TextMateSyntaxHighlighterFactory()
            .getSyntaxHighlighter(project, LightVirtualFile("expression.promql"))
        return PromQLTextMateLexer(textMate.highlightingLexer)
    }

    override fun getTokenHighlights(tokenType: IElementType): Array<TextAttributesKey> = when (tokenType) {
        PromQLTokenTypes.KEYWORD -> pack(DefaultLanguageHighlighterColors.KEYWORD)
        PromQLTokenTypes.FUNCTION -> pack(DefaultLanguageHighlighterColors.FUNCTION_DECLARATION)
        PromQLTokenTypes.IDENTIFIER -> pack(DefaultLanguageHighlighterColors.IDENTIFIER)
        PromQLTokenTypes.NUMBER -> pack(DefaultLanguageHighlighterColors.NUMBER)
        PromQLTokenTypes.STRING -> pack(DefaultLanguageHighlighterColors.STRING)
        PromQLTokenTypes.COMMENT -> pack(DefaultLanguageHighlighterColors.LINE_COMMENT)
        PromQLTokenTypes.OPERATOR -> pack(DefaultLanguageHighlighterColors.OPERATION_SIGN)
        PromQLTokenTypes.BRACKET -> pack(DefaultLanguageHighlighterColors.BRACES)
        else -> emptyArray()
    }
}

// Injected editors require registered token types; TextMate scopes are dynamic.
private class PromQLTextMateLexer(private val delegate: Lexer) : LexerBase() {
    override fun start(buffer: CharSequence, startOffset: Int, endOffset: Int, initialState: Int) =
        delegate.start(buffer, startOffset, endOffset, initialState)

    override fun getState() = delegate.state
    override fun getTokenStart() = delegate.tokenStart
    override fun getTokenEnd() = delegate.tokenEnd
    override fun getBufferSequence() = delegate.bufferSequence
    override fun getBufferEnd() = delegate.bufferEnd
    override fun advance() = delegate.advance()

    override fun getTokenType(): IElementType? {
        val type = delegate.tokenType ?: return null
        val scope = (type as? TextMateElementType)?.scope?.toString() ?: return PromQLTokenTypes.IDENTIFIER
        return when {
            "comment." in scope -> PromQLTokenTypes.COMMENT
            "string." in scope -> PromQLTokenTypes.STRING
            "constant." in scope -> PromQLTokenTypes.NUMBER
            "support.function." in scope -> PromQLTokenTypes.FUNCTION
            "keyword.operator.aggregate." in scope || "keyword.control." in scope -> PromQLTokenTypes.KEYWORD
            "keyword.operator." in scope -> PromQLTokenTypes.OPERATOR
            "punctuation." in scope -> PromQLTokenTypes.BRACKET
            else -> PromQLTokenTypes.IDENTIFIER
        }
    }
}
