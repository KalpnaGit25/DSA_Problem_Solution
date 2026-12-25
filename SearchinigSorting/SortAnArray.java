
class Solution {
    public int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length - 1);
        return nums;
    }

    void mergeSort(int[] arr, int low, int high) {
        if (low >= high) return;

        int mid = low + (high - low) / 2;

        mergeSort(arr, low, mid);
        mergeSort(arr, mid + 1, high);

        merge(arr, low, mid, high);
    }

    void merge(int[] arr, int low, int mid, int high) {
        int[] temp = new int[high - low + 1];

        int i = low, j = mid + 1, k = 0;

        while (i <= mid && j <= high) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        while (j <= high) {
            temp[k++] = arr[j++];
        }

        for (int x = 0; x < temp.length; x++) {
            arr[low + x] = temp[x];
        }
    }
}


### 912. Sort an Array (Medium)

**Approach:** Merge Sort

- Divide the array into two halves.
- Recursively sort both halves.
- Merge the sorted halves.
- Continue until the entire array is sorted.

**Key Concepts:**
- Divide and Conquer
- Recursion
- Two Pointers
- Merging Sorted Arrays

**Complexity:**
- Time: O(n log n)
- Space: O(n) auxiliary space
- Recursion Stack: O(log n)

**Important:** Merge Sort guarantees O(n log n) time complexity in all cases and does not use built-in sorting functions.
