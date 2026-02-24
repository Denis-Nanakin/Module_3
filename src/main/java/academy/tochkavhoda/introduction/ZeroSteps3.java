package academy.tochkavhoda.introduction;

public class ZeroSteps3 {
    
    public int sum (int[] array) {
        int summ = 0;
        for (int i = 0; i < array.length; i++){
            summ += array[i];
        }
        if (array.length == 0) {
            return 0;
        }
        return summ;
    }

    public int mul (int[] array) {
        int result = 1;
        for (int i = 0; i < array.length; i++){
            result *= array[i];
        }
        if (array.length == 0) {
            return 0;
        }
        return result;
    }

    public int min (int[] array) {

        int min = 0;
        for (int i = 0; i < array.length; i++){
            if (array[i] < min) {
                min = array[i];
            }
        }
        if (array.length == 0) {
            return Integer.MAX_VALUE;
        }
        return min;
    }

    public int max (int[] array) {

        int max = -1;
        for (int i = 0; i < array.length; i++){
            if (array[i] > max) {
                max = array[i];
            }
        }
        if (array.length == 0) {
            return Integer.MIN_VALUE;
        }
        return max;
    }

    public double average (int[] array) {

        double srz = 0.0;
        for (int i = 0; i < array.length; i++){
            srz += array[i];
        }
        if (array.length == 0) {
            return 0;
        }
        return srz / array.length;
    }

    public boolean isSortedDescendant (int[] array) {

        if (array.length == 0) {
            return true;
        }
        for (int i = 0; i < array.length - 1; i++){
            if (array[i] <= array[i + 1]){
                return false;
            };
        }
        return true;
    }

    public void cube (int[] array) {

        for (int i = 0; i < array.length; i++){
            array[i] = array[i] * array[i] * array[i];
        }
    }

    public boolean find (int[] array, int value) {

        for (int i = 0; i < array.length; i++){
            if (array[i] == value){
                return true;
            };
        }
        return false;
    }

    public void reverse (int[] array) {

        int n = array.length;
        for (int i = 0; i < array.length / 2; i++){
            int n1 = array[i];
            array[i] = array[n-1];
            array[n-1] = n1;
            n--;
        }
    }

    public boolean isPalindrome (int[] array) {

        int n = array.length;
        if (array.length == 0){
            return true;
        }
        for (int i = 0; i < array.length / 2; i++){
            if (array[i] != array[n-1]){
                return false;
            };
            n--;
        }
        return true;
    }

    public void replaceBySquare (int[] array) {

        for (int i = 0; i < array.length; i++){
            if (array[i] == 0){
                break;
            }
            array[i] *= array[i];
        }
    }

    public int mulNonZero (int[] array) {

        int summ = 1;
        if (array.length == 0){
            return 0;
        }
        for (int i = 0; i < array.length; i++){
            if (array[i] != 0){
                summ *= array[i];
            }
        }
        return summ;
    }

    public boolean allPositive (int[] array) {

        if (array.length == 0){
            return false;
        }
        for (int i = 0; i < array.length; i++){
            if (array[i] <= 0){
                return false;
            }
        }
        return true;
    }

    public boolean allEqual (int[] array) {

        boolean isAqual = true;
        if (array.length == 0){
            return true;
        }
        for (int i = 0; i < array.length - 1; i++){
            if (array[i] != array[i + 1]){
                isAqual = false;
            }
        }
        return isAqual;
    }

    public int greaterThanNeighbours (int[] array) {

        int x = -1;
        for (int i = 1; i < array.length - 1; i++){
            if (array[i] > array[i + 1] && array[i] > array[i - 1]){
                x = i;
            }
        }
        return x;
    }

    public boolean neighboursAverage (double[] array) {

        for (int i = 1; i < array.length - 1; i++){
            if (array[i] == (array[i + 1] + array[i - 1]) / 2 ){
                return true;
            }
        }
        return false;
    }

    public int sumBetween2Zeros (int[] array) {

        int summ = 0;
        for (int i = 0; i < array.length; i++){
            if (array[i] == 0){
                i++;
                for (int y = i; y < array.length; y++){
                    if (array[y] == 0){
                        break;
                    } else {
                        summ += array[y];
                    }
                }
                break;
            }
        }
        return summ;
    }

    public int sameAtPosition (int[] array1, int[] array2) {

        int x = 0;
        int n = 0;
        if (array1.length < array2.length) {
            n = array1.length;
        } else {
            n = array2.length;
        }
        for (int i = 0; i < n; i++){
            if (array1[i] == array2[i]){
                x++;
            }
        }
        return x;
    }

    public boolean bothZeroAtPosition (int[] array1, int[] array2) {

        int n = 0;
        if (array1.length < array2.length) {
            n = array1.length;
        } else {
            n = array2.length;
        }
        for (int i = 0; i < n; i++){
            if (array1[i] == 0 && array2[i] == 0){
                return true;
            }
        }
        return false;
    }

    public void accumulatedSum (int[] array) {

        int summ = 0;
        for (int i = 0; i < array.length; i++){
            summ += array[i];
            array[i] = summ;
        }
    }

    public int[] mergeArrays (int[] array1, int[] array2) {

        int i = 0;
        int j = 0;
        int k = 0;
        int result[] = new int [array1.length + array2.length];
        while (i < array1.length && j < array2.length) {
            if (array1[i] < array2[j]) {
                result[k] = array1[i];
                i++;
            } else {
                result[k] = array2[j];
                j++;
            }
            k++;
        }
        while (i < array1.length) {
            result [k] = array1[i];
            i++;
            k++;
        }
        while (j < array2.length) {
            result [k] = array2[j];
            j++;
            k++;
        }
        return result;
    }

    public int insideCircle (int[] x, int[] y, int radius) {

        int count = 0;
        for (int i = 0; i < x.length; i++){
            if (Math.sqrt(x[i] * x[i] + y[i] * y[i]) <= radius) {
                count++;        
            }
        }
        return count;
    }

    public double scalarProduct (double[] array1, double[] array2) {

        double summ = 0;
        int n = 0;
        for (int i = 0; i < array1.length; i++){
            for (int j = n; j < array2.length;) {
                summ += array1[i] * array2[j];
                n++;
                break;        
            }
        }
        return summ;
    }
}
