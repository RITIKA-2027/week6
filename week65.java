
package week6project;

public class week65 {
    public static void main(String[] args) {
      
        System.out.println(" prime numbers between 0 and 100:");
        for(int num=2;num<=100;num++){
            int count=0;
            for(int i=1;i<=num;i++){
                if(num%i==0){
                    count++;
    }
            }
            if(count==2){
                System.out.print(num+" ,");
            }
        }
}
}