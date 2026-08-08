package javaautomation_01_corejava;

import java.util.Arrays;

package javaautomation_01_corejava;

/*
 * ============================================================
 * JAVA STRING PROGRAMS – COMPLETE TEACHING FILE
 * ============================================================
 *
 * HOW TO USE THIS FILE:
 *
 * 1. This file contains multiple independent Java programs.
 *
 * 2. Every program uses the same class name:
 *
 *      Java_05_Strings
 *
 * 3. Keep only one program uncommented at a time.
 *
 * 4. Before moving to the next topic:
 *      - Comment the current program.
 *      - Uncomment the next program.
 *
 * 5. Save the file using the following name:
 *
 *      Java_05_Strings.java
 *
 * 6. Java allows only one public class with the same name
 *    as the file. Therefore, only one public class should
 *    remain active at a time.
 *
 * ============================================================
 */

// ============================================================
// PROGRAM 1: INTRODUCTION TO STRING
// ============================================================
/*
 * DEFINITION:
 *
 * A String is a sequence of characters used to store text.
 *
 * Examples:
 *
 *      "Java"
 *      "Selenium"
 *      "Hello World"
 *      "123"
 *      "Java123"
 *
 * A String value must be written inside double quotation marks.
 *
 * A single character is written inside single quotation marks.
 *
 * Example:
 *
 *      String name = "Java";
 *      char letter = 'J';
 *
 *
 * TWO COMMON WAYS TO CREATE A STRING:
 *
 * 1. Using a String literal:
 *
 *      String tool = "Selenium";
 *
 * 2. Using the new keyword:
 *
 *      String tool = new String("Selenium");
 *
 *
 * IMPORTANT:
 *
 * String literals are generally stored in the String Pool.
 *
 * new String() explicitly creates a separate String object
 * in heap memory.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String automationTool = "Selenium";
//
//         String courseName =
//                 new String("Java Selenium");
//
//         System.out.println(
//                 "String literal value : "
//                         + automationTool);
//
//         System.out.println(
//                 "String object value  : "
//                         + courseName);
//
//         System.out.println(
//                 "Text value           : Hello Selenium");
//
//         System.out.println(
//                 "Character value      : " + 'H');
//
//         System.out.println(
//                 "Numeric String       : " + "123");
//
//         System.out.println(
//                 "Mixed String         : "
//                         + "123 Java Selenium $$$");
//     }
// }

// ============================================================
// PROGRAM 2: STRING LITERAL AND STRING POOL
// ============================================================
/*
 * DEFINITION:
 *
 * The String Pool is a special memory area where Java stores
 * String literals.
 *
 * When the same String literal is created multiple times,
 * Java normally reuses the existing object instead of creating
 * another object.
 *
 * Example:
 *
 *      String first = "java";
 *      String second = "java";
 *
 * Both variables normally refer to the same object available
 * in the String Pool.
 *
 *
 * IMPORTANT:
 *
 * The == operator compares references or memory locations.
 *
 * Since both variables point to the same pooled object,
 * the result of first == second is true.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String first = "java";
//         String second = "java";
//         String third = "python";
//
//         System.out.println(
//                 "First String  : " + first);
//
//         System.out.println(
//                 "Second String : " + second);
//
//         System.out.println(
//                 "Third String  : " + third);
//
//         System.out.println(
//                 "first == second : "
//                         + (first == second));
//
//         System.out.println(
//                 "first == third  : "
//                         + (first == third));
//     }
// }

// ============================================================
// PROGRAM 3: STRING OBJECT CREATED USING new KEYWORD
// ============================================================
/*
 * DEFINITION:
 *
 * A String object can be explicitly created using the
 * new keyword.
 *
 * Syntax:
 *
 *      String variable =
 *              new String("value");
 *
 * Example:
 *
 *      String first = new String("java");
 *      String second = new String("java");
 *
 * Although both objects contain the same text, they are
 * separate objects in memory.
 *
 *
 * IMPORTANT:
 *
 * The == operator compares references.
 *
 * It does not compare the actual characters stored inside
 * the objects.
 *
 * Therefore:
 *
 *      first == second
 *
 * returns false.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String first =
//                 new String("java");
//
//         String second =
//                 new String("java");
//
//         System.out.println(
//                 "First String  : " + first);
//
//         System.out.println(
//                 "Second String : " + second);
//
//         System.out.println(
//                 "Comparison using == : "
//                         + (first == second));
//     }
// }

// ============================================================
// PROGRAM 4: DIFFERENCE BETWEEN == AND equals()
// ============================================================
/*
 * DEFINITION:
 *
 * Java provides two common ways to compare Strings:
 *
 * 1. == operator
 * 2. equals() method
 *
 *
 * == OPERATOR:
 *
 * The == operator compares object references.
 *
 * It checks whether both variables point to the same object.
 *
 *
 * equals() METHOD:
 *
 * The equals() method compares the actual content stored
 * inside the String objects.
 *
 *
 * EXAMPLE:
 *
 *      String first = new String("java");
 *      String second = new String("java");
 *
 *      first == second
 *
 * Result: false
 *
 * Reason:
 * Both variables point to separate objects.
 *
 *
 *      first.equals(second)
 *
 * Result: true
 *
 * Reason:
 * Both objects contain the same text.
 *
 *
 * RECOMMENDATION:
 *
 * Use equals() when comparing String values.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String first =
//                 new String("java");
//
//         String second =
//                 new String("java");
//
//         System.out.println(
//                 "First String  : " + first);
//
//         System.out.println(
//                 "Second String : " + second);
//
//         System.out.println(
//                 "Using ==       : "
//                         + (first == second));
//
//         System.out.println(
//                 "Using equals() : "
//                         + first.equals(second));
//     }
// }

// ============================================================
// PROGRAM 5: equalsIgnoreCase() METHOD
// ============================================================
/*
 * DEFINITION:
 *
 * The equalsIgnoreCase() method compares two Strings without
 * considering uppercase and lowercase differences.
 *
 *
 * Syntax:
 *
 *      string1.equalsIgnoreCase(string2);
 *
 *
 * EXAMPLE:
 *
 *      "java".equalsIgnoreCase("JAVA")
 *
 * Result:
 *
 *      true
 *
 *
 * DIFFERENCE:
 *
 * equals() is case-sensitive.
 *
 * equalsIgnoreCase() is not case-sensitive.
 *
 * Example:
 *
 *      "java".equals("JAVA")
 *
 * Result:
 *
 *      false
 *
 *
 *      "java".equalsIgnoreCase("JAVA")
 *
 * Result:
 *
 *      true
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String first = "java";
//         String second = "JAVA";
//
//         System.out.println(
//                 "First String  : " + first);
//
//         System.out.println(
//                 "Second String : " + second);
//
//         System.out.println(
//                 "Using equals()           : "
//                         + first.equals(second));
//
//         System.out.println(
//                 "Using equalsIgnoreCase() : "
//                         + first.equalsIgnoreCase(second));
//     }
// }

// ============================================================
// PROGRAM 6: STRING CONCATENATION USING + OPERATOR
// ============================================================
/*
 * DEFINITION:
 *
 * String concatenation means joining two or more values
 * together.
 *
 * The + operator can be used to join Strings.
 *
 *
 * EXAMPLE:
 *
 *      "Java" + "Selenium"
 *
 * Result:
 *
 *      JavaSelenium
 *
 *
 * IMPORTANT EVALUATION RULE:
 *
 * Java evaluates the + operator from left to right.
 *
 * If both values are numbers, Java performs addition.
 *
 * Once Java encounters a String, the remaining values are
 * joined as text.
 *
 *
 * EXAMPLE 1:
 *
 *      "Selenium" + 1 + 1
 *
 * Evaluation:
 *
 *      "Selenium1" + 1
 *      "Selenium11"
 *
 *
 * EXAMPLE 2:
 *
 *      1 + 1 + "Selenium"
 *
 * Evaluation:
 *
 *      2 + "Selenium"
 *      "2Selenium"
 *
 *
 * EXAMPLE 3:
 *
 *      "Selenium" + (1 + 1)
 *
 * Parentheses are evaluated first.
 *
 * Result:
 *
 *      Selenium2
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         System.out.println(
//                 "\"Selenium\" + \"1\" = "
//                         + ("Selenium" + "1"));
//
//         System.out.println(
//                 "\"Selenium\" + 1 + 1 = "
//                         + ("Selenium" + 1 + 1));
//
//         System.out.println(
//                 "1 + 1 + \"Selenium\" = "
//                         + (1 + 1 + "Selenium"));
//
//         System.out.println(
//                 "\"1\" + 1 + \"Selenium\" = "
//                         + ("1" + 1 + "Selenium"));
//
//         System.out.println(
//                 "1 + 1 + \"Selenium\" + 1 + 1 = "
//                         + (1 + 1
//                         + "Selenium" + 1 + 1));
//
//         System.out.println(
//                 "\"Selenium\" + (1 + 1) = "
//                         + ("Selenium" + (1 + 1)));
//     }
// }

// ============================================================
// PROGRAM 7: CHARACTER AND NUMBER CALCULATION
// ============================================================
/*
 * DEFINITION:
 *
 * A char stores a single character.
 *
 * A char value is written inside single quotation marks.
 *
 * Example:
 *
 *      char letter = 'A';
 *
 *
 * INTERNAL NUMERIC VALUE:
 *
 * Every character has a corresponding Unicode numeric value.
 *
 * For example:
 *
 *      'A' = 65
 *
 *
 * Therefore:
 *
 *      'A' + 1 + 1
 *
 * becomes:
 *
 *      65 + 1 + 1
 *
 * Result:
 *
 *      67
 *
 *
 * IMPORTANT:
 *
 * When a char is added to numbers, Java may use its numeric
 * Unicode value.
 *
 * When a char is joined with a String, it is treated as text.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         System.out.println(
//                 "'A' + 1 + 1 = "
//                         + ('A' + 1 + 1));
//
//         System.out.println(
//                 "1 + 1 + 'A' = "
//                         + (1 + 1 + 'A'));
//
//         System.out.println(
//                 "\"Java\" + 'A' = "
//                         + ("Java" + 'A'));
//     }
// }

// ============================================================
// PROGRAM 8: length() METHOD
// ============================================================
/*
 * DEFINITION:
 *
 * The length() method returns the total number of characters
 * available inside a String.
 *
 *
 * Syntax:
 *
 *      stringVariable.length();
 *
 *
 * EXAMPLE:
 *
 *      String name = "Java";
 *
 *      name.length();
 *
 * Result:
 *
 *      4
 *
 *
 * IMPORTANT:
 *
 * Spaces and special characters are also counted.
 *
 * Example:
 *
 *      "Java Selenium"
 *
 * The space between Java and Selenium is also counted.
 *
 *
 * RETURN TYPE:
 *
 * length() returns an integer value.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String email =
//                 "abcdfg@gmail.com";
//
//         int length = email.length();
//
//         System.out.println(
//                 "Input String     : " + email);
//
//         System.out.println(
//                 "Length of String : " + length);
//     }
// }

// ============================================================
// PROGRAM 9: contains() METHOD
// ============================================================
/*
 * DEFINITION:
 *
 * The contains() method checks whether a String contains
 * a specific sequence of characters.
 *
 *
 * Syntax:
 *
 *      mainString.contains(searchValue);
 *
 *
 * RETURN TYPE:
 *
 * contains() returns a boolean value.
 *
 * It returns:
 *
 *      true  – when the sequence is present
 *      false – when the sequence is not present
 *
 *
 * IMPORTANT:
 *
 * contains() is case-sensitive.
 *
 * Example:
 *
 *      "Selenium".contains("selenium")
 *
 * Result:
 *
 *      false
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String email =
//                 "abcdfg@gmail.com";
//
//         System.out.println(
//                 "Input String   : " + email);
//
//         System.out.println(
//                 "Contains yahoo : "
//                         + email.contains("yahoo"));
//
//         System.out.println(
//                 "Contains gmail : "
//                         + email.contains("gmail"));
//
//         System.out.println(
//                 "Contains Gmail : "
//                         + email.contains("Gmail"));
//     }
// }

// ============================================================
// PROGRAM 10: charAt() METHOD
// ============================================================
/*
 * DEFINITION:
 *
 * The charAt() method returns the character available at a
 * specified index position.
 *
 *
 * Syntax:
 *
 *      stringVariable.charAt(index);
 *
 *
 * STRING INDEX:
 *
 * String indexing starts from zero.
 *
 * Example:
 *
 *      String value = "Java";
 *
 * Character positions:
 *
 *      J  a  v  a
 *      0  1  2  3
 *
 *
 * Therefore:
 *
 *      value.charAt(0)
 *
 * Result:
 *
 *      J
 *
 *
 *      value.charAt(2)
 *
 * Result:
 *
 *      v
 *
 *
 * RETURN TYPE:
 *
 * charAt() returns a char value.
 *
 *
 * EXCEPTION:
 *
 * If the index is negative or greater than the last valid
 * index, Java throws StringIndexOutOfBoundsException.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String email =
//                 "abcdfg@gmail.com";
//
//         int index = 4;
//
//         char result =
//                 email.charAt(index);
//
//         System.out.println(
//                 "Input String       : " + email);
//
//         System.out.println(
//                 "Requested index    : " + index);
//
//         System.out.println(
//                 "Character at index : " + result);
//     }
// }

// ============================================================
// PROGRAM 11: concat() METHOD
// ============================================================
/*
 * DEFINITION:
 *
 * The concat() method joins one String to the end of another
 * String.
 *
 *
 * Syntax:
 *
 *      firstString.concat(secondString);
 *
 *
 * EXAMPLE:
 *
 *      String first = "Java";
 *      String second = " Selenium";
 *
 *      first.concat(second);
 *
 * Result:
 *
 *      Java Selenium
 *
 *
 * IMPORTANT:
 *
 * String is immutable.
 *
 * Therefore, concat() does not modify the original String.
 * It returns a new String.
 *
 *
 * Example:
 *
 *      first.concat(second);
 *
 * If the returned value is not stored or printed, the original
 * variable remains unchanged.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String first = "Java";
//
//         String second = " Selenium";
//
//         String result =
//                 first.concat(second);
//
//         System.out.println(
//                 "First String       : " + first);
//
//         System.out.println(
//                 "Second String      : " + second);
//
//         System.out.println(
//                 "Concatenated value : " + result);
//     }
// }

// ============================================================
// PROGRAM 12: substring() METHOD
// ============================================================
/*
 * DEFINITION:
 *
 * The substring() method extracts a portion of an existing
 * String and returns it as a new String.
 *
 * A substring is a smaller part of a complete String.
 *
 *
 * TWO FORMS OF substring():
 *
 * 1. substring(startIndex)
 *
 *    Extracts characters from the given start index until
 *    the end of the String.
 *
 *    Syntax:
 *
 *        stringVariable.substring(startIndex);
 *
 *
 * 2. substring(startIndex, endIndex)
 *
 *    Extracts characters from startIndex to endIndex - 1.
 *
 *    Syntax:
 *
 *        stringVariable.substring(startIndex, endIndex);
 *
 *
 * IMPORTANT RULE:
 *
 * startIndex is included.
 *
 * endIndex is excluded.
 *
 *
 * EXAMPLE:
 *
 *      String value = "Selenium";
 *
 * Index positions:
 *
 *      S  e  l  e  n  i  u  m
 *      0  1  2  3  4  5  6  7
 *
 *
 *      value.substring(0, 4)
 *
 * It includes indexes:
 *
 *      0, 1, 2 and 3
 *
 * Result:
 *
 *      Sele
 *
 *
 *      value.substring(4)
 *
 * It starts from index 4 and continues to the end.
 *
 * Result:
 *
 *      nium
 *
 *
 * RETURN TYPE:
 *
 * substring() returns a new String.
 *
 *
 * IMPORTANT:
 *
 * Since String is immutable, substring() does not change
 * the original String.
 *
 *
 * EXCEPTION:
 *
 * StringIndexOutOfBoundsException may occur when:
 *
 * 1. startIndex is negative.
 * 2. endIndex is greater than the String length.
 * 3. startIndex is greater than endIndex.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String email =
//                 "abcdfg@gmail.com";
//
//         System.out.println(
//                 "Original String : " + email);
//
//         System.out.println(
//                 "String length   : "
//                         + email.length());
//
//         System.out.println(
//                 "substring(0, 4) : "
//                         + email.substring(0, 4));
//
//         System.out.println(
//                 "substring(0, 8) : "
//                         + email.substring(0, 8));
//
//         System.out.println(
//                 "substring(1, 3) : "
//                         + email.substring(1, 3));
//
//         System.out.println(
//                 "substring(9)    : "
//                         + email.substring(9));
//
//         System.out.println(
//                 "substring(0)    : "
//                         + email.substring(0));
//     }
// }

// ============================================================
// PROGRAM 13: StringIndexOutOfBoundsException WITH substring()
// ============================================================
/*
 * DEFINITION:
 *
 * StringIndexOutOfBoundsException is a runtime exception.
 *
 * It occurs when a program tries to access a String position
 * outside the valid index range.
 *
 *
 * VALID INDEX RANGE:
 *
 * For a String of length 16:
 *
 *      Valid character indexes are 0 to 15.
 *
 * For substring(), the end index can be equal to the length.
 *
 *
 * INVALID EXAMPLE:
 *
 *      string.substring(0, 24);
 *
 * If the String length is only 16, index 24 is outside the
 * valid range.
 *
 *
 * IMPORTANT:
 *
 * The code compiles successfully.
 *
 * The error occurs while the program is running.
 *
 * Therefore, it is a runtime exception.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String email =
//                 "abcdfg@gmail.com";
//
//         System.out.println(
//                 "Input String  : " + email);
//
//         System.out.println(
//                 "String length : "
//                         + email.length());
//
//         System.out.println(
//                 "Attempting substring(0, 24)");
//
//         System.out.println(
//                 email.substring(0, 24));
//     }
// }

// ============================================================
// PROGRAM 14: STRING COMPARISON IN if USING ==
// ============================================================
/*
 * DEFINITION:
 *
 * The == operator compares object references.
 *
 * It checks whether two variables point to the same object
 * in memory.
 *
 *
 * EXAMPLE:
 *
 *      String value =
 *              new String("selenium");
 *
 *      value == "selenium"
 *
 * The object created using new String() and the String literal
 * normally have different references.
 *
 * Therefore, the condition returns false.
 *
 *
 * IMPORTANT:
 *
 * Do not normally use == to compare String content.
 *
 * Use equals() instead.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value =
//                 new String("selenium");
//
//         if (value == "selenium") {
//
//             System.out.println(
//                     "Result: Selenium was found.");
//
//         } else {
//
//             System.out.println(
//                     "Result: Selenium was not found.");
//
//             System.out.println(
//                     "Reason: == compares references, "
//                             + "not content.");
//         }
//     }
// }

// ============================================================
// PROGRAM 15: STRING COMPARISON IN if USING equals()
// ============================================================
/*
 * DEFINITION:
 *
 * The equals() method compares the actual content of two
 * Strings.
 *
 *
 * Syntax:
 *
 *      firstString.equals(secondString);
 *
 *
 * RETURN TYPE:
 *
 * equals() returns a boolean value.
 *
 *
 * RESULT:
 *
 * true:
 * Both Strings contain exactly the same characters.
 *
 * false:
 * The String contents are different.
 *
 *
 * IMPORTANT:
 *
 * equals() is case-sensitive.
 *
 * Example:
 *
 *      "java".equals("JAVA")
 *
 * Result:
 *
 *      false
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value =
//                 new String("selenium");
//
//         if (value.equals("selenium")) {
//
//             System.out.println(
//                     "Result: Selenium was found.");
//
//             System.out.println(
//                     "Reason: equals() compares content.");
//
//         } else {
//
//             System.out.println(
//                     "Result: Selenium was not found.");
//         }
//     }
// }

// ============================================================
// PROGRAM 16: toUpperCase() AND toLowerCase()
// ============================================================
/*
 * toUpperCase() DEFINITION:
 *
 * The toUpperCase() method converts all alphabetic characters
 * in a String to uppercase.
 *
 * Syntax:
 *
 *      stringVariable.toUpperCase();
 *
 *
 * toLowerCase() DEFINITION:
 *
 * The toLowerCase() method converts all alphabetic characters
 * in a String to lowercase.
 *
 * Syntax:
 *
 *      stringVariable.toLowerCase();
 *
 *
 * IMPORTANT:
 *
 * These methods return new Strings.
 *
 * They do not modify the original String because String is
 * immutable.
 *
 *
 * EXAMPLE:
 *
 *      "SeLeNiUm".toUpperCase()
 *
 * Result:
 *
 *      SELENIUM
 *
 *
 *      "SeLeNiUm".toLowerCase()
 *
 * Result:
 *
 *      selenium
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value = "SeLeNiUm";
//
//         String uppercaseValue =
//                 value.toUpperCase();
//
//         String lowercaseValue =
//                 value.toLowerCase();
//
//         System.out.println(
//                 "Original value  : " + value);
//
//         System.out.println(
//                 "Uppercase value : "
//                         + uppercaseValue);
//
//         System.out.println(
//                 "Lowercase value : "
//                         + lowercaseValue);
//     }
// }

// ============================================================
// PROGRAM 17: trim() METHOD
// ============================================================
/*
 * DEFINITION:
 *
 * The trim() method removes leading and trailing spaces from
 * a String.
 *
 *
 * LEADING SPACES:
 *
 * Spaces available before the first character.
 *
 *
 * TRAILING SPACES:
 *
 * Spaces available after the last character.
 *
 *
 * Syntax:
 *
 *      stringVariable.trim();
 *
 *
 * IMPORTANT:
 *
 * trim() does not remove spaces between words.
 *
 *
 * EXAMPLE:
 *
 *      " Java Selenium "
 *
 * After trim():
 *
 *      "Java Selenium"
 *
 * The space between Java and Selenium remains.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value =
//                 " Selenium Java ";
//
//         String trimmedValue =
//                 value.trim();
//
//         System.out.println(
//                 "Before trim : [" + value + "]");
//
//         System.out.println(
//                 "After trim  : ["
//                         + trimmedValue + "]");
//     }
// }

// ============================================================
// PROGRAM 18: startsWith() AND endsWith()
// ============================================================
/*
 * startsWith() DEFINITION:
 *
 * The startsWith() method checks whether a String begins with
 * a specified prefix.
 *
 * Syntax:
 *
 *      stringVariable.startsWith(prefix);
 *
 *
 * endsWith() DEFINITION:
 *
 * The endsWith() method checks whether a String ends with a
 * specified suffix.
 *
 * Syntax:
 *
 *      stringVariable.endsWith(suffix);
 *
 *
 * RETURN TYPE:
 *
 * Both methods return boolean values.
 *
 *
 * IMPORTANT:
 *
 * Both methods are case-sensitive.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value =
//                 "Selenium Testing";
//
//         System.out.println(
//                 "Input String : " + value);
//
//         System.out.println(
//                 "Starts with Selenium : "
//                         + value.startsWith(
//                         "Selenium"));
//
//         System.out.println(
//                 "Starts with selenium : "
//                         + value.startsWith(
//                         "selenium"));
//
//         System.out.println(
//                 "Ends with Testing    : "
//                         + value.endsWith(
//                         "Testing"));
//
//         System.out.println(
//                 "Ends with ing        : "
//                         + value.endsWith("ing"));
//
//         System.out.println(
//                 "Ends with Selenium   : "
//                         + value.endsWith(
//                         "Selenium"));
//     }
// }

// ============================================================
// PROGRAM 19: STRING IMMUTABILITY
// ============================================================
/*
 * DEFINITION:
 *
 * String is immutable.
 *
 * Immutable means the content of a String object cannot be
 * changed after the object is created.
 *
 *
 * EXAMPLE:
 *
 *      String value = "selenium";
 *
 *      value = "Python";
 *
 * The original "selenium" object is not modified.
 *
 * The variable value is reassigned to another String.
 *
 *
 * IMPORTANT:
 *
 * Methods such as concat(), replace(), substring(),
 * toUpperCase() and toLowerCase() return new String objects.
 *
 * They do not change the original String.
 *
 *
 * INVALID OPERATION:
 *
 *      value.charAt(0) = 'J';
 *
 * Individual characters of a String cannot be changed
 * directly.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value = "selenium";
//
//         System.out.println(
//                 "Initial value           : "
//                         + value);
//
//         value = "jelenium";
//
//         System.out.println(
//                 "After first assignment  : "
//                         + value);
//
//         value = "Python";
//
//         System.out.println(
//                 "After second assignment : "
//                         + value);
//
//         // Invalid:
//         // value.charAt(0) = 'J';
//     }
// }

// ============================================================
// PROGRAM 20: StringBuilder CLASS AND append() METHOD
// ============================================================
/*
 * DEFINITION:
 *
 * StringBuilder is a mutable sequence of characters.
 *
 * Mutable means its content can be modified after the object
 * is created.
 *
 *
 * WHY STRINGBUILDER IS USED:
 *
 * When a program performs many String changes, using String
 * repeatedly may create many temporary objects.
 *
 * StringBuilder modifies the same object and is generally
 * more efficient for repeated changes.
 *
 *
 * Syntax:
 *
 *      StringBuilder builder =
 *              new StringBuilder("value");
 *
 *
 * append() METHOD:
 *
 * append() adds a value at the end of the StringBuilder.
 *
 * Syntax:
 *
 *      builder.append("new value");
 *
 *
 * IMPORTANT:
 *
 * StringBuilder is not synchronized.
 *
 * It is generally suitable for single-threaded operations.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         StringBuilder value =
//                 new StringBuilder("Python");
//
//         System.out.println(
//                 "Before append : " + value);
//
//         value.append(" Selenium");
//
//         System.out.println(
//                 "After append  : " + value);
//     }
// }

// ============================================================
// PROGRAM 21: StringBuilder MUTABILITY
// ============================================================
/*
 * DEFINITION:
 *
 * StringBuilder is mutable.
 *
 * This means methods such as append(), insert(), replace()
 * and reverse() modify the same StringBuilder object.
 *
 *
 * identityHashCode():
 *
 * System.identityHashCode() can be used for demonstration
 * to display an identity-based hash value of an object.
 *
 * When the StringBuilder is modified, its identity hash code
 * normally remains the same because the same object is being
 * changed.
 *
 *
 * IMPORTANT:
 *
 * Do not use normal String hashCode() to explain object
 * identity because String hashCode() is based on content.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         StringBuilder value =
//                 new StringBuilder("Python");
//
//         System.out.println(
//                 "Initial value : " + value);
//
//         System.out.println(
//                 "Initial identity hash code : "
//                         + System.identityHashCode(
//                         value));
//
//         value.append(" Selenium");
//
//         System.out.println(
//                 "Updated value : " + value);
//
//         System.out.println(
//                 "Updated identity hash code : "
//                         + System.identityHashCode(
//                         value));
//     }
// }

// ============================================================
// PROGRAM 22: StringBuilder reverse() METHOD
// ============================================================
/*
 * DEFINITION:
 *
 * The reverse() method reverses the order of all characters
 * inside a StringBuilder.
 *
 *
 * Syntax:
 *
 *      builder.reverse();
 *
 *
 * EXAMPLE:
 *
 *      Java
 *
 * After reverse():
 *
 *      avaJ
 *
 *
 * IMPORTANT:
 *
 * reverse() modifies the same StringBuilder object.
 *
 * It does not create a normal immutable String unless
 * toString() is called.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         StringBuilder value =
//                 new StringBuilder(
//                         "Java Selenium Classes");
//
//         System.out.println(
//                 "Original value : " + value);
//
//         value.reverse();
//
//         System.out.println(
//                 "Reversed value : " + value);
//     }
// }

// ============================================================
// PROGRAM 23: StringBuilder insert() METHOD
// ============================================================
/*
 * DEFINITION:
 *
 * The insert() method adds a value at a specified index
 * without removing the existing content.
 *
 *
 * Syntax:
 *
 *      builder.insert(index, value);
 *
 *
 * EXAMPLE:
 *
 *      StringBuilder builder =
//              new StringBuilder("Java Selenium");
 *
 *      builder.insert(5, "Automation ");
 *
 * Result:
 *
 *      Java Automation Selenium
 *
 *
 * IMPORTANT:
 *
 * Existing characters are shifted to the right.
 *
 * The length of the StringBuilder increases.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         StringBuilder value =
//                 new StringBuilder(
//                         "Java Selenium is awesome");
//
//         System.out.println(
//                 "Before insert : " + value);
//
//         value.insert(
//                 5,
//                 "Automation ");
//
//         System.out.println(
//                 "After insert  : " + value);
//     }
// }

// ============================================================
// PROGRAM 24: StringBuilder replace() METHOD
// ============================================================
/*
 * DEFINITION:
 *
 * The replace() method replaces characters between two index
 * positions with another value.
 *
 *
 * Syntax:
 *
 *      builder.replace(
//              startIndex,
//              endIndex,
//              replacement);
 *
 *
 * IMPORTANT:
 *
 * startIndex is included.
 *
 * endIndex is excluded.
 *
 *
 * EXAMPLE:
 *
 *      StringBuilder value =
//              new StringBuilder("0123456789");
 *
 *      value.replace(0, 4, "AAAA");
 *
 * Characters at indexes 0, 1, 2 and 3 are replaced.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         StringBuilder value =
//                 new StringBuilder(
//                         "0123456789");
//
//         System.out.println(
//                 "Original value : " + value);
//
//         value.replace(
//                 0,
//                 4,
//                 "AAAA");
//
//         System.out.println(
//                 "After replace  : " + value);
//     }
// }

// ============================================================
// PROGRAM 25: DIFFERENCE BETWEEN STRINGBUILDER AND STRINGBUFFER
// ============================================================
/*
 * STRINGBUILDER:
 *
 * 1. Mutable.
 * 2. Not synchronized.
 * 3. Usually faster.
 * 4. Suitable for single-threaded use.
 *
 *
 * STRINGBUFFER:
 *
 * 1. Mutable.
 * 2. Synchronized.
 * 3. Thread-safe.
 * 4. Usually slower than StringBuilder.
 * 5. Suitable when multiple threads may modify the same text.
 *
 *
 * append() METHOD:
 *
 * append() adds text to the end of the existing object.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         StringBuilder builder =
//                 new StringBuilder("Java");
//
//         StringBuffer buffer =
//                 new StringBuffer("Java");
//
//         builder.append(" Selenium");
//
//         buffer.append(" Selenium");
//
//         System.out.println(
//                 "StringBuilder value : "
//                         + builder);
//
//         System.out.println(
//                 "StringBuffer value  : "
//                         + buffer);
//     }
// }

// ============================================================
// PROGRAM 26: COUNT OCCURRENCE OF A CHARACTER
// ============================================================
/*
 * PROBLEM:
 *
 * Count how many times a specified character occurs inside
 * a String.
 *
 *
 * APPROACH:
 *
 * 1. Create a count variable and initialize it to zero.
 *
 * 2. Use a for loop to visit every character.
 *
 * 3. Use charAt(index) to read each character.
 *
 * 4. Compare the current character with the required
 *    character.
 *
 * 5. Increase count whenever a match is found.
 *
 *
 * TIME COMPLEXITY:
 *
 * O(n), where n is the length of the String.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value =
//                 "java selenium is awesome";
//
//         char searchCharacter = 'a';
//
//         int count = 0;
//
//         for (int index = 0;
//              index < value.length();
//              index++) {
//
//             if (value.charAt(index)
//                     == searchCharacter) {
//
//                 count++;
//             }
//         }
//
//         System.out.println(
//                 "Input String          : "
//                         + value);
//
//         System.out.println(
//                 "Character searched    : "
//                         + searchCharacter);
//
//         System.out.println(
//                 "Number of occurrences : "
//                         + count);
//     }
// }

// ============================================================
// PROGRAM 27: replace() METHOD
// ============================================================
/*
 * DEFINITION:
 *
 * The replace() method replaces characters or character
 * sequences inside a String.
 *
 *
 * Syntax:
 *
 *      stringVariable.replace(
//              oldValue,
//              newValue);
 *
 *
 * IMPORTANT:
 *
 * replace() returns a new String because String is immutable.
 *
 *
 * EXAMPLE:
 *
 *      "Java Selenium".replace(" ", "#")
 *
 * Result:
 *
 *      Java#Selenium
 *
 *
 * DIFFERENCE FROM replaceAll():
 *
 * replace() performs literal replacement.
 *
 * replaceAll() accepts a regular expression.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value =
//                 "java selenium is awesome";
//
//         String updatedValue =
//                 value.replace(" ", "#");
//
//         System.out.println(
//                 "Original String : " + value);
//
//         System.out.println(
//                 "Updated String  : "
//                         + updatedValue);
//     }
// }

// ============================================================
// PROGRAM 28: CONVERT INTEGER TO STRING
// ============================================================
/*
 * DEFINITION:
 *
 * Integer-to-String conversion changes a numeric int value
 * into a text value.
 *
 *
 * COMMON METHODS:
 *
 * 1. String.valueOf(number)
 *
 * 2. Integer.toString(number)
 *
 * 3. Concatenating the number with an empty String
 *
 *      "" + number
 *
 *
 * RECOMMENDATION:
 *
 * String.valueOf() and Integer.toString() are clearer than
 * empty String concatenation.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         int number = 452;
//
//         String firstMethod =
//                 String.valueOf(number);
//
//         String secondMethod =
//                 "" + number;
//
//         String thirdMethod =
//                 Integer.toString(number);
//
//         System.out.println(
//                 "Original integer         : "
//                         + number);
//
//         System.out.println(
//                 "Using String.valueOf()   : "
//                         + firstMethod);
//
//         System.out.println(
//                 "Using concatenation      : "
//                         + secondMethod);
//
//         System.out.println(
//                 "Using Integer.toString() : "
//                         + thirdMethod);
//     }
// }

// ============================================================
// PROGRAM 29: indexOf() METHOD
// ============================================================
/*
 * DEFINITION:
 *
 * The indexOf() method returns the index position of the first
 * occurrence of a character or String.
 *
 *
 * Syntax:
 *
 *      stringVariable.indexOf(searchValue);
 *
 *
 * RETURN VALUE:
 *
 * If the value is found:
 *
 *      Returns its starting index.
 *
 * If the value is not found:
 *
 *      Returns -1.
 *
 *
 * EXAMPLE:
 *
 *      "hello world".indexOf("world")
 *
 * Result:
 *
 *      6
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value =
//                 "hello world";
//
//         int firstIndex =
//                 value.indexOf("hello");
//
//         int secondIndex =
//                 value.indexOf("world");
//
//         int missingIndex =
//                 value.indexOf("java");
//
//         System.out.println(
//                 "Input String : " + value);
//
//         System.out.println(
//                 "Index of hello : "
//                         + firstIndex);
//
//         System.out.println(
//                 "Index of world : "
//                         + secondIndex);
//
//         System.out.println(
//                 "Index of java  : "
//                         + missingIndex);
//     }
// }

// ============================================================
// PROGRAM 30: COUNT WORD OCCURRENCES USING indexOf()
// ============================================================
/*
 * PROBLEM:
 *
 * Count how many times a word occurs inside a String.
 *
 *
 * APPROACH:
 *
 * 1. Use indexOf() to find the first occurrence.
 *
 * 2. If indexOf() returns -1, the word is not present.
 *
 * 3. Increase the count when the word is found.
 *
 * 4. Search again after the current occurrence.
 *
 * 5. Continue until indexOf() returns -1.
 *
 *
 * IMPORTANT:
 *
 * searchWord.length() is added to the current index so that
 * the next search starts after the current complete word.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value =
//                 "hello hello world hello";
//
//         String searchWord = "hello";
//
//         int count = 0;
//
//         int index =
//                 value.indexOf(searchWord);
//
//         while (index != -1) {
//
//             count++;
//
//             System.out.println(
//                     "Word found at index : "
//                             + index);
//
//             index = value.indexOf(
//                     searchWord,
//                     index
//                             + searchWord.length());
//         }
//
//         System.out.println(
//                 "Input String          : "
//                         + value);
//
//         System.out.println(
//                 "Word searched         : "
//                         + searchWord);
//
//         System.out.println(
//                 "Number of occurrences : "
//                         + count);
//     }
// }

// ============================================================
// PROGRAM 31: REVERSE A STRING USING FOR LOOP
// ============================================================
/*
 * PROBLEM:
 *
 * Reverse the characters of a String.
 *
 *
 * EXAMPLE:
 *
 * Input:
 *
 *      selenium
 *
 * Output:
 *
 *      muineles
 *
 *
 * APPROACH:
 *
 * 1. Start from the last character.
 *
 * 2. Move backward until index zero.
 *
 * 3. Add every character to another String.
 *
 *
 * NOTE:
 *
 * This approach is easy for beginners.
 *
 * For repeated String modifications, StringBuilder is usually
 * more efficient.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value = "selenium";
//
//         String reversedValue = "";
//
//         for (int index =
//                      value.length() - 1;
//              index >= 0;
//              index--) {
//
//             reversedValue =
//                     reversedValue
//                             + value.charAt(index);
//         }
//
//         System.out.println(
//                 "Original String : " + value);
//
//         System.out.println(
//                 "Reversed String : "
//                         + reversedValue);
//     }
// }

// ============================================================
// PROGRAM 32: REVERSE A STRING USING STRINGBUILDER
// ============================================================
/*
 * PROBLEM:
 *
 * Reverse a String using the StringBuilder reverse() method.
 *
 *
 * APPROACH:
 *
 * 1. Pass the original String to StringBuilder.
 *
 * 2. Call reverse().
 *
 * 3. Convert the result back to String when required.
 *
 *
 * ADVANTAGE:
 *
 * This approach is shorter and generally more efficient than
 * repeatedly concatenating immutable Strings.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value = "selenium";
//
//         String reversedValue =
//                 new StringBuilder(value)
//                         .reverse()
//                         .toString();
//
//         System.out.println(
//                 "Original String : " + value);
//
//         System.out.println(
//                 "Reversed String : "
//                         + reversedValue);
//     }
// }

// ============================================================
// PROGRAM 33: FIND DUPLICATE CHARACTERS
// ============================================================
/*
 * PROBLEM:
 *
 * Find characters that appear more than once in a String.
 *
 *
 * APPROACH:
 *
 * 1. Convert the String into a character array.
 *
 * 2. Use one loop to select a character.
 *
 * 3. Use another loop to compare it with the remaining
 *    characters.
 *
 * 4. Print the character when a duplicate is found.
 *
 *
 * NOTE:
 *
 * This beginner-level nested-loop solution may print a
 * duplicate more than once in some inputs.
 *
 * More advanced solutions can use HashMap or HashSet.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value = "javaprogram";
//
//         char[] characters =
//                 value.toCharArray();
//
//         System.out.println(
//                 "Input String : " + value);
//
//         System.out.println(
//                 "Duplicate characters:");
//
//         for (int firstIndex = 0;
//              firstIndex
//                      < characters.length;
//              firstIndex++) {
//
//             for (int secondIndex =
//                          firstIndex + 1;
//                  secondIndex
//                          < characters.length;
//                  secondIndex++) {
//
//                 if (characters[firstIndex]
//                         == characters[secondIndex]) {
//
//                     System.out.println(
//                             characters[firstIndex]);
//
//                     break;
//                 }
//             }
//         }
//     }
// }

// ============================================================
// PROGRAM 34: COUNT OCCURRENCE OF EVERY CHARACTER
// ============================================================
/*
 * PROBLEM:
 *
 * Count how many times every character occurs inside a String.
 *
 *
 * EXAMPLE:
 *
 * Input:
 *
 *      java
 *
 * Output:
 *
 *      j : 1
 *      a : 2
 *      v : 1
 *
 *
 * APPROACH:
 *
 * 1. Create an integer frequency array.
 *
 * 2. Use every character's numeric value as an array index.
 *
 * 3. Increase the corresponding count.
 *
 * 4. Print each character only once.
 *
 *
 * LIMITATION:
 *
 * The array size used below is suitable for basic ASCII
 * characters.
 *
 * For wider Unicode support, a HashMap is more appropriate.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value =
//                 "geeksforgeeks";
//
//         int[] count = new int[256];
//
//         for (int index = 0;
//              index < value.length();
//              index++) {
//
//             count[value.charAt(index)]++;
//         }
//
//         System.out.println(
//                 "Input String : " + value);
//
//         System.out.println(
//                 "Character occurrences:");
//
//         for (int index = 0;
//              index < value.length();
//              index++) {
//
//             char currentCharacter =
//                     value.charAt(index);
//
//             boolean alreadyPrinted = false;
//
//             for (int previousIndex = 0;
//                  previousIndex < index;
//                  previousIndex++) {
//
//                 if (value.charAt(previousIndex)
//                         == currentCharacter) {
//
//                     alreadyPrinted = true;
//                     break;
//                 }
//             }
//
//             if (!alreadyPrinted) {
//
//                 System.out.println(
//                         currentCharacter
//                                 + " : "
//                                 + count[
//                                 currentCharacter]);
//             }
//         }
//     }
// }

// ============================================================
// PROGRAM 35: lastIndexOf() METHOD
// ============================================================
/*
 * DEFINITION:
 *
 * The lastIndexOf() method returns the index of the last
 * occurrence of a character or String.
 *
 *
 * Syntax:
 *
 *      stringVariable.lastIndexOf(searchValue);
 *
 *
 * RETURN VALUE:
 *
 * If the value is found:
 *
 *      Returns the index of its last occurrence.
 *
 * If the value is not found:
 *
 *      Returns -1.
 *
 *
 * EXAMPLE:
 *
 *      "java.pdf".lastIndexOf('.')
 *
 * Result:
 *
 *      4
 *
 * This is useful when extracting file extensions.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String fileName = "java.pdf";
//
//         int dotIndex =
//                 fileName.lastIndexOf('.');
//
//         System.out.println(
//                 "File name         : "
//                         + fileName);
//
//         System.out.println(
//                 "Last dot position : "
//                         + dotIndex);
//     }
// }

// ============================================================
// PROGRAM 36: EXTRACT FILE EXTENSION
// ============================================================
/*
 * PROBLEM:
 *
 * Extract the extension from a file name.
 *
 *
 * EXAMPLE:
 *
 * Input:
 *
 *      java.pdf
 *
 * Output:
 *
 *      pdf
 *
 *
 * APPROACH:
 *
 * 1. Find the last dot using lastIndexOf('.').
 *
 * 2. Check whether the dot exists.
 *
 * 3. Check whether characters exist after the dot.
 *
 * 4. Use substring(lastDotIndex + 1) to extract the
 *    extension.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String fileName = "java.pdf";
//
//         int lastDotIndex =
//                 fileName.lastIndexOf('.');
//
//         if (lastDotIndex != -1
//                 && lastDotIndex
//                 < fileName.length() - 1) {
//
//             String extension =
//                     fileName.substring(
//                             lastDotIndex + 1);
//
//             System.out.println(
//                     "File name      : "
//                             + fileName);
//
//             System.out.println(
//                     "File extension : "
//                             + extension);
//
//         } else {
//
//             System.out.println(
//                     "The file does not contain "
//                             + "a valid extension.");
//         }
//     }
// }

// ============================================================
// PROGRAM 37: isEmpty() METHOD
// ============================================================
/*
 * DEFINITION:
 *
 * The isEmpty() method checks whether a String contains zero
 * characters.
 *
 *
 * Syntax:
 *
 *      stringVariable.isEmpty();
 *
 *
 * RETURN TYPE:
 *
 * isEmpty() returns a boolean value.
 *
 *
 * EXAMPLES:
 *
 *      "".isEmpty()
 *
 * Result:
 *
 *      true
 *
 *
 *      " ".isEmpty()
 *
 * Result:
 *
 *      false
 *
 * A space is also a character.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String first = "";
//         String second = " ";
//         String third = "Java";
//
//         System.out.println(
//                 "Empty String result : "
//                         + first.isEmpty());
//
//         System.out.println(
//                 "Space String result : "
//                         + second.isEmpty());
//
//         System.out.println(
//                 "Java String result  : "
//                         + third.isEmpty());
//     }
// }

// ============================================================
// PROGRAM 38: split() METHOD
// ============================================================
/*
 * DEFINITION:
 *
 * The split() method divides a String into multiple parts
 * based on a delimiter.
 *
 *
 * Syntax:
 *
 *      stringVariable.split(delimiter);
 *
 *
 * RETURN TYPE:
 *
 * split() returns a String array.
 *
 *
 * EXAMPLE:
 *
 *      "Java,Selenium,Python".split(",")
 *
 * Result:
 *
 *      Java
 *      Selenium
 *      Python
 *
 *
 * IMPORTANT:
 *
 * The split argument is treated as a regular expression.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value =
//                 "Java,Selenium,Python";
//
//         String[] technologies =
//                 value.split(",");
//
//         System.out.println(
//                 "Original String : " + value);
//
//         System.out.println(
//                 "Values after split:");
//
//         for (String technology
//                 : technologies) {
//
//             System.out.println(
//                     technology);
//         }
//     }
// }

// ============================================================
// PROGRAM 39: toCharArray() METHOD
// ============================================================
/*
 * DEFINITION:
 *
 * The toCharArray() method converts a String into an array
 * of characters.
 *
 *
 * Syntax:
 *
 *      char[] characters =
 *              stringVariable.toCharArray();
 *
 *
 * USE CASES:
 *
 * 1. Processing individual characters.
 * 2. Finding duplicates.
 * 3. Reversing a String.
 * 4. Counting vowels or consonants.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value = "Java";
//
//         char[] characters =
//                 value.toCharArray();
//
//         System.out.println(
//                 "Original String : " + value);
//
//         System.out.println(
//                 "Individual characters:");
//
//         for (char character
//                 : characters) {
//
//             System.out.println(
//                     character);
//         }
//     }
// }

// ============================================================
// PROGRAM 40: COMPLETE STRING, STRINGBUILDER AND STRINGBUFFER
// COMPARISON
// ============================================================
/*
 * STRING:
 *
 * 1. Immutable.
 * 2. Content cannot be changed.
 * 3. Suitable when text changes rarely.
 * 4. String literals can use the String Pool.
 *
 *
 * STRINGBUILDER:
 *
 * 1. Mutable.
 * 2. Not synchronized.
 * 3. Usually faster for repeated changes.
 * 4. Suitable for single-threaded operations.
 *
 *
 * STRINGBUFFER:
 *
 * 1. Mutable.
 * 2. Synchronized.
 * 3. Thread-safe.
 * 4. Usually slower than StringBuilder.
 *
 *
 * GENERAL GUIDANCE:
 *
 * Use String:
 *
 *      When the value remains mostly constant.
 *
 * Use StringBuilder:
 *
 *      When the text changes frequently in a single-threaded
 *      program.
 *
 * Use StringBuffer:
 *
 *      When the same mutable text may be accessed and modified
 *      by multiple threads.
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String stringValue = "Java";
//
//         StringBuilder builderValue =
//                 new StringBuilder("Java");
//
//         StringBuffer bufferValue =
//                 new StringBuffer("Java");
//
//         stringValue =
//                 stringValue + " Selenium";
//
//         builderValue.append(
//                 " Selenium");
//
//         bufferValue.append(
//                 " Selenium");
//
//         System.out.println(
//                 "String value       : "
//                         + stringValue);
//
//         System.out.println(
//                 "StringBuilder value: "
//                         + builderValue);
//
//         System.out.println(
//                 "StringBuffer value : "
//                         + bufferValue);
//     }
// }

/*
 * ============================================================
 * PRACTICE ASSIGNMENTS
 * ============================================================
 *
 * 1. Write a Java program to find the length of a String.
 *
 * 2. Write a Java program to get the character available at
 *    a specified index.
 *
 * 3. Write a Java program to compare two Strings using
 *    equals().
 *
 * 4. Write a Java program to compare two Strings without
 *    considering case.
 *
 * 5. Write a Java program to concatenate two Strings.
 *
 * 6. Write a Java program to check whether a String contains
 *    a specified word.
 *
 * 7. Write a Java program to convert a String to uppercase.
 *
 * 8. Write a Java program to convert a String to lowercase.
 *
 * 9. Write a Java program to remove leading and trailing
 *    spaces.
 *
 * 10. Write a Java program to extract a substring.
 *
 * 11. Write a Java program to reverse a String using a loop.
 *
 * 12. Write a Java program to reverse a String using
 *     StringBuilder.
 *
 * 13. Write a Java program to count the occurrence of a
 *     specified character.
 *
 * 14. Write a Java program to count the occurrence of every
 *     character.
 *
 * 15. Write a Java program to find duplicate characters.
 *
 * 16. Write a Java program to replace spaces with #.
 *
 * 17. Write a Java program to count the occurrence of a word.
 *
 * 18. Write a Java program to extract a file extension.
 *
 * 19. Write a Java program to split a comma-separated String.
 *
 * 20. Write a Java program to demonstrate the difference
 *     between String, StringBuilder and StringBuffer.
 *
 * ============================================================
 */

