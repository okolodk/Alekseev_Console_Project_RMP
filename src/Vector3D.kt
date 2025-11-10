import kotlin.math.sqrt

class Vector3D(
    val x: Double,
    val y: Double,
    val z: Double
) {
    fun add(other: Vector3D): Vector3D {
        return Vector3D(x + other.x, y + other.y, z + other.z)
    }

    fun subtract(other: Vector3D): Vector3D {
        return Vector3D(x - other.x, y - other.y, z - other.z)
    }

    fun dot(other: Vector3D): Double {
        return x * other.x + y * other.y + z * other.z
    }

    fun magnitude(): Double {
        return sqrt(x * x + y * y + z * z)
    }

    fun normalize(): Vector3D {
        val len = magnitude()
        if (len == 0.0) {
            println("Нельзя нормализовать нулевой вектор!")
            return this
        }
        return Vector3D(x / len, y / len, z / len)
    }

    fun cross(other: Vector3D): Vector3D {
        val nx = y * other.z - z * other.y
        val ny = z * other.x - x * other.z
        val nz = x * other.y - y * other.x
        return Vector3D(nx, ny, nz)
    }

    override fun toString(): String {
        return "[$x, $y, $z]"
    }
}