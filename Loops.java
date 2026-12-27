public class Loops {
    public static void main(String[] args)
    {
//        // while loop
//        int i = 1;
//        while(i <= 10)
//        {
//            int j = 1;
//            System.out.println("Hi " + i);
//            while(j<=3)
//            {
//                System.out.println("Hello");
//                j++;
//            }
//            i++;
//        }

//        // do while loop
//        int i = 5;
//        do {
//            System.out.println("Hi " + i);
//            i++;
//        } while (i<=4);

//        // simple for loop
//        for(int i = 4; i>=1; i--)
//        {
//            System.out.println("Hi " + i);
//        }

        // Nested for loop
        int i = 1;
        for(;i<=5;)
        {
            System.out.println("Day " + i);
            for(int j = 1; j <= 9; j++)
            {
                System.out.println("    " + (j + 8) + " - " + (j + 9));
            }
            i++;
        }
    }
}