/*
 * Java Array is an object that holds a fixed number of values of a single data
 * type. The length of an Array is established when the Array is created. Array
 * length is fixed, Java Array has Zero based index.
 * 
 * type<int/float/String> nameOfArray [] int array1 [] String s [] /* int
 * intArray[]; int x[]; int[] intArray; byte byteArray[]; short shortsArray[];
 * boolean booleanArray[]; long longArray[]; float floatArray[]; double
 * doubleArray[]; char charArray[]; Declaring Array var-name = new type [size];
 */

//
// int rollno=1222;
// int rollno2=1221;
// String a="sujeeth";
// String b= " ruchira";
// String c= "ashok";

// maths english science
// int rollno= new int[100]
//// String subject= new string[3]

//public class Java_06_Arrays {
//	public static void main(String[] args) {
////		// // int x[]; // declaring array
////		// // <type> nameOfArray []
////		// // x = new int[10]; // allocating memory to array
////		// // String name [];
////		// // name= new String[30];
////		// // Number a[];
//		int a[] = new int[3];
//		a[0] = 10;
//		a[1] = 20;
//		a[2] = 30;
//		System.out.println(a[0]);
//		System.out.println(a[1]);// 50
//		System.out.println(a[2]);// 50
//	}
//}

// ====================================== // 50
//class Java_06_Arrays {
//	public static void main(String[] args) {
//		char abc[] = { 'A', 'B', 'Z' }; // Array of Characters
//		int[] xyz = { 10, 20, 30, 40 }; // Array of Integers
//		String[] a = { "UFT", "Selenium", "RFT" }; // Array of Strings
//		boolean[] b = { true, false, false, true }; // Array of Boolean values
//		float[] abc1 = { 10.0f, 20.1f, 30.9f, 40.99f }; // Array of Integers
//		System.out.println(abc[1]);// B
//		System.out.println(xyz[3]);
//		System.out.println(a[1]);
//		System.out.println(b[2]);
//	}
//}
// =================
//class Java_06_Arrays {
//	public static void main(String[] args) {
//		int array1[] = { 188, 288, 389, 49, 995 };
//		System.out.println(array1.length);// property
//		String s = "java Selenium";
//		System.out.println(s.length());// function
//
//	}
//}

