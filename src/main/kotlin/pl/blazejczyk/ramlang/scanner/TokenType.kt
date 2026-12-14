package pl.blazejczyk.ramlang.scanner

sealed interface TokenType {
    // Keywords
    data object AddKeyword : TokenType
    data object DelKeyword : TokenType
    data object JmpKeyword : TokenType
    data object ContinueKeyword : TokenType

    // Texts
    data class Symbol(val symbol: Char) : TokenType
    data class Literal(val value: String) : TokenType

    // Punctuation
    data object EndOfLine : TokenType
    data object EndOfFile : TokenType
}