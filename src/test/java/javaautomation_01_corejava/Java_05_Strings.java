package javaautomation_01_corejava;

/*
 * ============================================================ PROGRAM 1:
 * INTRODUCTION TO STRING
 *
 * DEFINITION:
 *
 * A String is a sequence of characters used to store text.
 *
 * A String value is written inside double quotation marks.
 *
 * Example:
 *
 * String language = "Java";
 *
 * A single character is stored using the char data type and written inside
 * single quotation marks.
 *
 * Example:
 *
 * char letter = 'J';
 *
 * STRINGS CAN BE CREATED IN TWO COMMON WAYS:
 *
 * 1. Using a String literal:
 *
 * String tool = "Selenium";
 *
 * 2. Using the new keyword:
 *
 * String tool = new String("Selenium");
 *
 * String literals are generally stored in the String Pool.
 *
 * The new String() statement explicitly creates a separate String object in
 * heap memory.
 *
 * ============================================================
 */

//public class Java_05_Strings {
//
//	public static void main(String[] args) {
//
//		// Creating a String using a String literal.
//		String automationTool = "Selenium";
//
//		// Creating a String object using the new keyword.
//		String courseName = new String("Java Selenium");
//
//		System.out.println("String literal value : " + automationTool);
//
//		System.out.println("String object value  : " + courseName);
//
//		System.out.println("Text value           : Hello Selenium");
//
//		System.out.println("Character value      : " + 'H');
//
//		System.out.println("Numeric String       : " + "123");
//
//		System.out.println("Mixed String         : " + "123 Java Selenium $$$");
//	}
//}

/*
 * ============================================================ 
 * PROGRAM 2:
 * STRING LITERAL AND STRING POOL
 *
 * DEFINITION:
 *
 * The String Pool is a special memory area used by Java to store String
 * literals.
 *
 * When the same String literal is created more than once, Java normally reuses
 * the existing pooled object instead of creating another object.
 *
 * Example:
 *
 * String first = "java"; String second = "java";
 *
 * Both variables normally refer to the same String object in the String Pool.
 *
 * The == operator compares object references.
 *
 * Therefore:
 *
 * first == second
 *
 * returns true because both variables refer to the same pooled String object.
 *
 * ============================================================
 */

//public class Java_05_Strings {
//
//	public static void main(String[] args) {
//
//		// Both variables use the same String literal.
//		String first = "java";
//		String second = "java";
//
//		// This variable contains a different String literal.
//		String third = "python";
//
//		System.out.println("First String             : " + first);
//
//		System.out.println("Second String            : " + second);
//
//		System.out.println("Third String             : " + third);
//
//		System.out.println("first == second          : " + (first == second));
//
//		System.out.println("first == third           : " + (first == third));
//
//		System.out.println("Same literal reference   : " + (first == second));
//
//		System.out.println("Different literal values : " + (first == third));
//	}
//}

/*
 * ============================================================ 
 * PROGRAM 3:
 * STRING OBJECT USING new KEYWORD
 *
 * DEFINITION:
 *
 * A String object can be explicitly created using the new keyword.
 *
 * Syntax:
 *
 * String variable = new String("value");
 *
 * Every execution of new String() creates a separate String object in heap
 * memory.
 *
 * Example:
 *
 * String first = new String("java"); String second = new String("java");
 *
 * Both objects contain the same text, but their references are different.
 *
 * The == operator compares references, not content.
 *
 * Therefore:
 *
 * first == second
 *
 * returns false.
 *
 * ============================================================
 */

public class Java_05_Strings {

	public static void main(String[] args) {

		// Creating two separate String objects.
		String first = new String("java");
		String second = new String("java");

		System.out.println("First String              : " + first);

		System.out.println("Second String             : " + second);

		System.out.println("Comparison using ==       : " + (first == second));

		System.out.println("Reason                     : " + "Both references point to separate objects.");
	}
}