// ====================
//class Java_06_Arrays {
//	public static void main(String[] args) {
//		int array1[] = { 188, 288, 389, 49, 995 };
//		for (int i = 0; i < array1.length; i++) { // (initialization; condition;
//			// increment)
//			System.out.println(array1[i]);// array1[0] array1[1] array1[2]
//			// System.out.println(i);
//
//		}
//
//	}
//}
// =============================
// copying arrary
//class Java_06_Arrays {
//	public static void main(String[] args) {
//		int array1[] = { 1, 2, 3, 4, 5 };
//		int array2[] = array1;
//		System.out.println(array2 == array1);
//		for (int i = 0; i < array2.length; i++) {
//			System.out.println(array2[i]);
//
//		}
//	}
//}
// =================================
//class Java_06_Arrays {
//	public static void main(String[] args) {
//		int array1[] = { 1, 2, 3, 4, 5 };
//		int array2[] = array1;
//		array1[0] = 1000;// This will change the value for array2 as well
//		System.out.println(array2[0]);
//	}
//}

// ====================================
/* copying the array */
//class Java_06_Arrays {
//	public static void main(String[] args) {
//		int array1[] = { 11, 22, 33, 44, 55 };
//		int array2[] = new int[array1.length];
//		for (int i = 0; i < array1.length; i++) {
//			array2[i] = array1[i]; // array2[0]= array1[0]
//			System.out.println(array2[i]);
//
//		}
//		System.out.println("=============array2===========");
//
//		for (int i = 0; i < array2.length; i++) {
//			System.out.println(array2[i]);
//		}
//		System.out.println("array2 == array1 " + (array2 == array1));
//
//	}
//}
// ==============/
// Parameters:src - the source array.srcPos - starting position in the source
// array.dest - the destination
// data.length - the number of array elements to be copied.
//public class Java_06_Arrays {
//	public static void main(String[] args) {
//		int array1[] = { 1, 2, 130, 4, 5 };
//		int array2[] = { 100, 200, 13, 8, 9, 10 };
//		System.arraycopy(array1, 2, array2, 2, 3); // (source, index in source,
//		// destination, index in destination, length)
//		for (int i = 0; i < array2.length; i++) {
//			System.out.println(array2[i]);
//		}
//	}
//}

