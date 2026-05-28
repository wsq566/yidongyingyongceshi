package me.ash.reader

import org.junit.Assert.assertEquals
import org.junit.Test

class StringUtilsTest {

    @Test
    fun testEmptyStringTrim() {
        val input = ""
        val result = input.trim()
        assertEquals("", result)
    }

    @Test
    fun testStringSubstring() {
        val input = "ReadYou RSS Reader"
        val result = input.substring(0, 7)
        assertEquals("ReadYou", result)
    }

    @Test
    fun testStringReplace() {
        val input = "Hello World"
        val result = input.replace("World", "ReadYou")
        assertEquals("Hello ReadYou", result)
    }

    @Test
    fun testStringLength() {
        val input = "Android Development"
        val result = input.length
        assertEquals(19, result)
    }
}