/*
 * ============================================================ PROGRAM 4:
 * DIFFERENCE BETWEEN == AND equals()
 *
 * DEFINITION:
 *
 * Java provides two common ways to compare Strings:
 *
 * 1. == operator 2. equals() method
 *
 * == OPERATOR:
 *
 * The == operator compares object references.
 *
 * It checks whether two variables point to the same object in memory.
 *
 * equals() METHOD:
 *
 * The equals() method compares the actual content stored inside two String
 * objects.
 *
 * Example:
 *
 * String first = new String("java"); String second = new String("java");
 *
 * first == second
 *
 * Result: false
 *
 * first.equals(second)
 *
 * Result: true
 *
 * Use equals() when comparing String values.
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String first = new String("java");
//         String second = new String("java");
//
//         System.out.println(
//                 "First String              : " + first);
//
//         System.out.println(
//                 "Second String             : " + second);
//
//         // Comparing object references.
//         System.out.println(
//                 "Using ==                  : "
//                         + (first == second));
//
//         // Comparing actual String content.
//         System.out.println(
//                 "Using equals()            : "
//                         + first.equals(second));
//
//         System.out.println(
//                 "Reference comparison      : False");
//
//         System.out.println(
//                 "Content comparison        : True");
//     }
// }

/*
 * ============================================================ PROGRAM 5:
 * equalsIgnoreCase() METHOD
 *
 * DEFINITION:
 *
 * The equalsIgnoreCase() method compares two Strings without considering
 * uppercase and lowercase differences.
 *
 * Syntax:
 *
 * firstString.equalsIgnoreCase(secondString);
 *
 * equals() is case-sensitive.
 *
 * equalsIgnoreCase() is not case-sensitive.
 *
 * Example:
 *
 * "java".equals("JAVA")
 *
 * Result: false
 *
 * "java".equalsIgnoreCase("JAVA")
 *
 * Result: true
 *
 * RETURN TYPE:
 *
 * boolean
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String first = "java";
//         String second = "JAVA";
//
//         System.out.println(
//                 "First String                  : " + first);
//
//         System.out.println(
//                 "Second String                 : " + second);
//
//         // Case-sensitive comparison.
//         System.out.println(
//                 "Using equals()               : "
//                         + first.equals(second));
//
//         // Case-insensitive comparison.
//         System.out.println(
//                 "Using equalsIgnoreCase()     : "
//                         + first.equalsIgnoreCase(second));
//     }
// }

/*
 * ============================================================ PROGRAM 6:
 * STRING CONCATENATION USING + OPERATOR
 *
 * DEFINITION:
 *
 * String concatenation means joining two or more values together.
 *
 * The + operator can be used to concatenate Strings.
 *
 * Java evaluates the + operator from left to right.
 *
 * If both values are numbers, Java performs addition.
 *
 * After Java encounters a String, the remaining values are joined as text.
 *
 * Example 1:
 *
 * "Selenium" + 1 + 1
 *
 * Output:
 *
 * Selenium11
 *
 * Example 2:
 *
 * 1 + 1 + "Selenium"
 *
 * Output:
 *
 * 2Selenium
 *
 * Parentheses are evaluated first.
 *
 * "Selenium" + (1 + 1)
 *
 * Output:
 *
 * Selenium2
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         System.out.println(
//                 "\"Selenium\" + \"1\"              : "
//                         + ("Selenium" + "1"));
//
//         System.out.println(
//                 "\"Selenium\" + 1 + 1              : "
//                         + ("Selenium" + 1 + 1));
//
//         System.out.println(
//                 "1 + 1 + \"Selenium\"              : "
//                         + (1 + 1 + "Selenium"));
//
//         System.out.println(
//                 "\"1\" + 1 + \"Selenium\"           : "
//                         + ("1" + 1 + "Selenium"));
//
//         System.out.println(
//                 "1 + 1 + \"Selenium\" + 1 + 1      : "
//                         + (1 + 1 + "Selenium" + 1 + 1));
//
//         System.out.println(
//                 "\"Selenium\" + (1 + 1)            : "
//                         + ("Selenium" + (1 + 1)));
//     }
// }

/*
 * ============================================================ PROGRAM 7:
 * CHARACTER AND NUMBER CALCULATION
 *
 * DEFINITION:
 *
 * The char data type stores a single character.
 *
 * A char value is written inside single quotation marks.
 *
 * Example:
 *
 * char letter = 'A';
 *
 * Every character has a corresponding Unicode numeric value.
 *
 * The Unicode value of uppercase A is 65.
 *
 * Therefore:
 *
 * 'A' + 1 + 1
 *
 * becomes:
 *
 * 65 + 1 + 1
 *
 * Output:
 *
 * 67
 *
 * When a char is concatenated with a String, it is treated as text.
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         // 'A' has the numeric value 65.
//         System.out.println(
//                 "'A' + 1 + 1              : "
//                         + ('A' + 1 + 1));
//
//         System.out.println(
//                 "1 + 1 + 'A'              : "
//                         + (1 + 1 + 'A'));
//
//         // Since a String appears first, A is concatenated.
//         System.out.println(
//                 "\"Java\" + 'A'            : "
//                         + ("Java" + 'A'));
//     }
// }

/*
 * ============================================================ PROGRAM 8:
 * length() METHOD
 *
 * DEFINITION:
 *
 * The length() method returns the total number of characters available inside a
 * String.
 *
 * Syntax:
 *
 * stringVariable.length();
 *
 * Spaces, numbers and special characters are also counted.
 *
 * Example:
 *
 * String value = "Java";
 *
 * value.length()
 *
 * Output:
 *
 * 4
 *
 * RETURN TYPE:
 *
 * int
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String email = "abcdfg@gmail.com";
//
//         int stringLength = email.length();
//
//         System.out.println(
//                 "Input String              : " + email);
//
//         System.out.println(
//                 "Length of String          : "
//                         + stringLength);
//
//         System.out.println(
//                 "Last valid character index: "
//                         + (stringLength - 1));
//     }
// }

/*
 * ============================================================ PROGRAM 9:
 * contains() METHOD
 *
 * DEFINITION:
 *
 * The contains() method checks whether a String contains a specified sequence
 * of characters.
 *
 * Syntax:
 *
 * mainString.contains(searchValue);
 *
 * RETURN TYPE:
 *
 * boolean
 *
 * It returns true when the sequence is present.
 *
 * It returns false when the sequence is not present.
 *
 * contains() is case-sensitive.
 *
 * Example:
 *
 * "Selenium".contains("selenium")
 *
 * Output:
 *
 * false
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String email = "abcdfg@gmail.com";
//
//         System.out.println(
//                 "Input String          : " + email);
//
//         System.out.println(
//                 "Contains \"yahoo\"      : "
//                         + email.contains("yahoo"));
//
//         System.out.println(
//                 "Contains \"gmail\"      : "
//                         + email.contains("gmail"));
//
//         System.out.println(
//                 "Contains \"Gmail\"      : "
//                         + email.contains("Gmail"));
//
//         System.out.println(
//                 "Method is case-sensitive: Yes");
//     }
// }

/*
 * ============================================================ PROGRAM 10:
 * charAt() METHOD
 *
 * DEFINITION:
 *
 * The charAt() method returns the character available at a specified index
 * position.
 *
 * Syntax:
 *
 * stringVariable.charAt(index);
 *
 * String indexing starts from zero.
 *
 * Example:
 *
 * String value = "Java";
 *
 * J a v a 0 1 2 3
 *
 * value.charAt(0)
 *
 * Output:
 *
 * J
 *
 * RETURN TYPE:
 *
 * char
 *
 * If the index is negative or greater than the last valid index, Java throws
 * StringIndexOutOfBoundsException.
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String email = "abcdfg@gmail.com";
//         int index = 4;
//
//         char result = email.charAt(index);
//
//         System.out.println(
//                 "Input String       : " + email);
//
//         System.out.println(
//                 "Requested index    : " + index);
//
//         System.out.println(
//                 "Character at index : " + result);
//
//         System.out.println(
//                 "Last valid index   : "
//                         + (email.length() - 1));
//     }
// }

/*
 * ============================================================ PROGRAM 11:
 * concat() METHOD
 *
 * DEFINITION:
 *
 * The concat() method joins one String to the end of another String.
 *
 * Syntax:
 *
 * firstString.concat(secondString);
 *
 * Example:
 *
 * String first = "Java"; String second = " Selenium";
 *
 * first.concat(second)
 *
 * Output:
 *
 * Java Selenium
 *
 * String is immutable.
 *
 * Therefore, concat() does not modify the original String.
 *
 * It returns a new String containing the combined value.
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String first = "Java";
//         String second = " Selenium";
//
//         // concat() returns a new String.
//         String result = first.concat(second);
//
//         System.out.println(
//                 "First String        : " + first);
//
//         System.out.println(
//                 "Second String       : " + second);
//
//         System.out.println(
//                 "Concatenated value  : " + result);
//
//         System.out.println(
//                 "Original first value: " + first);
//     }
// }

/*
 * ============================================================ PROGRAM 12:
 * substring() METHOD
 *
 * DEFINITION:
 *
 * The substring() method extracts a portion of an existing String and returns
 * it as a new String.
 *
 * A substring is a smaller part of a complete String.
 *
 * TWO FORMS:
 *
 * 1. substring(startIndex)
 *
 * Extracts characters from startIndex until the end.
 *
 * 2. substring(startIndex, endIndex)
 *
 * Extracts characters from startIndex to endIndex - 1.
 *
 * IMPORTANT:
 *
 * startIndex is included.
 *
 * endIndex is excluded.
 *
 * Example:
 *
 * String value = "Selenium";
 *
 * S e l e n i u m 0 1 2 3 4 5 6 7
 *
 * value.substring(0, 4)
 *
 * Output:
 *
 * Sele
 *
 * value.substring(4)
 *
 * Output:
 *
 * nium
 *
 * Invalid indexes cause StringIndexOutOfBoundsException.
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String email = "abcdfg@gmail.com";
//
//         System.out.println(
//                 "Original String       : " + email);
//
//         System.out.println(
//                 "String length         : "
//                         + email.length());
//
//         System.out.println(
//                 "substring(0, 4)       : "
//                         + email.substring(0, 4));
//
//         System.out.println(
//                 "substring(0, 8)       : "
//                         + email.substring(0, 8));
//
//         System.out.println(
//                 "substring(1, 3)       : "
//                         + email.substring(1, 3));
//
//         System.out.println(
//                 "substring(9)          : "
//                         + email.substring(9));
//
//         System.out.println(
//                 "substring(0)          : "
//                         + email.substring(0));
//
//         System.out.println(
//                 "Original value remains: " + email);
//     }
// }

/*
 * ============================================================ PROGRAM 13:
 * StringIndexOutOfBoundsException
 *
 * DEFINITION:
 *
 * StringIndexOutOfBoundsException is a runtime exception.
 *
 * It occurs when a program tries to use a String index outside the valid range.
 *
 * Example:
 *
 * If a String has a length of 16, its valid character indexes are 0 to 15.
 *
 * substring(0, 24) is invalid because 24 is greater than the String length.
 *
 * The code compiles successfully.
 *
 * The exception occurs during program execution.
 *
 * Therefore, it is a runtime exception.
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String email = "abcdfg@gmail.com";
//
//         System.out.println(
//                 "Input String        : " + email);
//
//         System.out.println(
//                 "String length       : "
//                         + email.length());
//
//         System.out.println(
//                 "Requested end index : 24");
//
//         System.out.println(
//                 "Executing substring(0, 24)...");
//
//         // This statement throws a runtime exception.
//         System.out.println(
//                 email.substring(0, 24));
//     }
// }

/*
 * ============================================================ PROGRAM 14:
 * STRING COMPARISON IN if USING ==
 *
 * DEFINITION:
 *
 * The == operator compares object references.
 *
 * It checks whether two variables point to the same object in memory.
 *
 * It does not compare the actual String content.
 *
 * Example:
 *
 * String value = new String("selenium");
 *
 * value == "selenium"
 *
 * Output:
 *
 * false
 *
 * The String object and the String literal normally have different references.
 *
 * Use equals() to compare String content.
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value = new String("selenium");
//
//         System.out.println(
//                 "String value             : " + value);
//
//         System.out.println(
//                 "Comparison being used    : ==");
//
//         if (value == "selenium") {
//
//             System.out.println(
//                     "Result                   : Value found");
//
//         } else {
//
//             System.out.println(
//                     "Result                   : Value not found");
//
//             System.out.println(
//                     "Reason                   : "
//                             + "References are different");
//         }
//     }
// }

/*
 * ============================================================ PROGRAM 15:
 * STRING COMPARISON IN if USING equals()
 *
 * DEFINITION:
 *
 * The equals() method compares the actual content of two Strings.
 *
 * Syntax:
 *
 * firstString.equals(secondString);
 *
 * RETURN TYPE:
 *
 * boolean
 *
 * equals() returns true when both Strings contain exactly the same characters.
 *
 * equals() is case-sensitive.
 *
 * Example:
 *
 * "selenium".equals("selenium")
 *
 * Output:
 *
 * true
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value = new String("selenium");
//
//         System.out.println(
//                 "String value             : " + value);
//
//         System.out.println(
//                 "Comparison being used    : equals()");
//
//         if (value.equals("selenium")) {
//
//             System.out.println(
//                     "Result                   : Value found");
//
//             System.out.println(
//                     "Reason                   : "
//                             + "Content is equal");
//
//         } else {
//
//             System.out.println(
//                     "Result                   : Value not found");
//         }
//     }
// }

/*
 * ============================================================ PROGRAM 16:
 * toUpperCase() AND toLowerCase()
 *
 * DEFINITION:
 *
 * The toUpperCase() method converts all alphabetic characters in a String to
 * uppercase.
 *
 * The toLowerCase() method converts all alphabetic characters in a String to
 * lowercase.
 *
 * Syntax:
 *
 * stringVariable.toUpperCase();
 *
 * stringVariable.toLowerCase();
 *
 * Both methods return new String objects.
 *
 * They do not modify the original String because String is immutable.
 *
 * ============================================================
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
//                 "Original value       : " + value);
//
//         System.out.println(
//                 "Uppercase value      : "
//                         + uppercaseValue);
//
//         System.out.println(
//                 "Lowercase value      : "
//                         + lowercaseValue);
//
//         System.out.println(
//                 "Original value remains: " + value);
//     }
// }

/*
 * ============================================================ PROGRAM 17:
 * trim() METHOD
 *
 * DEFINITION:
 *
 * The trim() method removes leading and trailing spaces from a String.
 *
 * Leading spaces are spaces before the first character.
 *
 * Trailing spaces are spaces after the last character.
 *
 * trim() does not remove spaces between words.
 *
 * Syntax:
 *
 * stringVariable.trim();
 *
 * Example:
 *
 * " Java Selenium "
 *
 * After trim():
 *
 * "Java Selenium"
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value = " Selenium Java ";
//
//         String trimmedValue = value.trim();
//
//         System.out.println(
//                 "Before trim             : [" + value + "]");
//
//         System.out.println(
//                 "After trim              : ["
//                         + trimmedValue + "]");
//
//         System.out.println(
//                 "Original length         : "
//                         + value.length());
//
//         System.out.println(
//                 "Trimmed length          : "
//                         + trimmedValue.length());
//
//         System.out.println(
//                 "Middle space is retained: Yes");
//     }
// }

/*
 * ============================================================ PROGRAM 18:
 * startsWith() AND endsWith()
 *
 * DEFINITION:
 *
 * startsWith() checks whether a String begins with a specified prefix.
 *
 * endsWith() checks whether a String ends with a specified suffix.
 *
 * Syntax:
 *
 * stringVariable.startsWith(prefix);
 *
 * stringVariable.endsWith(suffix);
 *
 * RETURN TYPE:
 *
 * boolean
 *
 * Both methods are case-sensitive.
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value = "Selenium Testing";
//
//         System.out.println(
//                 "Input String              : " + value);
//
//         System.out.println(
//                 "Starts with \"Selenium\"    : "
//                         + value.startsWith("Selenium"));
//
//         System.out.println(
//                 "Starts with \"selenium\"    : "
//                         + value.startsWith("selenium"));
//
//         System.out.println(
//                 "Ends with \"Testing\"       : "
//                         + value.endsWith("Testing"));
//
//         System.out.println(
//                 "Ends with \"ing\"           : "
//                         + value.endsWith("ing"));
//
//         System.out.println(
//                 "Ends with \"Selenium\"      : "
//                         + value.endsWith("Selenium"));
//     }
// }

/*
 * ============================================================ PROGRAM 19:
 * STRING IMMUTABILITY
 *
 * DEFINITION:
 *
 * String is immutable.
 *
 * Immutable means the content of a String object cannot be modified after the
 * object is created.
 *
 * When a new value is assigned, the original String object is not changed.
 *
 * The variable starts referring to another String object.
 *
 * Methods such as concat(), replace(), substring(), toUpperCase() and
 * toLowerCase() return new Strings.
 *
 * Individual String characters cannot be modified directly.
 *
 * Invalid example:
 *
 * value.charAt(0) = 'J';
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value = "selenium";
//
//         System.out.println(
//                 "Initial String value      : " + value);
//
//         // The variable now refers to another String.
//         value = "jelenium";
//
//         System.out.println(
//                 "After first reassignment  : " + value);
//
//         // The variable is reassigned again.
//         value = "Python";
//
//         System.out.println(
//                 "After second reassignment : " + value);
//
//         System.out.println(
//                 "String is immutable       : Yes");
//
//         // Invalid operation:
//         // value.charAt(0) = 'J';
//     }
// }

/*
 * ============================================================ PROGRAM 20:
 * StringBuilder append() METHOD
 *
 * DEFINITION:
 *
 * StringBuilder is a mutable sequence of characters.
 *
 * Mutable means its content can be modified after the object is created.
 *
 * The append() method adds text at the end of a StringBuilder.
 *
 * Syntax:
 *
 * builder.append(value);
 *
 * StringBuilder modifies the existing object instead of creating a new object
 * for every change.
 *
 * StringBuilder is not synchronized.
 *
 * It is generally suitable for single-threaded applications.
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         StringBuilder value =
//                 new StringBuilder("Python");
//
//         System.out.println(
//                 "Before append          : " + value);
//
//         // Adding text to the existing object.
//         value.append(" Selenium");
//
//         System.out.println(
//                 "After append           : " + value);
//
//         System.out.println(
//                 "StringBuilder is mutable: Yes");
//     }
// }

/*
 * ============================================================ PROGRAM 21:
 * StringBuilder MUTABILITY
 *
 * DEFINITION:
 *
 * StringBuilder is mutable.
 *
 * Methods such as append(), insert(), replace(), delete() and reverse() modify
 * the same StringBuilder object.
 *
 * System.identityHashCode() returns an identity-based hash value for an object.
 *
 * The identity value remains the same before and after append() because the
 * same StringBuilder object is modified.
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         StringBuilder value =
//                 new StringBuilder("Python");
//
//         int identityBefore =
//                 System.identityHashCode(value);
//
//         System.out.println(
//                 "Initial value              : " + value);
//
//         System.out.println(
//                 "Identity before append     : "
//                         + identityBefore);
//
//         value.append(" Selenium");
//
//         int identityAfter =
//                 System.identityHashCode(value);
//
//         System.out.println(
//                 "Updated value              : " + value);
//
//         System.out.println(
//                 "Identity after append      : "
//                         + identityAfter);
//
//         System.out.println(
//                 "Same object after append   : "
//                         + (identityBefore == identityAfter));
//     }
// }

/*
 * ============================================================ PROGRAM 22:
 * StringBuilder reverse() METHOD
 *
 * DEFINITION:
 *
 * The reverse() method reverses the order of all characters inside a
 * StringBuilder.
 *
 * Syntax:
 *
 * builder.reverse();
 *
 * Example:
 *
 * Java
 *
 * After reverse():
 *
 * avaJ
 *
 * reverse() modifies the existing StringBuilder object.
 *
 * ============================================================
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
//                 "Original value         : " + value);
//
//         // Reversing all characters.
//         value.reverse();
//
//         System.out.println(
//                 "Reversed value         : " + value);
//
//         System.out.println(
//                 "Original object changed: Yes");
//     }
// }

/*
 * ============================================================ PROGRAM 23:
 * StringBuilder insert() METHOD
 *
 * DEFINITION:
 *
 * The insert() method adds text at a specified index without deleting the
 * existing content.
 *
 * Syntax:
 *
 * builder.insert(index, value);
 *
 * Existing characters are shifted to the right.
 *
 * The length of the StringBuilder increases.
 *
 * Example:
 *
 * Java Selenium
 *
 * insert(5, "Automation ")
 *
 * Output:
 *
 * Java Automation Selenium
 *
 * ============================================================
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
//                 "Before insert          : " + value);
//
//         System.out.println(
//                 "Original length        : "
//                         + value.length());
//
//         // Inserting text from index 5.
//         value.insert(5, "Automation ");
//
//         System.out.println(
//                 "After insert           : " + value);
//
//         System.out.println(
//                 "Updated length         : "
//                         + value.length());
//     }
// }

/*
 * ============================================================ PROGRAM 24:
 * StringBuilder replace() METHOD
 *
 * DEFINITION:
 *
 * The replace() method replaces characters between two index positions with
 * another value.
 *
 * Syntax:
 *
 * builder.replace(startIndex, endIndex, replacement);
 *
 * startIndex is included.
 *
 * endIndex is excluded.
 *
 * Example:
 *
 * 0123456789
 *
 * replace(0, 4, "AAAA")
 *
 * Characters at indexes 0, 1, 2 and 3 are replaced.
 *
 * Output:
 *
 * AAAA456789
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         StringBuilder value =
//                 new StringBuilder("0123456789");
//
//         System.out.println(
//                 "Original value        : " + value);
//
//         System.out.println(
//                 "Replacing indexes     : 0 to 3");
//
//         // End index 4 is excluded.
//         value.replace(0, 4, "AAAA");
//
//         System.out.println(
//                 "Value after replace   : " + value);
//     }
// }

/*
 * ============================================================ PROGRAM 25:
 * STRINGBUILDER AND STRINGBUFFER
 *
 * DEFINITION:
 *
 * StringBuilder and StringBuffer are mutable character sequences.
 *
 * Both allow repeated modifications to the same object.
 *
 * STRINGBUILDER:
 *
 * 1. Mutable. 2. Not synchronized. 3. Usually faster. 4. Suitable for
 * single-threaded applications.
 *
 * STRINGBUFFER:
 *
 * 1. Mutable. 2. Synchronized. 3. Thread-safe. 4. Usually slower than
 * StringBuilder. 5. Suitable when multiple threads modify the same text.
 *
 * ============================================================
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
//         System.out.println(
//                 "Initial StringBuilder value : "
//                         + builder);
//
//         System.out.println(
//                 "Initial StringBuffer value  : "
//                         + buffer);
//
//         builder.append(" Selenium");
//         buffer.append(" Selenium");
//
//         System.out.println(
//                 "Updated StringBuilder value : "
//                         + builder);
//
//         System.out.println(
//                 "Updated StringBuffer value  : "
//                         + buffer);
//
//         System.out.println(
//                 "StringBuilder synchronized  : No");
//
//         System.out.println(
//                 "StringBuffer synchronized   : Yes");
//
//         System.out.println(
//                 "StringBuffer thread-safe    : Yes");
//     }
// }

/*
 * ============================================================ PROGRAM 26:
 * COUNT OCCURRENCE OF A CHARACTER
 *
 * DEFINITION:
 *
 * This program counts how many times a specified character occurs inside a
 * String.
 *
 * APPROACH:
 *
 * 1. Initialize count to zero. 2. Visit each character using a loop. 3. Compare
 * each character with the search character. 4. Increase count whenever a match
 * is found.
 *
 * charAt(index) is used to access every character.
 *
 * TIME COMPLEXITY:
 *
 * O(n), where n is the length of the String.
 *
 * ============================================================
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
//             // Checking the current character.
//             if (value.charAt(index)
//                     == searchCharacter) {
//
//                 count++;
//             }
//         }
//
//         System.out.println(
//                 "Input String          : " + value);
//
//         System.out.println(
//                 "Character searched    : "
//                         + searchCharacter);
//
//         System.out.println(
//                 "Number of occurrences : " + count);
//     }
// }

/*
 * ============================================================ PROGRAM 27:
 * replace() METHOD
 *
 * DEFINITION:
 *
 * The replace() method replaces characters or character sequences inside a
 * String.
 *
 * Syntax:
 *
 * stringVariable.replace(oldValue, newValue);
 *
 * String is immutable.
 *
 * Therefore, replace() returns a new String and does not modify the original
 * String.
 *
 * replace() performs literal replacement.
 *
 * replaceAll() accepts a regular expression.
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value =
//                 "java selenium is awesome";
//
//         // Replacing every space with #.
//         String updatedValue =
//                 value.replace(" ", "#");
//
//         System.out.println(
//                 "Original String         : " + value);
//
//         System.out.println(
//                 "Replacement             : Space with #");
//
//         System.out.println(
//                 "Updated String          : "
//                         + updatedValue);
//
//         System.out.println(
//                 "Original value unchanged: " + value);
//     }
// }

/*
 * ============================================================ PROGRAM 28:
 * CONVERT INTEGER TO STRING
 *
 * DEFINITION:
 *
 * Integer-to-String conversion changes an int value into a text value.
 *
 * COMMON METHODS:
 *
 * 1. String.valueOf(number)
 *
 * 2. Integer.toString(number)
 *
 * 3. Concatenating the integer with an empty String
 *
 * "" + number
 *
 * String.valueOf() and Integer.toString() clearly show the purpose of the
 * conversion.
 *
 * ============================================================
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
//                 "Original integer          : "
//                         + number);
//
//         System.out.println(
//                 "Using String.valueOf()    : "
//                         + firstMethod);
//
//         System.out.println(
//                 "Using concatenation       : "
//                         + secondMethod);
//
//         System.out.println(
//                 "Using Integer.toString()  : "
//                         + thirdMethod);
//
//         System.out.println(
//                 "Converted value data type : String");
//     }
// }

/*
 * ============================================================ PROGRAM 29:
 * indexOf() METHOD
 *
 * DEFINITION:
 *
 * The indexOf() method returns the index position of the first occurrence of a
 * character or String.
 *
 * Syntax:
 *
 * stringVariable.indexOf(searchValue);
 *
 * If the value is found, indexOf() returns its starting index.
 *
 * If the value is not found, indexOf() returns -1.
 *
 * Example:
 *
 * "hello world".indexOf("world")
 *
 * Output:
 *
 * 6
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value = "hello world";
//
//         int helloIndex =
//                 value.indexOf("hello");
//
//         int worldIndex =
//                 value.indexOf("world");
//
//         int javaIndex =
//                 value.indexOf("java");
//
//         System.out.println(
//                 "Input String       : " + value);
//
//         System.out.println(
//                 "Index of \"hello\"  : "
//                         + helloIndex);
//
//         System.out.println(
//                 "Index of \"world\"  : "
//                         + worldIndex);
//
//         System.out.println(
//                 "Index of \"java\"   : "
//                         + javaIndex);
//
//         System.out.println(
//                 "-1 means           : Value not found");
//     }
// }

/*
 * ============================================================ PROGRAM 30:
 * COUNT WORD OCCURRENCES
 *
 * DEFINITION:
 *
 * This program counts how many times a specified word occurs inside a String.
 *
 * APPROACH:
 *
 * 1. Use indexOf() to find the first occurrence. 2. Increase count when the
 * word is found. 3. Search again after the current occurrence. 4. Continue
 * until indexOf() returns -1.
 *
 * searchWord.length() is added to the current index so that the next search
 * starts after the current word.
 *
 * ============================================================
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
//                     "Word found at index    : " + index);
//
//             index = value.indexOf(
//                     searchWord,
//                     index + searchWord.length());
//         }
//
//         System.out.println(
//                 "Input String           : " + value);
//
//         System.out.println(
//                 "Word searched          : "
//                         + searchWord);
//
//         System.out.println(
//                 "Total word occurrences : " + count);
//     }
// }

/*
 * ============================================================ PROGRAM 31:
 * REVERSE A STRING USING FOR LOOP
 *
 * DEFINITION:
 *
 * Reversing a String means arranging its characters in the opposite order.
 *
 * Example:
 *
 * Input:
 *
 * selenium
 *
 * Output:
 *
 * muineles
 *
 * APPROACH:
 *
 * 1. Start from the last character. 2. Move backward until index zero. 3. Add
 * each character to another String.
 *
 * This approach is simple for understanding loops and String indexing.
 *
 * ============================================================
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
//                 "Original String       : " + value);
//
//         System.out.println(
//                 "Reversed String       : "
//                         + reversedValue);
//
//         System.out.println(
//                 "Original length       : "
//                         + value.length());
//
//         System.out.println(
//                 "Reversed length       : "
//                         + reversedValue.length());
//     }
// }

/*
 * ============================================================ PROGRAM 32:
 * REVERSE A STRING USING STRINGBUILDER
 *
 * DEFINITION:
 *
 * StringBuilder provides the reverse() method to reverse a sequence of
 * characters.
 *
 * APPROACH:
 *
 * 1. Pass the original String to StringBuilder. 2. Call reverse(). 3. Call
 * toString() to convert the result back to String.
 *
 * This solution is shorter and generally more efficient than repeatedly
 * concatenating immutable Strings.
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value = "selenium";
//
//         StringBuilder builder =
//                 new StringBuilder(value);
//
//         System.out.println(
//                 "Original String          : " + value);
//
//         System.out.println(
//                 "StringBuilder before     : " + builder);
//
//         builder.reverse();
//
//         String reversedValue =
//                 builder.toString();
//
//         System.out.println(
//                 "StringBuilder after      : " + builder);
//
//         System.out.println(
//                 "Reversed String          : "
//                         + reversedValue);
//     }
// }

/*
 * ============================================================ PROGRAM 33: FIND
 * DUPLICATE CHARACTERS
 *
 * DEFINITION:
 *
 * Duplicate characters are characters that occur more than once inside a
 * String.
 *
 * APPROACH:
 *
 * 1. Convert the String into a character array. 2. Select each character using
 * the outer loop. 3. Compare it with the remaining characters using the inner
 * loop. 4. Print the character when a duplicate is found.
 *
 * This is a beginner-level nested-loop solution.
 *
 * More advanced solutions can use HashSet or HashMap.
 *
 * ============================================================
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
//                 "Input String         : " + value);
//
//         System.out.println(
//                 "Duplicate characters :");
//
//         for (int firstIndex = 0;
//              firstIndex < characters.length;
//              firstIndex++) {
//
//             for (int secondIndex =
//                          firstIndex + 1;
//                  secondIndex < characters.length;
//                  secondIndex++) {
//
//                 if (characters[firstIndex]
//                         == characters[secondIndex]) {
//
//                     System.out.println(
//                             "Duplicate found      : "
//                                     + characters[firstIndex]);
//
//                     break;
//                 }
//             }
//         }
//     }
// }

/*
 * ============================================================ PROGRAM 34:
 * COUNT OCCURRENCE OF EVERY CHARACTER
 *
 * DEFINITION:
 *
 * This program counts how many times each character occurs inside a String.
 *
 * APPROACH:
 *
 * 1. Create an integer frequency array. 2. Use the character's numeric value as
 * the array index. 3. Increase the count for every character. 4. Print each
 * character only once.
 *
 * The array size of 256 is suitable for basic ASCII characters.
 *
 * A HashMap is more appropriate for wider Unicode support.
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value = "geeksforgeeks";
//
//         int[] count = new int[256];
//
//         // Counting every character.
//         for (int index = 0;
//              index < value.length();
//              index++) {
//
//             count[value.charAt(index)]++;
//         }
//
//         System.out.println(
//                 "Input String          : " + value);
//
//         System.out.println(
//                 "Character occurrences :");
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
//             // Checking whether the character was printed before.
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
//                         currentCharacter + " : "
//                                 + count[currentCharacter]);
//             }
//         }
//     }
// }

/*
 * ============================================================ PROGRAM 35:
 * lastIndexOf() METHOD
 *
 * DEFINITION:
 *
 * The lastIndexOf() method returns the index position of the last occurrence of
 * a character or String.
 *
 * Syntax:
 *
 * stringVariable.lastIndexOf(searchValue);
 *
 * If the value is not found, lastIndexOf() returns -1.
 *
 * Example:
 *
 * "java.pdf".lastIndexOf('.')
 *
 * Output:
 *
 * 4
 *
 * This method is useful for extracting file extensions.
 *
 * ============================================================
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
//                 "File name             : "
//                         + fileName);
//
//         System.out.println(
//                 "Last dot position     : "
//                         + dotIndex);
//
//         System.out.println(
//                 "Character at position : "
//                         + fileName.charAt(dotIndex));
//     }
// }

/*
 * ============================================================ PROGRAM 36:
 * EXTRACT FILE EXTENSION
 *
 * DEFINITION:
 *
 * A file extension is the part of a file name written after the final dot.
 *
 * Example:
 *
 * java.pdf
 *
 * File extension:
 *
 * pdf
 *
 * APPROACH:
 *
 * 1. Find the final dot using lastIndexOf('.'). 2. Check whether the dot
 * exists. 3. Check whether characters exist after the dot. 4. Extract the text
 * using substring(lastDotIndex + 1).
 *
 * ============================================================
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
//         System.out.println(
//                 "File name             : " + fileName);
//
//         System.out.println(
//                 "Last dot index        : "
//                         + lastDotIndex);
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
//                     "File extension        : "
//                             + extension);
//
//         } else {
//
//             System.out.println(
//                     "File extension        : "
//                             + "No valid extension found");
//         }
//     }
// }

/*
 * ============================================================ PROGRAM 37:
 * isEmpty() METHOD
 *
 * DEFINITION:
 *
 * The isEmpty() method checks whether a String contains zero characters.
 *
 * Syntax:
 *
 * stringVariable.isEmpty();
 *
 * RETURN TYPE:
 *
 * boolean
 *
 * An empty String contains no characters.
 *
 * Example:
 *
 * "".isEmpty()
 *
 * Output:
 *
 * true
 *
 * A String containing a space is not empty because space is also a character.
 *
 * ============================================================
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
//                 "First value             : []");
//
//         System.out.println(
//                 "First value is empty    : "
//                         + first.isEmpty());
//
//         System.out.println(
//                 "Second value            : [ ]");
//
//         System.out.println(
//                 "Second value is empty   : "
//                         + second.isEmpty());
//
//         System.out.println(
//                 "Third value             : [" + third + "]");
//
//         System.out.println(
//                 "Third value is empty    : "
//                         + third.isEmpty());
//     }
// }

/*
 * ============================================================ PROGRAM 38:
 * split() METHOD
 *
 * DEFINITION:
 *
 * The split() method divides a String into multiple parts based on a delimiter.
 *
 * Syntax:
 *
 * stringVariable.split(delimiter);
 *
 * RETURN TYPE:
 *
 * String array
 *
 * Example:
 *
 * "Java,Selenium,Python".split(",")
 *
 * Result:
 *
 * Java Selenium Python
 *
 * The split argument is treated as a regular expression.
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         String value =
//                 "Java,Selenium,Python";
//
//         // Splitting the String using comma.
//         String[] technologies =
//                 value.split(",");
//
//         System.out.println(
//                 "Original String       : " + value);
//
//         System.out.println(
//                 "Delimiter used        : Comma");
//
//         System.out.println(
//                 "Number of values      : "
//                         + technologies.length);
//
//         System.out.println(
//                 "Values after split    :");
//
//         for (String technology
//                 : technologies) {
//
//             System.out.println(
//                     "Technology            : "
//                             + technology);
//         }
//     }
// }

/*
 * ============================================================ PROGRAM 39:
 * toCharArray() METHOD
 *
 * DEFINITION:
 *
 * The toCharArray() method converts a String into an array of characters.
 *
 * Syntax:
 *
 * char[] characters = stringVariable.toCharArray();
 *
 * RETURN TYPE:
 *
 * char array
 *
 * COMMON USES:
 *
 * 1. Processing individual characters. 2. Finding duplicate characters. 3.
 * Reversing a String. 4. Counting vowels and consonants. 5. Sorting characters.
 *
 * ============================================================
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
//                 "Original String       : " + value);
//
//         System.out.println(
//                 "Number of characters  : "
//                         + characters.length);
//
//         System.out.println(
//                 "Individual characters :");
//
//         for (char character
//                 : characters) {
//
//             System.out.println(
//                     "Character             : "
//                             + character);
//         }
//     }
// }

/*
 * ============================================================ PROGRAM 40:
 * STRING, STRINGBUILDER AND STRINGBUFFER
 *
 * DEFINITION:
 *
 * String, StringBuilder and StringBuffer are used to store and work with
 * sequences of characters.
 *
 * STRING:
 *
 * 1. String is immutable. 2. Its content cannot be changed after object
 * creation. 3. A modification creates a new String object. 4. It is suitable
 * when text does not change frequently.
 *
 * STRINGBUILDER:
 *
 * 1. StringBuilder is mutable. 2. Its content can be changed in the same
 * object. 3. It is not synchronized. 4. It is usually faster than StringBuffer.
 * 5. It is suitable for single-threaded applications.
 *
 * STRINGBUFFER:
 *
 * 1. StringBuffer is mutable. 2. Its content can be changed in the same object.
 * 3. It is synchronized and thread-safe. 4. It is generally slower than
 * StringBuilder. 5. It is suitable when multiple threads modify the same text.
 *
 * IMPORTANT DIFFERENCE:
 *
 * String creates a new object when its value is modified.
 *
 * StringBuilder and StringBuffer modify their existing objects.
 *
 * GENERAL USAGE:
 *
 * Use String when the value remains mostly constant.
 *
 * Use StringBuilder when the value changes frequently in a single-threaded
 * application.
 *
 * Use StringBuffer when the value changes frequently and is accessed by
 * multiple threads.
 *
 * ============================================================
 */

