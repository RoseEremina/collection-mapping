package com.eremin;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Integer[] numbers = {1, 2, 3, 4};
        String[] words = {"java", "hello", "world"};

        Integer[] squared = arrayMapping(numbers, o -> o * o);
        String[] upperWords = arrayMapping(words, o ->  o.toUpperCase());

        System.out.println(Arrays.toString(squared));
        System.out.println(Arrays.toString(upperWords));
    }

    public static <T> T[] arrayMapping(T[] array, Function<T> function) {
        T[] result = (T[]) Array.newInstance(array.getClass().getComponentType(), array.length);

        for (int i = 0; i < array.length; i++) {
            result[i] = function.apply(array[i]);
        }

        return result;
    }
}
