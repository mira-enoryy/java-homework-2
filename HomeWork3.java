package kz.kaznu.mira.hw2;

public class HomeWork3 {
    public static void main(String[] args) {
        int [][] sum = {{3, 5, 8}, {6, -9, 2}, {3, -19, 5}};
        sumOfPositiveElement(sum);

        printSquare(4);

        int [][] array = {{3, 4, 6}, {2, 7, 6}, {5, 9 ,12}};
        diagonalOfNulls(array);

        int [][] array1 = {{2, 8, 5}, {3, 11, 0}};
        findMax(array1);

        int [][] array2 = {{1,2}, {3,4}};
        sumOfLine(array2);
    }

    /* Реализовать метод sumOfPositiveElements(..), принимающий в качестве аргумента целочисленный двумерный
    массив, метод должен посчитать и вернуть сумму всех элементов массива, которые больше 0; */
    public static void sumOfPositiveElement(int [][] sum) {
        int res = 0;
        for (int i = 0; i < sum.length; i++){
            for (int j = 0; j < sum[i].length; j++){
                if (sum [i][j] > 0){
                   res += sum[i][j];
                }
            }
        }
        System.out.println(res);
        System.out.println();
    }

    /* Реализовать метод, который принимает в качестве аргумента int size и печатает в консоль квадрат из
    символов * со сторонами соответствующей длины; */
    public static void printSquare(int size) {

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print("* ");

            }
            System.out.println();
        }
        if (size <= 0) {
            System.out.println("false");;
        }
        System.out.println();
    }

    /* Реализовать метод, принимающий в качестве аргумента квадратный двумерный целочисленный массив, и
    зануляющий его диагональные элементы (можете выбрать любую из диагоналей, или занулить обе).
    Проверять количество строк и столбцов не требуется, условие “квадратности” нужно чтобы упростить вам
    работу с диагоналями; */                                                 //j
    public static void diagonalOfNulls(int [][] array) {                    //i[][][]
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++){
                //array[i][i] = 0;
                //System.out.println(array[i][j] + " ");
                if (i==j){
                    array[i][j] = 0;
                }
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }




    /* Реализовать метод findMax(int[][] array) который должен найти и вернуть максимальный элемент массива; */
    public static void findMax(int[][] array1) {
        int n = array1[0][0];
        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array1[i].length; j++){
                if (array1[i][j] > n){
                    n = array1[i][j];
                }
            }
        }
        System.out.println(n);
        System.out.println();
    }

    /* Реализуйте метод, который считает сумму элементов второй строки или столбца двумерного массива (по
    вашему выбору), если второй строки/столбца не существует, то в качестве результата необходимо вернуть -1 */
    public static void sumOfLine(int[][] array2) {
        if (array2.length < 2){
            System.out.println(-1);
        }
        int sum = 0;
        for (int j = 0; j < array2[1].length; j++) {
            sum += array2[1][j];
        }

        System.out.println(sum);
    }

}
