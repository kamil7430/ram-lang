package pl.blazejczyk.ramlang.scanner

class Scanner(
    private val code: String,
) {
    private val tokens: MutableList<Token> = mutableListOf()

    private var index = 0
    private var line = 1
    private var commentMode = false

    private var literalLength = 0

    fun scan(): List<Token> {
        while (index <= code.length) {
            val char = if (index < code.length) {
                advance()
            } else {
                index++
                '\n'
            }

            when (char) {
                '#' -> {
                    endLiteral()
                    commentMode = true
                }

                ' ', '\t' -> {
                    endLiteral()
                }

                '\n' -> {
                    endLiteral()
                    tokens.add(Token(TokenType.EndOfLine, line))
                    line++
                    commentMode = false
                }

                in 'a'..'z', in 'A'..'Z', in '0'..'9', '_' -> {
                    if (commentMode) continue

                    if (literalLength <= 0 && char in '0'..'9') {
                        tokens.add(Token(TokenType.Symbol(char), line))
                    } else {
                        literalLength++
                    }
                }

                else -> {
                    if (commentMode) continue
                    throw CodeScanningException("Unexpected character $char at line $line.")
                }
            }
        }

        tokens.add(Token(TokenType.EndOfFile, line))

        return tokens
    }

    private fun advance(): Char = code[index++]

    private fun endLiteral() {
        if (literalLength <= 0) return

        val literal = code.substring(index - literalLength - 1, index - 1)
        tokens.add(
            when (literal) {
                "add" -> Token(TokenType.AddKeyword, line)
                "del" -> Token(TokenType.DelKeyword, line)
                "jmp" -> Token(TokenType.JmpKeyword, line)
                "continue" -> Token(TokenType.ContinueKeyword, line)
                else -> Token(TokenType.Literal(literal), line)
            }
        )
        literalLength = 0
    }
}