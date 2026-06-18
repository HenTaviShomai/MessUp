//集合入门（List、Set、Map）

fun main() {
    // List（有序，可重复）

    // 创建不可变 List（默认）
    val fruits = listOf("苹果", "香蕉", "橘子", "苹果")  // 可以重复
    println(fruits[0])  // 输出：苹果（直接用下标）
    println(fruits.size)  // 输出：4

    // 创建可变 List（可以增删改）
    val mutableFruits = mutableListOf("苹果", "香蕉")
    mutableFruits.add("橘子")  // 添加，尾部添加
    mutableFruits.remove("香蕉")  // 删除
    mutableFruits[0] = "火龙果"  // 修改
    println(mutableFruits)  // 输出：[火龙果, 橘子]

    // 遍历 List
    for (fruit in fruits) {
        println(fruit)
    }


    //Set（无序，不可重复）i


    // 自动去重
    val numbers = setOf(1, 2, 3, 1, 2)  // 实际存储：1, 2, 3
    println(numbers)  // 输出：[1, 2, 3]

    // 检查是否包含
    println(3 in numbers)  // 输出：true
    println(5 in numbers)  // 输出：false
}