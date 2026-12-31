package com.celiangarcia.promql

import com.intellij.openapi.editor.DefaultLanguageHighlighterColors
import com.intellij.openapi.editor.HighlighterColors
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase
import com.intellij.openapi.fileTypes.SyntaxHighlighterFactory
import com.intellij.openapi.project.Project
import com.intellij.psi.tree.IElementType
import com.intellij.openapi.vfs.VirtualFile

class PromQLSyntaxHighlighter : SyntaxHighlighterBase() {
    override fun getHighlightingLexer() = PromQLLexer()

    override fun getTokenHighlights(tokenType: IElementType): Array<TextAttributesKey> = when (tokenType) {
        PromQLTokenTypes.KEYWORD -> pack(DefaultLanguageHighlighterColors.KEYWORD)
        PromQLTokenTypes.FUNCTION -> pack(DefaultLanguageHighlighterColors.FUNCTION_DECLARATION)
        PromQLTokenTypes.IDENTIFIER -> pack(DefaultLanguageHighlighterColors.IDENTIFIER)
        PromQLTokenTypes.NUMBER -> pack(DefaultLanguageHighlighterColors.NUMBER)
        PromQLTokenTypes.STRING -> pack(DefaultLanguageHighlighterColors.STRING)
        PromQLTokenTypes.COMMENT -> pack(DefaultLanguageHighlighterColors.LINE_COMMENT)
        PromQLTokenTypes.OPERATOR -> pack(DefaultLanguageHighlighterColors.OPERATION_SIGN)
        PromQLTokenTypes.BRACKET -> pack(DefaultLanguageHighlighterColors.BRACES)
        PromQLTokenTypes.BAD_CHARACTER -> pack(HighlighterColors.BAD_CHARACTER)
        else -> emptyArray()
    }
}

class PromQLSyntaxHighlighterFactory : SyntaxHighlighterFactory() {
    override fun getSyntaxHighlighter(project: Project?, virtualFile: VirtualFile?) = PromQLSyntaxHighlighter()
}
