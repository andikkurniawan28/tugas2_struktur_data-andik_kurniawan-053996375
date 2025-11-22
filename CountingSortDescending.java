public class CountingSortDescending {
    public static void main(String[] args) {
        int[] data = {45, 12, 78, 35, 90, 15, 62, 30};

        System.out.println("Data sebelum diurutkan:");
        printArray(data);

        int[] sortedData = countingSort(data);

        System.out.println("Data setelah diurutkan (Descending):");
        printArray(sortedData);
    }

    public static int[] countingSort(int[] arr) {
        int max = arr[0];
        for (int value : arr) {
            if (value > max)
                max = value;
        }

        int[] count = new int[max + 1];

        for (int value : arr) {
            count[value]++;
        }

        int[] hasil = new int[arr.length];
        int index = 0;

        for (int i = max; i >= 0; i--) {
            while (count[i] > 0) {
                hasil[index] = i;
                index++;
                count[i]--;
            }
        }

        return hasil;
    }

    public static void printArray(int[] arr) {
        for (int value : arr)
            System.out.print(value + " ");
        System.out.println();
    }
}
