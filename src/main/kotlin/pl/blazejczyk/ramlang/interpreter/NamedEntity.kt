package pl.blazejczyk.ramlang.interpreter

sealed interface NamedEntity {
    data class Label(val destinationIndex: Int) : NamedEntity
    data class Register(var content: StringBuilder) : NamedEntity
}