// public class Java_05_Strings {
//
//     public static void main(String[] args) {
//
//         // String is immutable.
//         String stringValue = "Java";
//
//         // StringBuilder is mutable and not synchronized.
//         StringBuilder builderValue =
//                 new StringBuilder("Java");
//
//         // StringBuffer is mutable and synchronized.
//         StringBuffer bufferValue =
//                 new StringBuffer("Java");
//
//         System.out.println(
//                 "Initial String value        : "
//                         + stringValue);
//
//         System.out.println(
//                 "Initial StringBuilder value : "
//                         + builderValue);
//
//         System.out.println(
//                 "Initial StringBuffer value  : "
//                         + bufferValue);
//
//         System.out.println();
//
//         System.out.println(
//                 "Adding \" Selenium\" to all values...");
//
//         /*
//          * String is immutable.
//          *
//          * This operation creates a new String and reassigns
//          * the variable.
//          */
//         stringValue =
//                 stringValue + " Selenium";
//
//         // Modifies the existing StringBuilder object.
//         builderValue.append(" Selenium");
//
//         // Modifies the existing StringBuffer object.
//         bufferValue.append(" Selenium");
//
//         System.out.println();
//
//         System.out.println(
//                 "Values after modification:");
//
//         System.out.println(
//                 "Updated String value        : "
//                         + stringValue);
//
//         System.out.println(
//                 "Updated StringBuilder value : "
//                         + builderValue);
//
//         System.out.println(
//                 "Updated StringBuffer value  : "
//                         + bufferValue);
//
//         System.out.println();
//
//         System.out.println(
//                 "Final comparison:");
//
//         System.out.println(
//                 "String is immutable          : Yes");
//
//         System.out.println(
//                 "StringBuilder is mutable     : Yes");
//
//         System.out.println(
//                 "StringBuilder synchronized   : No");
//
//         System.out.println(
//                 "StringBuffer is mutable      : Yes");
//
//         System.out.println(
//                 "StringBuffer synchronized    : Yes");
//
//         System.out.println(
//                 "StringBuffer thread-safe     : Yes");
//     }
// }

