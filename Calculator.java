public class Calculator{
    public static void main(String[] args) {

        int result = square(
          add(
            multiply(3, 4), 
            multiply(5, 7)
            )  
        );

        int result2 = add(
            square(
                add(4,7)
            ),
            square(
                add(8,3)
            )
        );

        System.out.println(result);
        System.out.println(result2);
        
    }
    public static int add(int a, int b){
        return a+b;
    }

    public static int multiply(int x, int y){
        return x * y;
    }

    public static int square(int m){
        return m*m;
    }
}