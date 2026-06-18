fun main() {
    // 方式1：遍历区间
    for (i in 1..5) {  // 1 到 5（包含5）
        print("$i ")  // 输出：1 2 3 4 5
    }
    println()

    // 方式2：until（不包含最后一个）
    for (i in 1 until 5) {  // 1 到 4
        print("$i ")  // 输出：1 2 3 4
    }
    println()

    // 方式3：step（步长）
    for (i in 1..10 step 2) {  // 步长为 2
        print("$i ")  // 输出：1 3 5 7 9
    }
    println()

    // 方式4：downTo（倒序）
    for (i in 10 downTo 1 step 2) {
        print("$i ")  // 输出：10 8 6 4 2
    }
    println()

    // 方式5：遍历集合（马上会讲）
    val fruits = listOf("苹果", "香蕉", "橘子")
    for (fruit in fruits) {
        print("$fruit ")  // 输出：苹果 香蕉 橘子
    }
    println()

    // 方式6：带索引遍历
    for ((index, fruit) in fruits.withIndex()) {
        println("第${index+1}个水果是：$fruit")
    }




// while 循环和Java一摸一样
        var count = 0
        while (count < 5) {
            print("$count ")  // 输出：0 1 2 3 4
            count++
        }
        println()

        // do-while（至少执行一次）
        var num = 10
        do {
            println("执行了一次，num=$num")
            num++
        } while (num < 5)  // 条件不满足，但已经执行了一次
}

// 类似scala里的， "x to x" = "x .. x" , "x until x "