/*
 * ============================================================ PRACTICE
 * ASSIGNMENTS
 *
 * 1. Write a Java program to find the length of a String.
 *
 * 2. Write a Java program to get the character available at a specified index.
 *
 * 3. Write a Java program to compare two Strings using equals().
 *
 * 4. Write a Java program to compare two Strings without considering uppercase
 * and lowercase.
 *
 * 5. Write a Java program to concatenate two Strings.
 *
 * 6. Write a Java program to check whether a String contains a specified word.
 *
 * 7. Write a Java program to convert a String to uppercase.
 *
 * 8. Write a Java program to convert a String to lowercase.
 *
 * 9. Write a Java program to remove leading and trailing spaces.
 *
 * 10. Write a Java program to extract a substring.
 *
 * 11. Write a Java program to reverse a String using a loop.
 *
 * 12. Write a Java program to reverse a String using StringBuilder.
 *
 * 13. Write a Java program to count the occurrence of a specified character.
 *
 * 14. Write a Java program to count the occurrence of every character.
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
 * 20. Write a Java program to compare String, StringBuilder and StringBuffer.
 *
 * ============================================================
 */

// "java"
// "111"
// "####"
//// "123JAvaselenium"
//public class Java_05_Strings {
//	public static void main(String[] args) {
//		String myAutomationTool = "Selenium"; // String Variable/literals
//		String str1 = new String(" java selenium");// object
//		System.out.println(myAutomationTool);// Selenium
//		System.out.println(str1);// Selenium
//		System.out.println("Hello Selenium"); // Hello Selenium is a String
//		System.out.println('H');
//		System.out.println("123");
//		System.out.println("123*456 Hello $$$$ Selenium");
//	}
//}
// ========================
//public class Java_05_Strings {
//	public static void main(String[] args) {
//		String a = "java"; // "java"
//		String b = "java";
//		String c = "java1";
//		String d = "JAVA";
//		System.out.println(a == b);
//		System.out.println(a == c);
//		String e = new String("abc");
//		String f = new String("abc");
//		System.out.println(f == e);// false
//		System.out.println("e equals(f) " + e.equals(f));// true
//		System.out.println("a.equalsIgnoreCase(d) " + a.equalsIgnoreCase(d)); // true
//
//	}
//}
// =========================
//// Main difference between .equals() method and == operator is that one is
//// method and other is operator.
//// We can use == operators for reference comparison (address comparison) and
// .equals() method for content comparison.
//// In simple words, == checks if both objects point to the same memory
//// location
//// whereas .equals() evaluates to the comparison of values in the objects
//
// ================================
// A String object is an individual instance of the java.lang.String class.
// All are valid, but have a slight difference. s1 will refer to an interned
// String object.
// This means, that the character sequence "abcde" will be stored at a central
// place, and whenever the same literal "abcde" is used again,
// the JVM will not create a new String object but use the reference of the
// cached String.
//
// String objects: Allow dynamic string construction with methods like
// substring(), concat(), replace(), etc.
// String literals: While convenient, lack direct methods for manipulation;
// operations on literals create new instances.

