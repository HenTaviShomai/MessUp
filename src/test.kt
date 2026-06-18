data class user (val id : Int, val name: String)

fun main(){
    val u1 = user(10001,"Doom")
    val u2 = user(10009,"kerbear")
    System.out.println(u1.toString()+" and "+u2.toString())
    println(u1.id)

    val fruits = listOf("苹果", "香蕉", "橙子")

    // 方式一：for-in（最常用）
    for (fruit in fruits) {
        println(fruit)
    }

    // 方式二：forEach（Lambda 风格）
    fruits.forEach { fruit ->
        println(fruit)
    }

    // 方式三：带索引遍历
    for ((index, fruit) in fruits.withIndex()) {
        println("第${index + 1}个是$fruit")
    }

    // 方式四：forEachIndexed
    fruits.forEachIndexed { index, fruit ->
        println("${index+1} -> $fruit")
    }



    // List（列表，有序可重复）
    val numbers = listOf(1, 2, 3, 4, 5)           // 不可变 List
    val mutableNumbers = mutableListOf(1, 2, 3)   // 可变 List
    mutableNumbers.add(4)                          // ✅ 可以修改

    // Set（集合，无序不重复）
    val unique = setOf(1, 2, 2, 3, 3)             // 自动去重 -> [1, 2, 3]

    // Map（键值对）
    val scores = mapOf(
        "Alice" to 95,    // to 是中缀表达式，相当于 Pair
        "Bob" to 87,
        "Charlie" to 92
    )
    println(scores["Alice"])  // 输出 95

    // 空集合
    val emptyList = emptyList<String>()
}
// kotlin基本数据类型统一首字母大写，类型转换 ".to类型"
// 默认不可空，？空安全，才可空，"？. "、"？： '默认值'"
// if是表达式有返回值，Java中if是语句
// Java 必须用三元运算符（条件 ? 真 : 假）或完整的 if-else 语句
// Kotlin 优雅写法：直接把 if 的值赋给变量
// val grade2 = if (score >= 90) "优秀" else "良好"