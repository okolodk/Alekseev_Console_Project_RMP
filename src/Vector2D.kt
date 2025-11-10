import kotlin.math.sqrt

class Vector2D(
    val x: Double,
    val y: Double
) {
    fun add(other: Vector2D): Vector2D {
        return Vector2D(x + other.x, y + other.y)
    }

    fun subtract(other: Vector2D): Vector2D {
        return Vector2D(x - other.x, y - other.y)
    }

    fun dot(other: Vector2D): Double {
        return x * other.x + y * other.y
    }

    fun magnitude(): Double {
        return sqrt(x * x + y * y)
    }

    fun normalize(): Vector2D {
        val len = magnitude()
        if (len == 0.0) {
            println("Нельзя нормализовать нулевой вектор!")
            return this
        }
        return Vector2D(x / len, y / len)
    }

    fun cross(other: Vector2D): Double {
        return x * other.y - y * other.x
    }

    override fun toString(): String {
        return "[$x, $y]"
    }
}