// Garbage Collection:
// String objects: If no longer referenced, they become eligible for garbage
// collection, allowing memory reclamation.
// String literals: Persist throughout the program's life, which might lead to
// memory retention in some cases.

// Performance Considerations:
// String objects: Allow efficient handling of large strings through methods
// like substring(), avoiding unnecessary memory overhead.
// String literals: Pre-allocated in the pool, improving performance for
// frequently used strings but might cause overhead for less-used ones.
// ======================================
//public class Java_05_Strings {
//	public static void main(String[] args) {
//		System.out.println("Selenium" + "1");// Selenium1
//		System.out.println("Selenium" + 1 + 1);// Selenium11
//		System.out.println(1 + 1 + "Selenium");// 2selenium
//		System.out.println("1" + 1 + "Selenium");// 11selenium
//		System.out.println(1 + 1 + "Selenium" + 1 + 1);// 2selenium11
//		System.out.println(1 + "1" + "Selenium" + "java");// 11seleniumjava
//		System.out.println("Selenium" + (1 + 1));// selenium2
//		System.out.println('A' + 1 + 1);// 67
//		System.out.println(1 + 1 + 'A');// 67
//		System.out.println("Java" + 'A');// JavaA
//
//	}
//}

//// =============================================================

//public class Java_05_Strings {
//	public static void main(String[] args) {
//		String str1 = "abcdfg@gmail.com";
//		String str2 = " Java";
//		System.out.println("Length of string : " + str1.length()); // 8 (finding
//		// length of the String)
//		System.out.println("String contains Yahoo: " + str1.contains("yahoo"));//
//		// false (finding sub string)
//		System.out.println("String contains gmail : " + str1.contains("gmail"));//
//		// true (finding sub string)
//		// java
//		// 0123
//		char result = str1.charAt(4);
//		System.out.println(result); // S
//		str1 = str1.concat(str2);
//		System.out.println(str1);
//
//	}
//}

