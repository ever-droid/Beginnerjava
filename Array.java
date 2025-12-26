public class Array {
    public static void main(String[] args){
        int[] month_days; // declaring an array
        month_days = new int[12]; //this shows the number of indexes 0 to11
        month_days[0]=31;
        month_days[1]=28;
        month_days[2]=31;
        month_days[3]=30;
        month_days[4]=31;
        month_days[5]=30;
        month_days[6]=31;
        month_days[7]=31;
        month_days[8]=30;
        month_days[9]=31;
        month_days[10]=30;
        month_days[11]=31;

        System.out.println("The months of the year comprise of this: ");
        for(int i = 0; i < month_days.length; i++){
            System.out.print(month_days[i] + " ");
        }

        String [] week_days;
        week_days = new String [7];
        week_days[0]="Sunday";
        week_days[1]="Monday";
        week_days[2]="Tuesday";
        week_days[3]="Wednesday";
        week_days[4]="Thursday";
        week_days[5]="Friday";
        week_days[6]="Saturday";

        System.out.println("The week is comprised of 7 days which are : " );
        for(int i=0; i < week_days.length; i++ ){
            System.out.print(week_days[i] + " ");
        }

        String[] student_names;
        student_names= new String[5];
        student_names[0]= "John";
        student_names[1]="James";
        student_names[2]="Vanessa";
        student_names[3]="Joy";
        student_names[4]="Dennis";
        System.out.println("My class has 5 students who are : ");

        for(int i=0; i<student_names.length; i++){
            System.out.print(student_names[i] + " ");
        }

        int[] employee_numbers={102,194,1293,2930,1393};
        System.out.println(employee_numbers.length);

        for(int i=0; i<employee_numbers.length; i++){
            System.out.print(employee_numbers[i]+ " ");
        }
        System.out.println(employee_numbers.length);
         


    
    
    }
}
