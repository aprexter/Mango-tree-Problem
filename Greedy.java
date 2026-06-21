package MangoTree;

import java.util.Scanner;
//there is a field of nxn  it conatains mango tree n*n in each shell , every mango tree contains some mano on it , know you  and your three
// friends go to there on dividing land to four part you always get the that part that containd minimum mango  , now know you have to maximmise
// your mango by dividing the field in 4 part and you always get  the minimum one   , know in what way you divide the field so that you get maximun mango ehile
// while getting the minmum one

public class Greedy {
    public static void input(int a[][]){
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a.length;j++){
                a[i][j]=sc.nextInt();
            }
        }
    }

    public static int sum(int a[][] , int i, int j,int N){
        int sum=0;
        int small=Integer.MAX_VALUE;
        for(int m=0;m<i;m++){
            for(int n=j;n<N;n++){
                sum=sum+a[m][n];
            }
        }
        if(sum<small){
            small=sum;
        }
        sum=0;
        for(int m=0;m<i;m++){
            for(int n=0;n<j;n++){
                sum=sum+a[m][n];
            }
        }
        if(sum<small){
            small=sum;
        }
        sum=0;
        for(int m=i;m<N;m++){
            for(int n=0;n<j;n++){
                sum=sum+a[m][n];
            }
        }
        if(sum<small){
            small=sum;
        }
        sum=0;
        for(int m=i;m<N;m++){
            for(int n=j;n<N;n++){
                sum=sum+a[m][n];
            }
        }
        if(sum<small){
            small=sum;
        }
        return small;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int mango[][]={{1,0,2,0,5},{0,3,0,6,7},{2,0,6,3,0},{1,9,0,0,5},{7,8,0,1,2}};
      //  input(mango);
        int x=0;
        long largest=Integer.MIN_VALUE;
        int s=0,e=0;
        for(int i=1;i<N-1;i++){
            for(int j=1;j<N-1;j++){
                x=sum(mango,i,j,N);
                if(x>largest){
                    largest=x;
                    s=i;
                    e=j;
                }

            }

        }
        System.out.println("you will got these no. of MAngo" + largest +" on cutting the mango farm "+ s + " "+ e);
    }
}