// ==============================
// Returning Sub Strings
// substring(staring index, ending index)
// it will print starting index to ending index-1

// a b c d f g @ g m a i l.com
// 0 1 2 3 4 5 6 7 8 9 10 11...
//public class Java_05_Strings {
//	public static void main(String[] args) {
//		String str1 = "abcdfg@gmail.com";
//		System.out.println(str1.substring(0, 4)); // gmail
//		System.out.println(str1.substring(0, 8)); // gmail
//		System.out.println(str1.substring(1, 3)); // gmail
//		System.out.println(str1.substring(0)); //
//		System.out.println(str1.substring(9)); // gmail.com
//		System.out.println(str1.substring(0, 24)); // Range [0, 24) out of bounds for length 16
//	}
//}
// =============================================================
//
//public class Java_05_Strings {
//	public static void main(String[] args) {
//		String str1 = "selenium";
//		if (str1 == "selenium") {
//			System.out.println("found"); // false
//		} else {
//			System.out.println("not found"); // false
//		}
//	}
//}

// ===============
//public class Java_05_Strings {
//	public static void main(String[] args) {
//		String str1 = new String("selenium");
//		if (str1 == "selenium") {
//			System.out.println("found"); // false
//		} else {
//			System.out.println("not found"); // false
//		}
//	}
//}
// ==================

