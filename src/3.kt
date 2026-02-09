import kotlin.math.atan
import kotlin.math.exp
import kotlin.math.pow
import kotlin.math.sqrt

fun main()
{
    try
    {
        println("Введите x")
        val x = readLine()!!.toDouble()
        println("Введите y")
        val y = readLine()!!.toDouble()
        println("Введите z")
        val z = readLine()!!.toDouble()


        val cuby = y.pow(1/3)

        val chisa = sqrt(x-1)-cuby
        val znama = sqrt(1+x.pow(2)/2)

        val t1 = chisa/znama
        val  t2 = cuby/x
        val t3 = sqrt(z)/z
        val a = t1 + t2 + t3

        val tb1 = atan(z)
        val tb2 = exp(-atan(z/x))
        val b = x*(tb1+tb2)

        println("x=$x, y=$y, z=$z")
        println("a=$a, b=$b")

    }
    catch (e : Exception)
    {
        println("Ошибка")
    }
}