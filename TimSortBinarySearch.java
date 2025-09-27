import java.util.*;

public class TimSortBinarySearch
{

    private static final int MIN_RUN = 4;

    public static void insertionSort(int[] arr, int left, int right)
    {
        for (int i = left + 1; i <= right; i++)
        {
            int temp = arr[i];
            int j = i - 1;
            while (j >= left && arr[j] > temp)
            {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = temp;
        }
        System.out.println("Insertion Sorted Run: " + Arrays.toString(Arrays.copyOfRange(arr, left, right + 1)));
    }

    public static void merge(int[] arr, int l, int m, int r)
    {
        int len1 = m - l + 1, len2 = r - m;
        int[] left = new int[len1];
        int[] right = new int[len2];

        System.arraycopy(arr, l, left, 0, len1);
        System.arraycopy(arr, m + 1, right, 0, len2);

        int i = 0, j = 0, k = l;
        while (i < len1 && j < len2)
        {
            if (left[i] <= right[j])
            {
                arr[k++] = left[i++];
            } else
            {
                arr[k++] = right[j++];
            }
        }
        while (i < len1) arr[k++] = left[i++];
        while (j < len2) arr[k++] = right[j++];

        System.out.println("Merged: " + Arrays.toString(Arrays.copyOfRange(arr, l, r + 1)));
    }


    public static void timSort(int[] arr)
    {
        int n = arr.length;

        for (int i = 0; i < n; i += MIN_RUN)
        {
            int right = Math.min((i + MIN_RUN - 1), (n - 1));
            insertionSort(arr, i, right);
        }


        for (int size = MIN_RUN; size < n; size = 2 * size)
        {
            for (int left = 0; left < n; left += 2 * size)
            {
                int mid = Math.min((left + size - 1), (n - 1));
                int right = Math.min((left + 2 * size - 1), (n - 1));

                if (mid < right)
                {
                    merge(arr, left, mid, right);
                }
            }
        }
    }


    public static int binarySearch(int[] arr, int target)
    {
        int low = 0, high = arr.length - 1;
        while (low <= high)
        {
            int mid = low + (high - low) / 2;
            System.out.println("low=" + low + ", mid=" + mid + ", high=" + high);

            if (arr[mid] == target)
            {
                return mid;
            } else if (arr[mid] < target)
            {
                low = mid + 1;
            } else
            {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter numbers separated by space:");
        String[] input = sc.nextLine().trim().split(" ");
        int[] arr = new int[input.length];

        for (int i = 0; i < input.length; i++)
        {
            arr[i] = Integer.parseInt(input[i]);
        }

        System.out.println("Original Array: " + Arrays.toString(arr));

        timSort(arr);
        System.out.println("Final Sorted Array: " + Arrays.toString(arr));

        System.out.print("Enter target to search: ");
        int target = sc.nextInt();

        int index = binarySearch(arr, target);
        if (index != -1)
            System.out.println("Target " + target + " found at index " + index);
        else
            System.out.println("Target not found.");
    }
}