// ===================================
// Enhanced loop
//public class Java_06_Arrays {
//
//	public static void main(String[] args) {
//
//		char[] vowels = { 'a', 'e', 'i', 'o', 'u' };
//		System.out.println(vowels);
//		System.out.println("***********Enhanced loop on array***********");
//
//		for (char x : vowels) {
//			System.out.println(x);
//		}
//	}
//}

// =====================
//public class Java_06_Arrays {
//
//	public static void main(String[] args) {
//
//		String[] s = { "java", "python", "scala", "ruby", "pearl" };
//
//		for (String language : s) {
//			System.out.println(language + " selenium");
//		}
//	}
//}
// ==========================

// -------------------------------------
// = boolean : false int : 0 double : 0.0 String
// :
// * null User Defined Type : null // =============================
// */
// ================================

//public class Java_06_Arrays {
//	public static void main(String[] args) {
//		int a[] = new int[3];
//		System.out.println(a[0]);
//		System.out.println(a[1]);
//		System.out.println(a[2]);
//
//	}
//}

// ======================

//class Java_06_Arrays {
//	public static void main(String[] args) {
//		System.out.println("String array default values:");
//		String str[] = new String[5];
//		// str[0] = "java";
//		for (String s : str)
//			System.out.print(s + " ");
//		System.out.println("\n\nInteger array default values:");
//		int num[] = new int[5];
//		for (int val : num)
//			System.out.print(val + " ");
//		System.out.println("\n\nDouble array default values:");
//		double dnum[] = new double[5];
//		for (double val : dnum)
//			System.out.print(val + " ");
//		System.out.println("\n\nBoolean array default values:");
//		boolean bnum[] = new boolean[5];
//		for (boolean val : bnum)
//			System.out.print(val + " ");
//		System.out.println("\n\nReference Array default values:");
//		Java_06_Arrays ademo[] = new Java_06_Arrays[5];
//		for (Java_06_Arrays val : ademo)
//			System.out.print(val + " ");
//	}
//}
// ====
//class Java_06_Arrays {
//	public static void main(String[] args) {
//		int var;
//		System.out.print(var);
//
//	}
//}

