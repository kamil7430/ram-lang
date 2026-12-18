package pl.blazejczyk.ramlang.parser

sealed interface AstNode {
    data class SymbolNode(
        val symbol: Char,
    ) : AstNode

    data class LiteralNode(
        val value: String,
    ) : AstNode

    data class AddNode(
        val label: LiteralNode?,
        val symbol: SymbolNode,
        val register: LiteralNode,
    ) : AstNode

    data class DelNode(
        val label: LiteralNode?,
        val register: LiteralNode,
    ) : AstNode

    data class ConditionalJmpNode(
        val label: LiteralNode?,
        val symbol: SymbolNode,
        val register: LiteralNode,
        val destinationLabel: LiteralNode,
    ) : AstNode

    data class UnconditionalJmpNode(
        val label: LiteralNode?,
        val destinationLabel: LiteralNode,
    ) : AstNode

    data class ContinueNode(
        val label: LiteralNode?,
    ) : AstNode
}