//public class Java_05_Strings {
//	public static void main(String[] args) {
//		String str1 = new String("selenium");
//		if (str1.equals("selenium")) {
//			System.out.println("found"); // false
//		} else {
//			System.out.println("not found"); // false
//		}
//	}
//}

// // -----------------------------------------------
//// 6) toUppercase Method (Converts values To Upper case)
//public class Java_05_Strings {
//	public static void main(String[] args) {
//		String str1 = "selenium";
//		String str2 = "SELEnium";
//		String str3 = "SELENIUM";
//		System.out.println(str1.toUpperCase());// String s=str1.toUpperCase()
//		System.out.println(str3.toLowerCase()); // selenium
//
//	}
//}
// ---------------------------------------------

// 8) trim Method (removes spaces from both sides of a String)
//public class Java_05_Strings {
//	public static void main(String[] args) {
//		String str1 = " Selenium java ";
//		String str2 = " SELEnium";
//		String str3 = "SELENIUM ";
//		System.out.println(str1);
//		System.out.println(str1.trim());
//		System.out.println(str2.trim());
//		System.out.println(str3.trim());
//	}
//}

// ---------------------------------------------
// ------------------------------------------------
// 10) endsWith Method (ends with specified suffix)
////
//public class Java_05_Strings {
//	public static void main(String[] args) {
//		String str1 = "Selenium Testing";
//		System.out.println(str1.endsWith("Testing"));// true
//		System.out.println(str1.endsWith("ing"));// true
//		System.out.println(str1.endsWith("Selenium"));// false
//
//	}
//}