// ================================ARRAY LIST=================
/* ........... Normal Array............. */
//class Java_06_Arrays {
//	public static void main(String[] args) {
//		int[] arr = new int[3];
//		arr[0] = 1;
//		arr[1] = 2;
//		arr[2] = 2;
//		arr[3] = 2; // java.lang.ArrayIndexOutOfBoundsException
//		System.out.print("array index ");
//
//	}
//}
//// ============================================
//class Java_06_Arrays {
//	public static void main(String[] args) {
//		String[] arr1 = { "UFT", "Selenium", "RFT", "SilkTest" };
//		arr1[4] = "python"; // java.lang.ArrayIndexOutOfBoundsException:
//	}
//}

// ==================================
//class Java_06_Arrays {
//	public static void main(String[] args) {// System.out.println(arr[0]);
//		ArrayList<Integer> arrL = new ArrayList<Integer>(2);
//		// int x[] = new int[3];
//		arrL.add(1);
//		arrL.add(2);
//		arrL.add(33);
//		arrL.add(20);
//		arrL.add(233);
//		System.out.println(arrL.get(4)); // arr[4]
//		System.out.println(arrL);
//		System.out.println(arrL.size());// arr.lenght
//
//	}
//}
// ==========================================
//class Java_06_Arrays {
//	public static void main(String[] args) {
//		int a[];
//		a = new int[5];
//		a[1] = 10;
//		a[3] = 20;
//		System.out.println(a[2]);
//	}
//}
// ===========================================

