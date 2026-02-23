package academy.tochkavhoda.introduction;

public class ZeroSteps2 {
    
    public int sumSquares (int count) {
        int summ = 0;
        for (int i = 1; i <= count; i++) {
            summ += i * i;
        }
        return summ;
    }

    public int sumOdds (int count) {
        int summ = 0;
        for (int i = 1; i <= count; i++) {
            if (i % 2 == 1) {
                summ += i;
            }
        }
        return summ;
    }

    public double sumInverses (int count) {
        double summ = 0;
        for (int i = 1; i <= count; i++) {
                summ += 1.0 / i;
        }
        return summ;
    }

    public long factorial (int count) {
        long result = 1;
        for (int i = 1; i <= count; i++) {
            result *= i;
        }
        return result;
    }

    public int prodDigits (int value) {
        int i = 1;
        while (value > 0) {
            i = i * (value % 10);
            value /= 10;
        }
        return i;
    }

    public int fibonacci (int number) {
        if (number == 0) return 0;
        if (number == 1) return 1;

        int number1 = 0;
        int number2 = 1;
        for (int i = 2; i <= number; i++) {
            int number3 = number1 + number2;
            number1 = number2;
            number2 = number3;
        }
        return number2;
    }

    public long sum2Powers (int max) {
        long summ = 0;
        long result = 1;
        for (int i = 0; i <= max; i++){
            summ += result;
            result *= 2;
        }
        return summ;
    }

    public int sumSquaresWithBarrier (int count, int barrier) {
        int summ = 0;
        for (int i = 1; i <= count; i++) {
            summ += i * i;
            if (summ >= barrier) {
                break;
            }
        }
        return summ;
    }

    public int sumPairProd (int count1, int count2) {
        int summ = 0;
        for (int i = 1; i >= 1 && i <= count1; i++) {
            for (int j = 1; j >= 1 && j <= count2; j++) {
                summ += i * j;
            }
        }
        return summ;
    }

    public int sumPairProdWithBarrier (int count1, int count2, int barrier) {
        int summ = 0;
        for (int i = 1; i >= 1 && i <= count1; i++) {
            for (int j = 1; j >= 1 && j <= count2; j++) {
                int summ1 = i * j;
                if (summ1 < barrier) {
                summ += summ1;
            }
            }
        }
        return summ;
    }

    public double sumInversePairProd (int count1, int count2) {
        double summ = 0;
        for (int i = 1; i >= 1 && i <= count1; i++) {
            for (int j = 1; j >= 1 && j <= count2; j++) {
                summ += 1.0 / (i * j);
            }
            }
        return summ;
    }

    public int sumTripleProd (int count1, int count2, int count3) {
        int summ = 0;
        for (int i = 1; i >= 1 && i <= count1; i++) {
            for (int j = 1; j >= 1 && j <= count2; j++) {
                for (int k = 1; k >= 1 && k <= count3; k++) {
                    summ += i*j*k;
                }
            }
        }
        return summ;
    }

    public double calculateE () {
        double e = 1.0;
        double x = 1.0;
        int y = 1;
        while (true) {
            x /= y;
            if (x < 1E-6) {
                break;
            }
            e += x;
            y++;
        }
        return e;
    }

    public double calculatePi () {
        double sum = 0;
        int i = 0;
        while (true) {
            double x = 1.0 / (2 * i + 1);
            if (x < 1E-8) {
                break;
            }
            if (i % 2 == 0) {
                sum += x;
            } else {
                sum -= x;
            }
            i++;
        }
        return 4 * sum;

    }

    public double calculateCircleSquare (double lenght, int count) {
        int k = 0;
        double X = lenght / 2;
        double Y = lenght / 2;
        double r = lenght / 2;
        for (int i = 0; i < count; i++) {
            double x = Math.random() * lenght;
            double y = Math.random() * lenght;
            double result = Math.sqrt((x - X) * (x - X) + (y - Y) * (y - Y));
            if (result <= r) {
                k++;
            }
        }
        return lenght * lenght * k / (double) count;
    }   
}   