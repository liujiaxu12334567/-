package com.project;

import java.util.Arrays;
import java.util.Comparator;

public class SongSortUtils {
    public static void insertionSort(Song[] arr, Comparator<Song> cmp) {
        System.out.println("[直接插入排序] 每一趟结果：");
        for (int i = 1; i < arr.length; i++) {
            Song key = arr[i];
            int j = i - 1;
            while (j >= 0 && cmp.compare(arr[j], key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
            printPass(arr, i);
        }
    }

    public static void bubbleSort(Song[] arr, Comparator<Song> cmp) {
        System.out.println("[冒泡排序] 每一趟结果：");
        boolean swapped;
        for (int i = 0; i < arr.length - 1; i++) {
            swapped = false;
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (cmp.compare(arr[j], arr[j + 1]) > 0) {
                    Song tmp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tmp;
                    swapped = true;
                }
            }
            printPass(arr, i + 1);
            if (!swapped) break;
        }
    }

    private static void printPass(Song[] arr, int pass) {
        System.out.print("第" + pass + "趟：");
        System.out.println(Arrays.toString(Arrays.stream(arr)
                .map(s -> s == null ? "null" : String.valueOf(s.getId()))
                .toArray()));
    }
}