//class Java_06_Arrays {
//	public static void main(String[] args) {
//		// Sorting of an array
//		int a[] = { 100, 20, 105, 101 };
//		Arrays.sort(a);// util
//		System.out.println(Arrays.toString(a));
//		System.out.println(a[0]);
//
//	}
//}
// =========================
//class Java_06_Arrays {
//	public static void main(String[] args) {
//		// Sorting of an array
//		String a[] = { "abc", "def", "ghi", "jkl", "acd" };
//		Arrays.sort(a);
//		for (int i = 0; i < a.length; i++) {
//			System.out.print(a[i]);
//			System.out.print(" ");
//
//		}
//	}
//}

// ======================================
// special char < no < capital letter < small letter
//class Java_06_Arrays {
//	public static void main(String[] args) {
//		String arr1[] = { "1212z", "x", "c", "d", "A", "222", "$$$$" };
//		Arrays.sort(arr1);
//		for (int i = 0; i < arr1.length; i++) {
//			System.out.println(arr1[i]);
//		}
//	}
//}
// =====================================
class Java_06_Arrays {
	public static void main(String[] args) {
		int a[];
		a = new int[5];
		Arrays.fill(a, 1111);// fill the values by 10
		System.out.println(Arrays.toString(a));

	}
}

// ================================

