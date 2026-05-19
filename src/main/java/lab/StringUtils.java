package lab;

/**
 * Мөр боловсруулах туслах класс.
 */
public class StringUtils {

    /**
     * Мөрийг урвуулна.
     *
     * <p>Юникод код оноосон (code-point) дарааллыг хадгалж урвуулна,
     * тиймээс суррогат хос болон emoji зөв ажиллана.</p>
     *
     * @param s оролтын мөр
     * @return урвуу мөр; {@code null} оролтод {@code null} буцаана
     */
    public String reverse(String s) {
        if (s == null) {
            return null;
        }
        // Unicode code-point-aar urvaalna (surrogate pair-ийг хамгаална)
        int[] codePoints = s.codePoints().toArray();
        StringBuilder sb = new StringBuilder(codePoints.length);
        for (int i = codePoints.length - 1; i >= 0; i--) {
            sb.appendCodePoint(codePoints[i]);
        }
        return sb.toString();
    }

    /**
     * Мөр хоосон эсвэл null эсэхийг шалгана.
     */
    public boolean isBlank(String s) {
        return s == null || s.isBlank();
    }

    /**
     * Мөрийн эхний үсгийг том үсгээр бичнэ.
     */
    public String capitalize(String s) {
        if (s == null || s.isEmpty()) {
            return s;
        }
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }
}
