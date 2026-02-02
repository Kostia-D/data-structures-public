package com.denysov.datastructures;

import java.util.Arrays;

public class SystemArraycopy {
    public static void main(String[] args) {
        Object[] array = {1, 2, 3, null, null};
//        {1, x, 2, 3, null}

        int index = 1;
        int size = 3;
        System.out.println(Arrays.toString(array));

        System.arraycopy(array, index, array, index + 1, size - index); // (с какого массива, с какой позиции, куда, с какой позиции, количество элементов)
        System.out.println(Arrays.toString(array));
    }
}
