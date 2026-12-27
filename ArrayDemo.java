public class ArrayDemo {
    public static void main(String[] args)
    {
//        int nums[] = {3, 7, 2, 4};
//        nums[1] = 6;

        // Simple array initization;
//        int nums[] = new int[4];
//        nums[0] = 4;
//        nums[1] = 8;
//        nums[2] = 3;
//        nums[3] = 9;
//
//        for(int i = 0; i < 4; i++)
//        {
//            System.out.println(nums[i]);
//
//        }

//        // Multi-Dimensional Array
//        int nums1[][] = new int [3][4];
//
//        for(int i = 0; i<3; i++)
//        {
//            for(int j = 0; j<4; j++)
//            {
//                nums1[i][j] = (int) (Math.random() * 10);
//                System.out.print(nums1[i][j] + " ");
//            }
//            System.out.println();
//        }
//
//        System.out.println("\nUsing Enchanced for loop");
//        for(int n[]: nums1)
//        {
//            for(int m: n)
//            {
//                System.out.print(m + " ");
//            }
//            System.out.println();
//        }

        // Jagged Array
        System.out.println("\nJagged Array Example");
        int nums2[][] = new int [3][];

        nums2[0] = new int[3];
        nums2[1] = new int[4];
        nums2[2] = new int[2];

        for (int i=0; i<nums2.length; i++)
        {
            for(int j = 0; j<nums2[i].length; j++)
            {
                nums2[i][j] = (int) (Math.random() * 10);
            }
        }

        for(int n[]: nums2)
        {
            for(int m: n)
            {
                System.out.print(m + " ");
            }
            System.out.println();
        }
    }
}
