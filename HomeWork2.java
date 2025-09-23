package kz.kaznu.mira.hw2;

// Версия для проверки и изменений

public class HomeWork2 {
    public static void main(String[] args) {
    printStringXTimes(10, "aaaaaa");

    int[] array1 = {6, 9, 3, 5, 8};
    numberGreaterThanFive(array1);

    int[] array2 = {0, 0, 0, 0, 0};
    fillFullArray(5, array2);

    int[] array3 = {3, 9, 6, 8, 2};
    arrPlusNum(4, array3);

    int[] array4 = {3, 8, 4, 7, 2, 3};
    greaterSumOfArray(array4);
    }

    /* Реализуйте метод, принимающий в качестве аргументов целое число и строку,
    и печатающий в консоль строку указанное количество раз */
    public static void printStringXTimes(int x, String str) {
        for (int i = 0; i < x; i++){  //for (инициалилзация; условие работы; шаг)
            System.out.println(str);
        }
    }

    /* - Реализуйте метод, принимающий в качестве аргумента целочисленный массив,
    суммирующий все элементы, значение которых больше 5,
    и печатающий полученную сумму в консоль. */
    public static void numberGreaterThanFive(int[] array1) {
        int summ = 0;
        for (int i = 0; i < array1.length; i++) {
            if (array1[i] > 5) {
                summ += array1[i];
                    }
                }
        System.out.println(summ);

    }

    /* - Реализуйте метод, принимающий в качестве аргументов целое число и
    ссылку на целочисленный массив, метод должен заполниться каждую ячейку
    массива указанным числом. */
    public static void fillFullArray(int a, int[] array2) {
        for (int i = 0; i < array2.length; i++){
            array2[i] += a;

        }

    }

    /* - Реализуйте метод, принимающий в качестве аргументов целое число и
    ссылку на целочисленный массив, увеличивающий каждый элемент которого на указанное число. */
    public static void arrPlusNum(int n, int[] array3) {
        for (int i = 0; i < array3.length; i ++){
            array3[i] += n;
            System.out.println(" " + array3[i] + " ");
        }

    }

    /* - Реализуйте метод, принимающий в качестве аргумента целочисленный массив,
 и печатающий в консоль сумма элементов какой из половин массива больше. */
    public static void greaterSumOfArray(int [] array4) {
        int mid = array4.length / 2;
        int left = 0;
        int right = 0;

        for (int i = 0; i < mid; i++){
            left += array4[i];
        }
        System.out.println("Сумма левой части массива = " + left);

        for (int i = mid; i < array4.length; i++){
            right += array4[i];
        }
        System.out.println("Сумма правой части массива = " + right);

        if(left > right) {
            System.out.println(left + ">" + right);
        }
        else {
            System.out.println(left + "<" + right);
        }

    }

}
