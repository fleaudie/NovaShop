package com.fleaudie.novashop.domain.model

enum class Appearance(val label: String) {
    SYSTEM("System"), LIGHT("Light"), DARK("Dark");
    companion object {
        fun fromStored(value: String?) = entries.firstOrNull { it.name == value } ?: SYSTEM
    }
}
