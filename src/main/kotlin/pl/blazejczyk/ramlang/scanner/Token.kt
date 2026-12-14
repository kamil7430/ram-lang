package pl.blazejczyk.ramlang.scanner

data class Token(
    val tokenType: TokenType,
    val line: Int,
)