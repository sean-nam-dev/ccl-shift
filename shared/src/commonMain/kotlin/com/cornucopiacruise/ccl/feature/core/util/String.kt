package com.cornucopiacruise.ccl.feature.core.util

fun String.hasSpecialChars(): Boolean {
    return this.any { !it.isLetterOrDigit() && !it.isWhitespace() }
}

fun String.hasDigits(): Boolean {
    return this.any { it.isDigit() }
}

fun String.hasLetters(): Boolean {
    return this.any { it.isLetter() }
}