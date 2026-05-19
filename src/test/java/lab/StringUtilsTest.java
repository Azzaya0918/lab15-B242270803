package lab;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("StringUtils тест")
class StringUtilsTest {

    private StringUtils utils;

    @BeforeEach
    void setUp() {
        utils = new StringUtils();
    }

    // ── reverse() тестүүд ──────────────────────────────────────────────────

    @Test
    @DisplayName("reverse: хоосон мөр → хоосон мөр")
    void reverseEmpty() {
        assertEquals("", utils.reverse(""));
    }

    @Test
    @DisplayName("reverse: нэг тэмдэгт")
    void reverseSingleChar() {
        assertEquals("A", utils.reverse("A"));
    }

    @Test
    @DisplayName("reverse: ASCII мөр")
    void reverseAscii() {
        assertEquals("olleh", utils.reverse("hello"));
    }

    @Test
    @DisplayName("reverse: юникод (Монгол үсэг)")
    void reverseUnicode() {
        assertEquals("рэгүд", utils.reverse("дүгэр"));
    }

    @Test
    @DisplayName("reverse: emoji (surrogate pair)")
    void reverseEmoji() {
        // 😀 нь U+1F600 — суррогат хосоор хадгалагддаг; зөв урвуулагдах ёстой
        String emoji = "😀🎉";
        assertEquals("🎉😀", utils.reverse(emoji));
    }

    @Test
    @DisplayName("reverse: null оролт → null буцаана")
    void reverseNull() {
        assertNull(utils.reverse(null));
    }

    @Test
    @DisplayName("reverse: palindrome өөрчлөгдөхгүй")
    void reversePalindrome() {
        assertEquals("madam", utils.reverse("madam"));
    }

    // ── isBlank() тестүүд ─────────────────────────────────────────────────

    @Test
    @DisplayName("isBlank: null → true")
    void isBlankNull() {
        assertTrue(utils.isBlank(null));
    }

    @Test
    @DisplayName("isBlank: хоосон мөр → true")
    void isBlankEmpty() {
        assertTrue(utils.isBlank(""));
    }

    @Test
    @DisplayName("isBlank: зөвхөн хоосон зай → true")
    void isBlankWhitespace() {
        assertTrue(utils.isBlank("   "));
    }

    @Test
    @DisplayName("isBlank: агуулгатай мөр → false")
    void isBlankNonEmpty() {
        assertFalse(utils.isBlank("hello"));
    }

    // ── capitalize() тестүүд ──────────────────────────────────────────────

    @Test
    @DisplayName("capitalize: жижиг үсгээр эхэлсэн мөр")
    void capitalizeWord() {
        assertEquals("Hello", utils.capitalize("hello"));
    }

    @Test
    @DisplayName("capitalize: null → null")
    void capitalizeNull() {
        assertNull(utils.capitalize(null));
    }

    @Test
    @DisplayName("capitalize: хоосон мөр → хоосон мөр")
    void capitalizeEmpty() {
        assertEquals("", utils.capitalize(""));
    }
}
