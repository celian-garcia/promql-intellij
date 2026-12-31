package com.celiangarcia.promql

import com.intellij.lang.ASTNode
import com.intellij.lang.ParserDefinition
import com.intellij.lang.PsiBuilder
import com.intellij.lang.PsiParser
import com.intellij.extapi.psi.ASTWrapperPsiElement
import com.intellij.extapi.psi.PsiFileBase
import com.intellij.openapi.project.Project
import com.intellij.psi.FileViewProvider
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiFile
import com.intellij.psi.TokenType
import com.intellij.psi.tree.IFileElementType
import com.intellij.psi.tree.TokenSet

class PromQLParserDefinition : ParserDefinition {
    override fun createLexer(project: Project?) = PromQLLexer()

    override fun createParser(project: Project?): PsiParser = PsiParser { root, builder ->
        val marker = builder.mark()
        while (builder.tokenType != null) {
            builder.advanceLexer()
        }
        marker.done(root)
        builder.treeBuilt
    }

    override fun getFileNodeType() = FILE
    override fun getWhitespaceTokens() = TokenSet.create(TokenType.WHITE_SPACE)
    override fun getCommentTokens() = TokenSet.create(PromQLTokenTypes.COMMENT)
    override fun getStringLiteralElements() = TokenSet.create(PromQLTokenTypes.STRING)
    override fun createElement(node: ASTNode): PsiElement = ASTWrapperPsiElement(node)
    override fun createFile(viewProvider: FileViewProvider): PsiFile = PromQLFile(viewProvider)

    companion object {
        private val FILE = IFileElementType(PromQLLanguage)
    }
}

private class PromQLFile(viewProvider: FileViewProvider) : PsiFileBase(viewProvider, PromQLLanguage) {
    override fun getFileType() = PromQLFileType.INSTANCE
}
