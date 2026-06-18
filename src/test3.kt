fun main() {
    val x = 3

    // 基础用法：像 switch
    val result = when (x) {
        1 -> "一"
        2 -> "二"
        3 -> "三"  // x=3，输出"三"
        else -> "其他"  // 必须要有 else（除非覆盖所有情况）
    }
    println(result)

    // 高级用法1：多个值匹配同一个结果
    val day = "周六"
    val type = when (day) {
        "周一", "周二", "周三", "周四", "周五" -> "工作日"
        "周六", "周日" -> "周末"
        else -> "无效"
    }
    println(type)  // 输出：周末

    // 高级用法2：匹配区间
    val score = 85
    val grade = when (score) {
        in 90..100 -> "优秀"   // 90-100
        in 60..89 -> "及格"    // 60-89
        else -> "不及格"
    }
    println(grade)  // 输出：及格

    // 高级用法3：匹配类型（比 Java 的 instanceof 好用）
    val obj: Any = "Hello"  // Any 类似 Java 的 Object
    val description = when (obj) {
        is String -> "这是一个字符串，长度是 ${obj.length}"
        is Int -> "这是一个整数，值是 $obj"
        is Boolean -> "这是一个布尔值"
        else -> "未知类型"
    }
    println(description)  // 输出：这是一个字符串，长度是 5

    // 高级用法4：不带参数的 when（最灵活）
    val age = 25
    val category = when {
        age < 18 -> "未成年人"
        age in 18..60 -> "成年人"
        age > 60 -> "老年人"
        else -> "未知"
    }
    println(category)  // 输出：成年人
}