package pl.blazejczyk.ramlang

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
    scanner.scan()
    println(scanner.tokens)
}

fun usage(message: String) {
    System.err.println(message)
    System.err.println("Arguments: <input file path>")
    exitProcess(1)
}