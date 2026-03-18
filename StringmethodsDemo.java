class StringmethodsDemo
{
    public static void main(String args[])
    {
        String str1 = "Java Programming";
        String str2 = "java programming";
        String str3 = " Python ";
        String str4 = " Data Science ";
        System.out.println("length of string 1 : " + str1.length());
        System.out.println("char at index 5 of string 1 : " + str1.charAt(5));
        System.out.println("String 1 in uppercase : " + str1.toUpperCase());
        System.out.println("String 2 in lowercase : " + str2.toLowerCase());
        System.out.println("Concatenation of String 1 and String 3 : " + str1.concat(str3));
        System.out.println("Trimmed String 3 : " + str3.trim());
        System.out.println("Substring of String 1 from index 5 to 15 : " + str1.substring(5,15));
        System.out.println(" String 2 contains java : " + str2.contains("java"));
        System.out.println(" Index of 'a' in String 1: " + str1.indexOf('a'));
        System.out.println(" Replace 'a' with 'o' in string 1 : " + str1.replace('a','o'));
        System.out.println(" Comapre String 1 and String 2 : " + str1.equals(str2));
        System.out.println(" Comapre String 1 and String 2 ignoring case : " + str1.equalsIgnoreCase(str2));
        System.out.println(" String 2 compare to String 4 : " + str2.compareTo(str4));
    }
}