// =======================

// =================================
// The StringBuilder Class StringBuilder objects are like String objects,
// except that they can be modified.Internally, these objects are treated
// like variable- length arrays that contain a sequence of characters.
// At any point, the length and content of the sequence can
// be changed through method invocations.
// Strings should always be used unless string builders offer an advantage in
// terms of simpler code (see the sample program at the end of this section) or
// better
// performance. For example, if you need to concatenate a large number of
// strings, appending to a StringBuilder object is more efficient.// public
// ===============================
//
//class Java_05_Strings {
//	public static void main(String[] args) {
//		String s1 = "selenium";// immutable data type
//		s1[0] = "j";
//		s1[3] = "k";
//		System.out.println(s1);
//	}
//}

// ===========
//class Java_05_Strings {
//	public static void main(String[] args) {
//		String s1 = "selenium";// immutable data type
//		s1 = "jelenium";
//		s1 = "Python";
//		System.out.println(s1);
//
//	}
//}
// ======================
//class Java_05_Strings {
//
//	public static void main(String[] args) {
//		StringBuilder s2 = new StringBuilder("python");
//		System.out.println("Hash code of the string s2: " + s2.hashCode());
//
//		s2.append(" selenium");
//		System.out.println("Hash code of the string s2 after append: " + s2.hashCode());
//
//		System.out.println("StringBuilder: " + s2);
//
//		StringBuffer s3 = new StringBuffer("python");
//		System.out.println("Hash code of the string s3: " + s3.hashCode());
//
//		s3.append(" selenium");
//		System.out.println("Hash code of the string s3 after append: " + s3.hashCode());
//		System.out.println("StringBuffer s3: " + s3);
//
//		String s4 = new String("python");
//		System.out.println("Hash code of the string s4: " + s4.hashCode());
//		// s4.append("selenium"); // Not supported
//
//		s4 = s4 + "selenium";
//		System.out.println("String: " + s4);
//		int hashCode = s4.hashCode();
//		System.out.println("Hash code of the string s4 after append: " + s4.hashCode());
//
//	}
//}
// ====================
//class Java_05_Strings {
//
//	public static void main(String[] args) {
//		StringBuilder s2 = new StringBuilder("java selenium classes");
//		System.out.println(s2);// true
//		s2.reverse();
//		System.out.println("StringBuilder: " + s2);
//
//	}
//}

// =================
//class Java_05_Strings {
//
//	public static void main(String[] args) {
//		StringBuilder s2 = new StringBuilder("java selenium is awsome");
//		System.out.println(s2);// true
//		s2.insert(1, "AAAA");// insert and increase the length of string
//		System.out.println("StringBuilder: " + s2);
//
//	}
//}
//// ===================

//class Java_05_Strings {
//	//
//	public static void main(String[] args) {
//		StringBuilder s2 = new StringBuilder("0123456789");
//		System.out.println(s2);// true
//		s2.replace(0, 4, "AAAA");
//		System.out.println("StringBuilder: " + s2);
//		s2.replace(0, 6, "AAAA");
//		// s2.replace(6, 7, "A");
//
//		System.out.println("StringBuilder: " + s2);
//		s2.replace(6, 7, "X");
//
//		System.out.println("StringBuilder: " + s2);
//
//	}
//}
// =======================
//class Java_05_Strings {
//	//
//	public static void main(String[] args) {
//		String s2 = new String("java selenium is awsome");
//		int count = 0;
//		for (int i = 0; i < s2.length(); i++) {
//			if (s2.charAt(i) == 'a') // if('j'=="java"
//				count++;
//		}
//		System.out.println(count);// true
//
//	}
//}
// ========================
//class Java_05_Strings {
//	public static void main(String[] args) {
//		String s2 = new String("java selenium is awsome");
//		String s = s2.replaceAll(" ", "#");
//		System.out.println(s);// true
//
//	}
//}
// =================
//class Java_05_Strings {
//	public static void main(String[] args) {
//		int number = 452;
//		String strNumber = String.valueOf(number);// "452"
//		System.out.println(strNumber);// true
//
//		int number1 = 42;
//		String strNumber1 = "" + number;
//		System.out.println(strNumber1);// true
//
//		int number2 = 42;
//		String strNumber2 = Integer.toString(number);// "42"
//		System.out.println(strNumber2);// true
//
//	}
//}
//===============================

// public class SEL_01_BrowserOperation {
// public static void main(String[] args) throws InterruptedException {
//
// String s = "hello hello world hello";
// int index = 0;
// String search = "hello";
// index = s.indexOf(search);
// int count = 0;
// System.out.println(index);
// while (index != -1) {
// index = s.indexOf(search, index + 1);
// count++;
//
// }
// System.out.println(count);
//
// }
// }
// =================================
// if you change string a lot (add, remove, change, replace characters)
// because it's more efficient. If you do simply operation you should use
// string.
//
// The problem with string is that it's immutable, so operatrion
//
// string text = myStringVariable + "new string"
// causes that the new instance of the text variable will be created. If you do
// many operation on string class then you will have many instances of string
// objects.

// If a string is going to remain constant throughout the program, then use
// String class object because a String object is immutable.
// If a string can change (example: lots of logic and operations in the
// construction of the string) and will only be accessed from a single thread,
// using a StringBuilder is good enough.
// If a string can change, and will be accessed from multiple threads, use a
// StringBuffer because StringBuffer is synchronous so you have thread-safety.

// =========================
// Assignements
//1)Write a Java program to get the character at the given index
// within the String. 2.Write a Java program to get the character ( at the given
// index within the String. 3) Write a java program to count a character of a
// String. 4)Write a java program to compare two strings . 5) Write a Java
// program to concatenate a given string to the end of another string. 6) Write
// a Java program to test if a given string contains the specified sequence of
// char values. 7) Write a java program to get the length of a given string.
// 8)Write a Java program to convert all the characters in a string to
// lowercase. 9) Write a Java program to convert all the characters in a string
// to uppercase 10) Write a program to reverse a string

// public class O5JavaStrings {
// public static void main(String args[]) {
//
// String str = "javaprogram";
// int cnt = 0;
// char[] inp = str.toCharArray();
// System.out.println("Duplicate Characters are:");
// for (int i = 0; i < str.length(); i++) {
// for (int j = i + 1; j < str.length(); j++) {
// if (inp[i] == inp[j]) {
// System.out.println(inp[j]);
// cnt++;
// break;
// }
// }
// }
// }
// }

// class NoOfOccurenceOfCharacters {
// static final int MAX_CHAR = 256;
//
// static void getOccuringChar(String str) {
// // Create an array of size 256 i.e. ASCII_SIZE
// int count[] = new int[MAX_CHAR];
//
// int len = str.length();
//
// // Initialize count array index
// for (int i = 0; i < len; i++)
// count[str.charAt(i)]++;
//
// // Create an array of given String size
// char ch[] = new char[str.length()];
// for (int i = 0; i < len; i++) {
// ch[i] = str.charAt(i);
// int find = 0;
// for (int j = 0; j <= i; j++) {
//
// // If any matches found
// if (str.charAt(i) == ch[j])
// find++;
// }
//
// if (find == 1)
// System.out.println("Number of Occurrence of " + str.charAt(i) + " is:" +
// count[str.charAt(i)]);
// }
// }
//
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// String str = "geeksforgeeks";
// getOccuringChar(str);
// }
// }

// java.pdf
//
// substring(index of last .5,lenght of string)
