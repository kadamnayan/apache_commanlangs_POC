package sanity;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.Validate;

public class CommonsLangSanityTest {
    public static void main(String[] args) {
        // StringUtils sanity
        String input = "  commons-lang  ";
        String trimmed = StringUtils.trim(input);
        System.out.println("Trimmed: '" + trimmed + "'");
        System.out.println("Is blank: " + StringUtils.isBlank("   "));
        System.out.println("Reverse: " + StringUtils.reverse("abcde"));

        // NumberUtils sanity
        String numStr = "12345";
        boolean isDigits = NumberUtils.isDigits(numStr);
        int toInt = NumberUtils.toInt(numStr);
        System.out.println("Is digits: " + isDigits);
        System.out.println("To int: " + toInt);

        // Edge case
        System.out.println("Is blank (null): " + StringUtils.isBlank(null));
        System.out.println("To int (invalid): " + NumberUtils.toInt("notanumber", -1));

        // ArrayUtils sanity
        int[] arr = {1, 2, 3};
        int[] arrAdd = ArrayUtils.add(arr, 4);
        System.out.println("Array: " + ArrayUtils.toString(arr));
        System.out.println("Array after add: " + ArrayUtils.toString(arrAdd));
        System.out.println("Contains 2: " + ArrayUtils.contains(arr, 2));

        // ObjectUtils sanity
        String nullStr = null;
        String defaultStr = ObjectUtils.defaultIfNull(nullStr, "default");
        System.out.println("Default if null: " + defaultStr);
        System.out.println("Min of 3, 1, 2: " + ObjectUtils.min(3, 1, 2));

        // RandomStringUtils sanity
        String randomAlph = RandomStringUtils.randomAlphabetic(8);
        String randomNum = RandomStringUtils.randomNumeric(5);
        System.out.println("Random alphabetic: " + randomAlph);
        System.out.println("Random numeric: " + randomNum);

        // BooleanUtils sanity
        System.out.println("ToBoolean (yes): " + BooleanUtils.toBoolean("yes"));
        System.out.println("ToInteger (true): " + BooleanUtils.toInteger(true));

        // Validate sanity
        try {
            Validate.notBlank(" ", "Should not be blank");
        } catch (IllegalArgumentException e) {
            System.out.println("Validate notBlank exception: " + e.getMessage());
        }
        try {
            Validate.isTrue(1 > 2, "1 is not greater than 2");
        } catch (IllegalArgumentException e) {
            System.out.println("Validate isTrue exception: " + e.getMessage());
        }
    }
}
