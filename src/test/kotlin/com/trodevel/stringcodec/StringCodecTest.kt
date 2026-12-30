package com.trodevel.stringcodec

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class StringCodecTest {

    @Test
    fun testRequiredRoundTrips() {
        val testCases = listOf(
            "",
            " ",
            "  ",
            "     ",
            "+",
            "++",
            "+++",
            " + ",
            "+ ",
            "\\",
            "\\\\",
            "\\n",
            "\\+",
            "\\ +",
            "\n",
            "Hello World+\nSecond Line",
            "a\\+b\nc   d",
        )

        for (input in testCases) {
            val encoded = StringCodec.encode(input)
            val decoded = StringCodec.decode(encoded)
            assertEquals("Round-trip failed for input: \"$input\"", input, decoded)
        }
    }

    @Test
    fun testNonCollisionAssertions() {
        assertNotEquals(StringCodec.encode("  "), StringCodec.encode("+"))
        assertEquals("  ", StringCodec.decode(StringCodec.encode("  ")))
        assertEquals("+", StringCodec.decode(StringCodec.encode("+")))
    }

    @Test
    fun testExplicitEncodings() {
        assertEquals("++", StringCodec.encode("  "))
        assertEquals("\\+", StringCodec.encode("+"))
        assertEquals("\\\\", StringCodec.encode("\\"))
        assertEquals("\\n", StringCodec.encode("\n"))
        assertEquals("Hello+World\\+\\nSecond+Line", StringCodec.encode("Hello World+\nSecond Line"))
    }

    @Test
    fun testSinglePassDecodingEdgeCases() {
        assertEquals("+", StringCodec.decode("\\+"))
        assertEquals("\\ ", StringCodec.decode("\\\\+"))
        assertEquals("  ", StringCodec.decode("++"))
        assertEquals("\\", StringCodec.decode("\\"))
        assertEquals("\\x", StringCodec.decode("\\x"))
        assertEquals("\n", StringCodec.decode("\\n"))
        assertEquals("\\n", StringCodec.decode("\\\\n"))
    }
}
