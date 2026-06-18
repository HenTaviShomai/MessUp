data class Product(
    val name: String,
    val price: Double,
    val category: String,
    val inStock: Boolean
)

fun main() {
    val products = listOf(
        Product("iPhone", 5999.0, "电子", true),
        Product("牛奶", 15.0, "食品", true),
        Product("面包", 8.0, "食品", false),
        Product("MacBook", 9999.0, "电子", true),
        Product("耳机", 299.0, "电子", false)
    )

    // 练习 1：找出所有有货的商品名称（转大写）
    val availableNames = products
        .filter { it.inStock }
        .map { it.name.toUpperCase() }  // ✅ 改为 toUpperCase()
    println("有货商品：$availableNames")

    // 练习 2：计算电子类商品的平均价格
    val avgElectronicsPrice = products
        .filter { it.category == "电子" }
        .map { it.price }
        .average()
    println("电子类平均价格：${String.format("%.2f", avgElectronicsPrice)}")

    // 练习 3：按类别分组，统计每个类别的商品数量
    val categoryCount = products
        .groupBy { it.category }
        .mapValues { it.value.size }
    println("各类别商品数量：$categoryCount")

    // 练习 4：最贵的商品名称（1.3 兼容写法）
    val mostExpensive = products
        .maxBy { it.price }?.name  // ✅ 改为 maxBy（1.3 可用）
    println("最贵商品：$mostExpensive")
    // 注意：maxBy 在空列表会抛异常，所以确保列表不为空
}