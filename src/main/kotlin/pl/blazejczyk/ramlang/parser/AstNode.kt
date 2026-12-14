package pl.blazejczyk.ramlang.parser

import pl.blazejczyk.ramlang.scanner.Token

sealed interface AstNode {
    data class AddNode(
        val labelToken: Token?,
        val addToken: Token,
        val symbolToken: Token,
        val registerToken: Token,
    ) : AstNode

    data class DelNode(
        val labelToken: Token?,
        val delToken: Token,
        val registerToken: Token,
    ) : AstNode

    data class ConditionalJmpNode(
        val labelToken: Token?,
        val jmpToken: Token,
        val symbolToken: Token,
        val registerToken: Token,
        val destinationLabelToken: Token,
    ) : AstNode

    data class UnconditionalJmpNode(
        val labelToken: Token?,
        val jmpToken: Token,
        val destinationLabelToken: Token,
    ) : AstNode

    data class ContinueNode(
        val labelToken: Token?,
    ) : AstNode
}