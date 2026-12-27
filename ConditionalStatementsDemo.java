public class ConditionalStatementsDemo {
    public  static  void main(String[] args)
    {
//        // if else-if else condition
//        int x = 8;
//        int y = 17;
//        int z = 9;
//
//        if(x>y && x>z)
//        {
//            System.out.println(x);
//            System.out.println("Thank you.");
//        }
//        else if (y>z)
//            System.out.println(y);
//        else
//            System.out.println(z);

//        // Ternary Operator
//        int n = 4;
//        int result = 0;
//        result = n%2==0 ? 10 : 20;
//        System.out.println(result);

        // Switch Case
        int n = 6;

        switch (n){
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Enter the valid number");
        }
    }
}