// Write a Java program to sum values of an array.
// Write a Java program to find max value of an integer array.
// Write a Java program to find min value of an integer array.
// Write a Java program to calculate the average value of array elements.
//
// Write a Java program to test if an array contains a specific value.
//
// Write a Java program to find the index of an array element.
//
// Write a Java program to remove a specific element from an array.
//
// Write a Java program to reverse an array of integer values
//
// Write a Java program to find the duplicate values of an array of integer
// values.
//

// value=10 arr={1,,3,4,16,67,10}for(i=0;i<arr.lenght;i++){if arr[i]=value}

// Comparing array
// class O6_JavaArrays {
// public static void main(String[] args) {
// int[] arrayone = { 2, 5, 6, 7, 8 };
// // int[] arraytwo;
// int[] arraytwo = { 2, 5, 9, 7, 8 };//
// // arraytwo = arrayone;
// boolean same = false;
// // System.out.println(arrayone == arraytwo);
// // // System.out.println(arrayone);
// // // System.out.println(arraytwo);
// // //
// for (int i = 0; i < arrayone.length; i++) {
// if (arrayone[i] == arraytwo[i]) {
// same = true;
// } else {
// // System.out.println("different");
// same = false;
// break;
// }
// // //
// }
// if (same) {
// System.out.println("same array");
// } else {
// System.out.println("different");
// // //
// }
// // System.out.println(Arrays.equals(arrayone, arraytwo));
// } //
// }
////
// ==========================

