import kotlin.math.pow
import kotlin.math.sqrt

///9

fun main()
{
    try
    {
        println("Введите 3 числа для вычисления среднего арифметическое и среднее геометрическое");
        val a = readLine()!!.toDouble();
        val b = readLine()!!.toDouble();
        val c = readLine()!!.toDouble();


        val ar = (a+b+c)/3;
        println("Арифметическое среднее число");
        println(ar)

        val ge = sqrt(a*b*c).pow(1.0/3.0)
        println("Геометрическое среднее число");
        println(ge)
    }
    catch (e : Exception)
    {
        println("Ошибка")
    }

}