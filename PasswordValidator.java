public class PasswordValidator {

    public static void validatePassword(String password) {
        System.out.println("1. A password must have at least ten characters.");
        System.out.println("2. A password consists of only letters and digits.");
        System.out.println("3. A password must contain at least two digits");

        boolean isValid = true;

        if (password.length() < 10) {
            isValid = false;
        }

        int digitCount = 0;
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (Character.isDigit(ch)) {
                digitCount++;
            } else if (!Character.isLetter(ch)) {
                isValid = false;
            }
        }

        if (digitCount < 2) {
            isValid = false;
        }

        System.out.println("Input a password (You are agreeing to the above Terms and Conditions.): " + password);
        System.out.println("Password is valid: " + password + " -> " + isValid);
    }

    public static void main(String[] args) {
        validatePassword("abcd1234ef");
    }
}