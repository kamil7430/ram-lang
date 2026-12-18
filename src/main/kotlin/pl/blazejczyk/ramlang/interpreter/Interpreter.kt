package pl.blazejczyk.ramlang.interpreter

import pl.blazejczyk.ramlang.parser.AstNode

class Interpreter(private val nodes: List<AstNode>) {
    private val registers: MutableMap<String, StringBuilder> = mutableMapOf()
    private val labels: MutableMap<String, Int> = mutableMapOf()

    private var index = 0

    fun interpret(): Map<String, String> {
        registers.clear()
        labels.clear()
        while (index < nodes.size) {
            val node = nodes[index]
            when (node) {
                is AstNode.AddNode -> interpretAddNode(node)
                is AstNode.DelNode -> interpretDelNode(node)
                is AstNode.ConditionalJmpNode -> interpretConditionalJmpNode(node)
                is AstNode.UnconditionalJmpNode -> interpretUnconditionalJmpNode(node)
                is AstNode.ContinueNode -> return registers.map { (k, v) -> Pair(k, v.toString()) }.toMap()
                else -> throw CodeInterpretingException("Unexpected statement ${node.javaClass} as top level statement.")
            }
            index++
        }
        throw CodeInterpretingException("Unexpected end of program. The program should always end with the 'continue' keyword.")
    }

    private fun interpretAddNode(node: AstNode.AddNode) {
        handleLabelDefinition(node.label)
        val symbol = node.symbol.symbol
        val regName = checkRegisterNameShadowing(node.register.value)
        registers.getOrPut(regName) { StringBuilder() }.append(symbol)
    }

    private fun interpretDelNode(node: AstNode.DelNode) {
        handleLabelDefinition(node.label)
        val regName = checkRegisterNameShadowing(node.register.value)
        registers[regName]?.deleteAt(0)
    }

    private fun interpretConditionalJmpNode(node: AstNode.ConditionalJmpNode) {
        handleLabelDefinition(node.label)
        val symbol = node.symbol.symbol
        val regName = checkRegisterNameShadowing(node.register.value)
        val destLabel = node.destinationLabel.value
        if (registers[regName]?.startsWith(symbol) == true) {
            jumpTo(destLabel)
        }
    }

    private fun interpretUnconditionalJmpNode(node: AstNode.UnconditionalJmpNode) {
        handleLabelDefinition(node.label)
        val destLabel = node.destinationLabel.value
        jumpTo(destLabel)
    }

    private fun handleLabelDefinition(node: AstNode.LiteralNode?) {
        if (node == null) return
        val label = node.value
        if (labels.containsKey(label)) {
            throw CodeInterpretingException("The following label name '$label' is already defined.")
        }
        if (registers.containsKey(label)) {
            System.err.println("Warning: The following label '$label' has the same name as a register. This can " +
                "lead to hard-to-catch errors.")
        }
        labels.put(label, index)
    }

    private fun checkRegisterNameShadowing(name: String): String {
        if (labels.containsKey(name)) {
            System.err.println("Warning: The following register '$name' has the same name as a label. This can " +
                "lead to hard-to-catch errors.")
        }
        return name
    }

    private fun jumpTo(label: String) {
        val newIndex = labels[label]
        if (newIndex == null) {
            throw CodeInterpretingException("The following label '$label' does not exist.")
        }
        index = newIndex
    }
}