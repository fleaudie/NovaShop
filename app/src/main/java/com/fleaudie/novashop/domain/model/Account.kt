package com.fleaudie.novashop.domain.model

data class UserProfile(val first: String = "", val last: String = "", val email: String = "", val phone: String = "") {
    val name get() = "$first $last".trim()
    fun valid() = first.isNotBlank() && last.isNotBlank() && Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$").matches(email.trim()) && Regex("[+0-9 ()-]{7,25}").matches(phone.trim()) && phone.count { it.isDigit() } >= 7
}
data class SavedAddress(val id: Long = 0, val label: String = "", val address: DeliveryAddress = DeliveryAddress(), val primary: Boolean = false)
data class Account(val profile: UserProfile = UserProfile(), val addresses: List<SavedAddress> = emptyList())
