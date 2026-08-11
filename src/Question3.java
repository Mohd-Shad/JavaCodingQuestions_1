public class Question3 {
    public static void main(String[] args){
        /*
        5️⃣ Given:
        int a[] = {1,2,3,4,5};
        Output: {5,1,2,3,4}
         */

        int a[] = {1,2,3,4,5};

        System.out.print(a[4]);
        for(int i=0; i<a.length-1; i++){
            System.out.print(a[i]);
        }

    }
}
