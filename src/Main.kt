/**
 * Función que calcula el precio total de una compra aplicando descuentos e impuestos
 */
fun calcularPrecioTotal(
    precioBase: Double,
    impuesto: Double = 21.0,
    descuento: Double = 0.0
): Double {
    // Aplicar descuento al precio base
    val precioConDescuento = precioBase - (precioBase * descuento / 100)

    // Aplicar impuesto al precio con descuento
    val precioTotal = precioConDescuento + (precioConDescuento * impuesto / 100)

    return precioTotal
}

fun main() {
    println("=== CALCULADORA DE PRECIO TOTAL ===")

    // Solicitar el precio base al usuario
    print("Ingresa el precio base en pesos colombianos: $")
    val precioBase = readLine()?.toDoubleOrNull() ?: 50000.0

    println("\n--- Ejemplos de cálculo ---")

    // 1. Solo precio base (valores por defecto)
    val precio1 = calcularPrecioTotal(precioBase)
    println("1. Solo precio base:")
    println("   Precio total: $${String.format("%.0f", precio1)} COP")
    println("   (Impuesto: 21%, Descuento: 0%)")

    // 2. Con descuento usando argumento nombrado
    val precio2 = calcularPrecioTotal(precioBase, descuento = 10.0)
    println("\n2. Con 10% de descuento:")
    println("   Precio total: $${String.format("%.0f", precio2)} COP")

    // 3. Con impuesto personalizado usando argumento nombrado
    val precio3 = calcularPrecioTotal(precioBase, impuesto = 19.0)
    println("\n3. Con IVA colombiano (19%):")
    println("   Precio total: $${String.format("%.0f", precio3)} COP")

    // 4. Todos los parámetros con orden cambiado
    val precio4 = calcularPrecioTotal(
        descuento = 15.0,
        impuesto = 19.0,
        precioBase = precioBase
    )
    println("\n4. Con 15% descuento + 19% IVA:")
    println("   Precio total: $${String.format("%.0f", precio4)} COP")
}