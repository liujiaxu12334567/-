    package com.project;

    import java.util.Arrays;
    import java.util.Comparator;

    public class BookSortUtils {
        // 快速排序
        public static void quickSort(Book[] arr, Comparator<Book> cmp) {
            System.out.println("[快速排序] 每一趟结果：");
            quickSortHelper(arr, 0, arr.length - 1, cmp, 0);
        }

        private static int quickSortHelper(Book[] arr, int low, int high, Comparator<Book> cmp, int pass) {
            if (low < high) {
                int pi = partition(arr, low, high, cmp);
                pass++;
                printPass(arr, pass);
                pass = quickSortHelper(arr, low, pi - 1, cmp, pass);
                pass = quickSortHelper(arr, pi + 1, high, cmp, pass);
            }
            return pass;
        }

        private static int partition(Book[] arr, int low, int high, Comparator<Book> cmp) {
            Book pivot = arr[high];
            int i = low - 1;
            for (int j = low; j < high; j++) {
                if (cmp.compare(arr[j], pivot) <= 0) {
                    i++;
                    Book temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
            Book temp = arr[i + 1];
            arr[i + 1] = arr[high];
            arr[high] = temp;
            return i + 1;
        }

        // 堆排序
        public static void heapSort(Book[] arr, Comparator<Book> cmp) {
            System.out.println("[堆排序] 每一趟结果：");
            int n = arr.length;

            // 建堆
            for (int i = n / 2 - 1; i >= 0; i--) {
                heapify(arr, n, i, cmp);
            }

            // 一个个从堆顶取出元素
            for (int i = n - 1; i > 0; i--) {
                Book temp = arr[0];
                arr[0] = arr[i];
                arr[i] = temp;
                heapify(arr, i, 0, cmp);
                printPass(arr, n - i);
            }
        }

        private static void heapify(Book[] arr, int n, int i, Comparator<Book> cmp) {
            int largest = i;
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < n && cmp.compare(arr[left], arr[largest]) > 0) {
                largest = left;
            }

            if (right < n && cmp.compare(arr[right], arr[largest]) > 0) {
                largest = right;
            }

            if (largest != i) {
                Book swap = arr[i];
                arr[i] = arr[largest];
                arr[largest] = swap;
                heapify(arr, n, largest, cmp);
            }
        }

        private static void printPass(Book[] arr, int pass) {
            System.out.print("第" + pass + "趟：");
            System.out.println(Arrays.toString(Arrays.stream(arr)
                    .map(b -> b == null ? "null" : String.valueOf(b.getIsbn()))
                    .toArray()));
        }
    }
