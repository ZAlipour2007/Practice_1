public class question2 {
    public static void main(String args[]) {
        for (int a = 1; a <=10 ; a++) {
            int b = 1;
            while(b <= 10){
                if(a+b == 11 || a==b ||(b+a>10 && a>5 && b<a)){
                    System.out.print(" ");
                }
                else{
                    System.out.print("*");
                }
                b++;
            }
            System.out.println();
        }
    }
}