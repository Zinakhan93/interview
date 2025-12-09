package org.example;

import org.w3c.dom.css.Counter;

import java.util.Arrays;
import java.util.stream.Collectors;

/**Билет №11
 * Дан массив строк.
 * Необходимо удалить из него все дубли, оставшиеся строки объединить в одну в порядке следования в массиве.
*/

public class Main {
    public static void main(String[] args) {
        String[] test = {"молоко", "хлеб", "молоко", "масло", "масло", "картошка"};
        System.out.println(Arrays.toString(test));

        String result = Arrays.stream(test)
                .distinct()
                .collect(Collectors.joining(","));
        System.out.println(result);


    }
}











