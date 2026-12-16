package dev.study.androidtravel.domain

data class Trip(val distanceKm: Double, val efficiency: Double, val unitPrice: Double) {
    init {
        require(listOf(distanceKm, efficiency, unitPrice).all { it.isFinite() && it > 0 })
    }
    val liters: Double get() = distanceKm / efficiency
    val cost: Double get() = liters * unitPrice
}
