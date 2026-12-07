package heap;


public class Heap {
static void heapify(int arr[], int n, int i) {
        int largest = i;       // نفترض أن الجذر هو الأكبر
        int left = 2 * i + 1;  // فهرس الابن الأيسر
        int right = 2 * i + 2; // فهرس الابن الأيمن

        // التحقق مما إذا كان الابن الأيسر أكبر من الجذر الحالي
        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }
   
        // التحقق مما إذا كان الابن الأيمن أكبر من الأكبر الحالي
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        // إذا لم يعد الجذر هو الأكبر، نبدّل ونستدعي heapify للفرع المتأثر
        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            heapify(arr, n, largest);
        }
    }

    static void heapSort(int arr[]) {
        int n = arr.length;

        // المرحلة 1: بناء Max Heap من آخر عقدة أب نحو الجذر
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        // المرحلة 2: سحب أكبر عنصر (الجذر) إلى نهاية الجزء غير المرتب
        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            // إعادة ضبط الـ Heap على الحجم الجديد i
            heapify(arr, i, 0);
        }
    }

    
    public static void main(String[] args) {
        
        int arr[]={11,13,19,6,7,8};
        System.out.println("Before Sorting:");
        for (int x : arr) {
            System.out.print(x + " ");
        }

        heapSort(arr);

        System.out.println("\nAfter Heap Sort:");
        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
    
}
