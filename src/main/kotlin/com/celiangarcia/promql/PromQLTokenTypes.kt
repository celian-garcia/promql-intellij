package com.celiangarcia.promql

import com.intellij.psi.TokenType
import com.intellij.psi.tree.IElementType

object PromQLTokenTypes {
    val KEYWORD: IElementType = PromQLTokenType("KEYWORD")
    val FUNCTION: IElementType = PromQLTokenType("FUNCTION")
    val IDENTIFIER: IElementType = PromQLTokenType("IDENTIFIER")
    val NUMBER: IElementType = PromQLTokenType("NUMBER")
    val STRING: IElementType = PromQLTokenType("STRING")
    val COMMENT: IElementType = PromQLTokenType("COMMENT")
    val OPERATOR: IElementType = PromQLTokenType("OPERATOR")
    val BRACKET: IElementType = PromQLTokenType("BRACKET")
    val BAD_CHARACTER: IElementType = PromQLTokenType("BAD_CHARACTER")
    val WHITE_SPACE: IElementType = TokenType.WHITE_SPACE

    private class PromQLTokenType(debugName: String) : IElementType(debugName, PromQLLanguage)
}
