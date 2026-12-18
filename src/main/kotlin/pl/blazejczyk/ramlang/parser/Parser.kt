package pl.blazejczyk.ramlang.parser

import pl.blazejczyk.ramlang.scanner.Token
import pl.blazejczyk.ramlang.scanner.TokenType

/* ## Grammar: ##
* program              -> instruction* endOfFile
* instruction          -> endOfLine | label? concrete_instruction endOfLine
*
* concrete_instruction -> add_instruction | del_instruction | jmp_instruction | continue_instruction
* add_instruction      -> 'add' symbol register
* del_instruction      -> 'del' register
* jmp_instruction      -> 'jmp' (symbol register label | label)
* continue_instruction -> 'continue'
*
* label                -> literal
* register             -> literal
* symbol               -> '0' | '1'
* literal              -> ('a'..'z' | 'A'..'Z' | '_') ('a'..'z' | 'A'..'Z' | '0'..'9' | '_')*
* endOfLine            -> '\n'
* endOfFile            -> 'EOF'
* */

class Parser(private val tokens: List<Token>) {
    private val nodes: MutableList<AstNode> = mutableListOf()

    private var index = 0

    fun parse(): List<AstNode> {
        return program()
    }

    private fun program(): List<AstNode> {
        nodes.clear()
        while (peek().tokenType != TokenType.EndOfFile) {
            if (peek().tokenType is TokenType.EndOfLine) {
                advance()
            } else {
                nodes.add(instruction())
            }
        }
        match(TokenType.EndOfFile)
        return nodes
    }

    private fun instruction(): AstNode {
        val token = peek()
        var label: AstNode.LiteralNode? = null
        if (token.tokenType is TokenType.Literal) {
            label = AstNode.LiteralNode(token.tokenType.value)
            advance()
        }
        val node = concreteFunction(label)
        match(TokenType.EndOfLine)
        return node
    }

    private fun concreteFunction(label: AstNode.LiteralNode?): AstNode {
        val token = peek()
        return when (token.tokenType) {
            TokenType.AddKeyword -> addInstruction(label)
            TokenType.DelKeyword -> delInstruction(label)
            TokenType.JmpKeyword -> jmpInstruction(label)
            TokenType.ContinueKeyword -> continueInstruction(label)
            else -> throw CodeParsingException("Unexpected token type: ${token.tokenType}, expected keyword on line ${token.line}.")
        }
    }

    private fun addInstruction(label: AstNode.LiteralNode?): AstNode.AddNode {
        match(TokenType.AddKeyword)
        val symbol = symbol()
        val register = literal()
        return AstNode.AddNode(label, symbol, register)
    }

    private fun delInstruction(label: AstNode.LiteralNode?): AstNode.DelNode {
        match(TokenType.DelKeyword)
        val register = literal()
        return AstNode.DelNode(label, register)
    }

    private fun jmpInstruction(label: AstNode.LiteralNode?): AstNode {
        match(TokenType.JmpKeyword)
        val token = peek()
        when (peek().tokenType) {
            is TokenType.Symbol -> {
                val symbol = symbol()
                val register = literal()
                val destinationLabel = literal()
                return AstNode.ConditionalJmpNode(label, symbol, register, destinationLabel)
            }
            is TokenType.Literal -> {
                val destinationLabel = literal()
                return AstNode.UnconditionalJmpNode(label, destinationLabel)
            }
            else -> throw CodeParsingException("Unexpected token type: ${token.tokenType}, expected literal or symbol on line ${token.line}.")
        }
    }

    private fun continueInstruction(label: AstNode.LiteralNode?): AstNode.ContinueNode {
        match(TokenType.ContinueKeyword)
        return AstNode.ContinueNode(label)
    }

    private fun symbol(): AstNode.SymbolNode {
        val token = advance()
        if (token.tokenType !is TokenType.Symbol) {
            throw CodeParsingException("Unexpected token type: ${token.tokenType}, expected symbol on line ${token.line}.")
        }
        return AstNode.SymbolNode(token.tokenType.symbol)
    }

    private fun literal(): AstNode.LiteralNode {
        val token = advance()
        if (token.tokenType !is TokenType.Literal) {
            throw CodeParsingException("Unexpected token type: ${token.tokenType}, expected literal on line ${token.line}.")
        }
        return AstNode.LiteralNode(token.tokenType.value)
    }

    private fun advance() = tokens[index++]

    private fun peek() = tokens[index]

    private fun match(tokenType: TokenType) {
        val token = advance()
        if (token.tokenType != tokenType) {
            throw CodeParsingException("Unexpected token type: ${token.tokenType}, expected: $tokenType on line ${token.line}")
        }
    }
}