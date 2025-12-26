class Example{
    public static void main(String[] args){

        int num;
        num = 56;

        System.out.println("This num:" + num);

        num=num*1000;

        System.out.println("The output of num*1000:" + num);
        System.out.println("The num is :"+ num);

        System.out.println("This is my first program");
        System.out.println("I'm really trying and I love the story behind it");

        if (num > 10 ){
            System.out.println("Num is greater");
        }

        else{
            System.out.println("Num is less");
        }

        int x,y;
        x=20;
        y=10;
        if (x<y) {
            System.out.println(" is less than y");
            
        }

        else{
            System.out.println("X is greater than y");
        }

        x=x/2;

        if (x==y) {
            System.out.println("They are equal");
            
        }

        else{
            System.out.println("They are not equal");
        }

        for(x=20; x<30; x++){

            System.out.println("This is X : " + x);
            System.out.println("This is y : " + y);
            y=y-2;

        }



    }
}