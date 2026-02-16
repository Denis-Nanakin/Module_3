package academy.tochkavhoda.introduction;

public class ZeroSteps1 {
    
    public int sum (int x, int y) {
        return x + y;
    }

    public int mul (int x, int y) {
        return x * y;
    }

    public int div (int x, int y) {
        return x / y;
    }

    public int mod (int x, int y) {
        return x % y;
    }

    public boolean isEqual (int x, int y) {
        return x == y;
    }

    public boolean isGreater (int x, int y) {
        return x > y;
    }

    public double calculateTriangleSquare (int side1, int side2) {
        return (side1*side2)/2.0;
    }

    public double calculateTrianglePerimeter (int side1, int side2) {
        double side3 = Math.sqrt(side1*side1 + side2*side2);
        return side1 + side2 + side3;
    }

    public int reverseNumber (int number) {
        int number1 = number / 100;
        int number2 = (number / 10) % 10;
        int number3 = number % 10;
        return number3 * 100 + number2 * 10 + number1;
    }

    public long calculate15Degree (int number) {
        long number1 = number * number; 
        long number2 = number1 * number; 
        long number3 = number2 * number2; 
        long number4 = number3 * number3; 
        long number5 = number4 * number2;
        return number5;
    }

    public boolean isInsideRect (int xLeft, int yTop, int xRight, int yBottom, int x, int y) {
        return (((x >= xLeft) && (x <= xRight)) && ((y >= yTop) && (y <= yBottom)));
    }

    public double sqrtAbs (int number) {
        return Math.sqrt(Math.abs(number));
    }

    public boolean isTriangleExist (int side1, int side2, int side3) {
        return ((side1 + side2) > side3) && ((side1 + side3) > side2) && ((side2 + side3) > side1);
    }

    public int getDigitsProduction (int number) {
        int number1 = number / 1000;
        int number2 = (number / 100) % 10;
        int number3 = (number / 10) % 10;
        int number4 = number % 10;
        int result = number1*number2*number3*number4;
        return result;
    }

    public boolean isCircleInsideSquare (int radius, int side) {
        return radius*2 < side;
    }

    public char getCharByCode (short code) {
        return (char) code;
    }

    public short getCodeByChar (char character) {
        return (short) character;
    }

    public char getCharByCodeAndOffset (char ch, short offset) {
        return (char) (ch+offset);
    }

    public boolean isGreaterOrEqual (char ch1, char ch2) {
        return ch1 >= ch2;
    }

    public char getAverageChar (char ch1, char ch2) {
        int ch3 = (ch1 + ch2) / 2;
        return (char) ch3;
    }
   }
