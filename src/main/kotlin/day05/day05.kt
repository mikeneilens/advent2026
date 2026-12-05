package day05

import kotlin.math.pow

fun sayHello() = "Hello"

fun part1(data:List<String>):Long {
    val functions = data.convertToFunctions()
    val functionPermutations = permutations(functions, 3)
    val resultsOfEachPermutation = functionPermutations.map{ functions -> functions.fold(0L){ a, f -> f(a)}}
    return resultsOfEachPermutation.distinct().sum()
}

fun part2(data:List<String>):Long {
    val foundNumbers = mutableSetOf<Long>()
    val functions = data.convertToFunctions()
    findMoreNumbers(0L, functions, foundNumbers)
    return foundNumbers.sum()
}

fun List<String>.convertToFunctions() = map{operations.firstNotNullOf { operation -> operation(it)}}

fun <T>permutations(variants:List<T>, size:Int) =
    (0..((variants.size + 1).toDouble().pow(size).toInt() - 1))
        .map{ it.toString(variants.size + 1).toList().map{it.toString().toInt()}}
        .map{ it.filter { it != 0}}.distinct()
        .map{ it.map{ndx -> variants[ndx - 1]} }

val append = {n:Long, p:Long -> minOf("${n.toString()}$p".toLong(),9999L) }
val multiply = {n:Long, p:Long -> minOf(n * p,9999L) }
val divide = {n:Long, p:Long -> n / p }
val replace = {n:Long, p:Long, q:Long -> n.toString().replace(p.toString(), q.toString()).toLong() }
val oct = {n:Long -> minOf(n.toString(8).toLong(), 9999L)}
val bksp = {n:Long -> if (n < 10) 0L else n.toString().dropLast(1).toLong()}

val isBksp = { s:String -> if (s.contains("bksp")) bksp else null}
val isOct = {s:String -> if (s.contains("oct")) oct else null}
val isMultiply =  {s:String -> if (s.contains("*")) {n:Long -> multiply(n, s.getMultiplier())  } else null }
val isDivide =  {s:String -> if (s.contains("/")) {n:Long -> divide(n, s.getDivisor())  } else null }
val isReplace = { s:String -> if (s.contains("->")) { n:Long -> replace(n, s.getPair().first, s.getPair().second) } else null}
val isAppend:(String) -> ((Long) -> Long)? = {s:String -> {n:Long -> append(n, s.getValue()) }}
val operations = listOf(isBksp, isOct, isMultiply, isDivide, isReplace, isAppend)

fun String.removeBraces() = drop(1).dropLast(1)
fun String.getDivisor() = removeBraces().split("/")[1].toLong()
fun String.getMultiplier() = removeBraces().split("*")[1].toLong()
fun String.getPair() = removeBraces().split("->").map(String::toLong).let{Pair(it.first(), it.last())}
fun String.getValue() = removeBraces().toLong()

fun findMoreNumbers(n:Long, functions:List<(Long) -> Long>, foundNumbers: MutableSet<Long> = mutableSetOf()) {
    foundNumbers.add(n)
    functions.map{f -> f(n)}.filter{it !in foundNumbers}.forEach { newNumber -> findMoreNumbers(newNumber, functions, foundNumbers) }
}
