import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class quick_sort {

    // Método QuickSort
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int p = partition(arr, low, high);
            quickSort(arr, low, p - 1);
            quickSort(arr, p + 1, high);
        }
    }

    // Método partition
    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
            public static void main(String[] args) {
        try {
            // Leer números desde entrada.txt
            Scanner sc = new Scanner(new File("entrada.txt"));
            ArrayList<Integer> lista = new ArrayList<>();

            while (sc.hasNextInt()) {
                lista.add(sc.nextInt());
            }
            sc.close();

            // Pasar ArrayList a arreglo
            int[] numeros = new int[lista.size()];
            for (int i = 0; i < lista.size(); i++) {
                numeros[i] = lista.get(i);
            }

    }
