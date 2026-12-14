package pl.blazejczyk.ramlang.parser

import pl.blazejczyk.ramlang.scanner.Token
import pl.blazejczyk.ramlang.scanner.TokenType

/* ## Grammar: ##
* program              -> instruction* endOfFile
* instruction          -> label? concrete_instruction endOfLine
*
* concrete_instruction -> add_instruction | del_instruction | jmp_instruction | continue_instruction
* add_instruction      -> 'add' symbol register
* del_instruction      -> 'del' register
* jmp_instruction      -> 'jmp' (symbol register label | label)
* continue_instruction -> 'continue'
*
* symbol               -> '0' | '1'
* register             -> ('a'..'z' | 'A'..'Z' | '_') ('a'..'z' | 'A'..'Z' | '0'..'9' | '_')*
*
* endOfLine            -> '\n'
* endOfFile            -> 'EOF'
* */

class Parser(private val tokens: List<Token>) {
    val nodes: MutableList<AstNode> = mutableListOf()

    private var index = 0

    fun parse(): List<AstNode> {
        program()
        return nodes
    }

    private fun program() {
        while (peek().tokenType != TokenType.EndOfFile) {
            instruction()
        }

        match(TokenType.EndOfFile)
    }

    private fun instruction() {
        val token = peek()
        var label: Token? = null

        if (token.tokenType is TokenType.Literal) {
            label = token
        }

        concreteFunction(label)

        match(TokenType.EndOfLine)
    }

    private fun concreteFunction(label: Token?) {
        val token = peek()

        when (token.tokenType) {
            TokenType.AddKeyword -> TODO()
            TokenType.DelKeyword -> TODO()
            TokenType.JmpKeyword -> TODO()
            TokenType.ContinueKeyword -> TODO()
            else -> throw CodeParsingException("Unexpected token type: ${token.tokenType} on ${token.line}.")
        }
    }

    private fun advance() = tokens[index++]

    private fun peek() = tokens[index]

    private fun match(tokenType: TokenType) {
        val token = advance()
        if (token.tokenType != tokenType) {
            throw CodeParsingException("Unexpected token type: ${token.tokenType}, expected: $tokenType on " +
                "line ${token.line}")
        }
    }
}