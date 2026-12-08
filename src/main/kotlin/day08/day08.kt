package day08

fun partOne(data:String, start:Int, length:Int):String {
   val output =  data.keepExtending(1,start,length)
   return output.substring((start - 1)..(start + length -2))
}

fun String.extend(step:Int) = this + substring(step - 1, step + step - 1 ).reversed()

fun String.keepExtending(step:Int = 1, start:Int, length:Int):String {
    return if (this.length > start + length + 1) this
    else extend(step).keepExtending(step + 1, start, length)
}