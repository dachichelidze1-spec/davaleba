public class Main {
public static int rec(int n){
        if(n<1){
            return 0;
        }
        return n+rec(n-1);

    }
    public static int xarisxi(int n, int p){
        if(p==0){
            return 1;
        }

        return n*xarisxi(n,p-1);

    }


    public static void main(String[] args) {



        //car car1=new car(2025,"bmw",23468,"rame");
   //     car car2=new car(2023,"bmw",23668,"rame1");
//car1.printinfo();
 //       car2.printinfo();

int res=rec(5);
System.out.println(res);
int res1=xarisxi(2, 1);
        System.out.println(res1);







    }
}