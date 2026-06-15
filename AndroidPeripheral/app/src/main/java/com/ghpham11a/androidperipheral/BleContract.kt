package com.ghpham11a.androidperipheral

import java.util.UUID

object BleContract {
    val SERVICE_UUID: UUID = UUID.fromString("12345678-1234-5678-1234-56789ABCDEF0")
    val CHARACTERISTIC_UUID: UUID = UUID.fromString("12345678-1234-5678-1234-56789ABCDEF1")
    const val MESSAGE: String = "Hello, World!"
}