// class O6_JavaArrays {
// public static void main(String[] args) {
//
// // int[] array1 = { 1, 2, 3, 4, 5 };
// // int[] array2 = new int[array1.length];
// int[] array2 = { 3, 4, 5, 6, 7 };
// //// // //
// String[] names = { "abc", "sys", "xyz", "ashok" };
//
// for (int i = 0; i < names.length; i++) {
// if (names[i].startsWith("a")) {
// System.out.println(names[i]);
// }
//
// }
// }
// }
// ========================
// class O6_JavaArrays {
//
// public static void main(String[] args) {
//
// int[] a = { 1, 2, 3, 4, 5, 6 };
// int i = a.length;
//
// while (i >= 1) {
// System.out.print(a[i]);
// i--;
// }
// }
// }

/*****************************
 * Length of array "a" is 6, so the value of the variable i is 6. Execution of
 * while loop will try to print array element reverse as variable "i" has
 * initial value 6 , So trying to access element with index position 6 will
 * cause ArrayIndexOutOfBoundsException since the array positions start with0.
 * Hence the correct option is D.
 */

// class O6_JavaArrays {
// public static void main(String[] args) {
// int a[] = {};
// System.out.print(a instanceof Object);
// }
// }
//
// class O6_JavaArrays {
// public static void main(String[] args) {
// int a[] = { 1, 2, 053, 4 };
// int b[][] = { { 1, 2, 4 }, { 2, 2, 1 }, { 0, 43, 2 } };
// System.out.print(a[3] == b[0][2]);
// System.out.print(" " + (a[2] == b[2][1]));
// }
// }
/*
 * Indexing of array elements begin with zero. So [1] refers to the second
 * element of an array. So here a[3] refers to the fourth element of array a.
 * It's value is 4 and we have assigned 4 to b[0][2]. We have assigned octal
 * value to a[2] so the value of element is 43 in decimals. And we have assigned
 * 43 in decimal to b[2][1]. So both will print true. According to above reasons
 * A, B and C are incorrect. E is incorrect as code compiles fine.
 */
