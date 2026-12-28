public class StringDemo {
    public static void main(String[] args)
    {
//        // Note: String is a class in Java.
//        String name = new String("Shubham");
//
//        System.out.println("hello " + name);
//        System.out.println(name.concat(" Seth"));

//        String name = "Shubham";
//        name = name + " Seth";
//        System.out.println("hello " + name); // hello Shubham Seth
//
//        String s1 = "Shubham";
//        String s2 = "Shubham";
//        System.out.println(s1 == s2);  // true

        // String Buffer Example
        StringBuffer sb = new StringBuffer("Shubham");
        System.out.println(sb.capacity()); // 16 + 7 = 23 // 16 is default capacity of StringBuffer
        System.out.println(sb.length()); // 7

        sb.insert(0, "Java");
        System.out.println(sb);
    }
}
