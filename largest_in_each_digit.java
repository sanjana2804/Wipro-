import java.util.Scanner;
class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num1=sc.nextInt();
        int num2=sc.nextInt();
        int num3=sc.nextInt();
        int larthous=0,larhund=0,lartens=0,larones=0;
        int[] num={num1,num2,num3};
        for(int i:num){
            int thou=i/1000;
            if(thou>larthous) larthous=thou;

            int hund=(i/100)%10;
            if(hund>larhund) larhund=hund;

            int ten=(i/10)%10;
            if(ten>lartens) lartens=ten;

            int one=i%10;
            if(one>larones) larones=one;
        }
        int result=(larthous*1000)+(larhund*100)+(lartens*10)+larones;
        System.out.println(result);
    }
}
