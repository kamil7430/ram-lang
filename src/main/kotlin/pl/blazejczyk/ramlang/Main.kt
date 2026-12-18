package pl.blazejczyk.ramlang

import pl.blazejczyk.ramlang.interpreter.Interpreter
import pl.blazejczyk.ramlang.parser.Parser
import pl.blazejczyk.ramlang.scanner.Scanner
import java.io.File
import kotlin.system.exitProcess

fun main(args: Array<String>) {
    println("--==## Welcome to RAMlang parser! ##==--\n")

    if (args.isEmpty()) {
        usage("File path not provided!")
    }
    if (args.size > 1) {
        usage("Too many arguments provided!")
    }

    val inputFilePath = args[0]
    println("Reading a file from the provided path: $inputFilePath")

    val inputFile = File(inputFilePath)
    val code = inputFile.readText()

    val scanner = Scanner(code)
    val tokens = scanner.scan()

    val parser = Parser(tokens)
    val nodes = parser.parse()

    val interpreter = Interpreter(nodes)
    val registers = interpreter.interpret()

    println("\nResults:")
    for (register in registers) {
        println(register)
    }
}

fun usage(message: String) {
    System.err.println(message)
    System.err.println("Arguments: <input file path>")
    exitProcess(1)
}