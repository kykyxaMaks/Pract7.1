////2

fun main()
{
    try
    {
        println("Введите М")
        val m = readLine()!!.toDouble()
        println("Введите N")
        val n = readLine()!!.toDouble()
        if (m>=n)
        {
            println("Ошибка, M должо быть меньше N")
            return
        }
        println("Введите aМ")
        val am = readLine()!!.toDouble()
        println("Введите aN")
        val an = readLine()!!.toDouble()
        val c = (n-m+1).toDouble()
        val s = (am+an)*c/2

        println("Сумма членов арифметической прогресии от $m до $n")
        println(s)
    }
    catch (e : Exception)
    {
        println("Ошибка")
    }
}