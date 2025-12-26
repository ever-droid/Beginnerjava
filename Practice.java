class Practice{
    public static void main(String[] args){

        int x; // declaring a variable in the outer scope

        x=10; // initializing a variable in the outerscope

        if (x == 10) {
            int y; // declaring a variable inside the inner scope
            y=100; 
            System.out.println(" y is greater than x");
            
        }

        //x is still known here

        System.out.println(x);

        int b=10;
        byte d=2;
        System.out.println("b is : " + b);
        System.out.println("d is : " +d);

        d= (byte)b;
        System.out.println("This is d : " + d);


        
    }
}