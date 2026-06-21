package MangoTree;

import java.util.Arrays;

public class UsingPrefix {
    public static void main(String[] args) {
        int mango[][]={{1,0,2,0,5},{0,3,0,6,7},{2,0,6,3,0},{1,9,0,0,5},{7,8,0,1,2}};
        int n=mango.length;
        int prefix[][]=new int[n][n];
        for(int x=0;x<n;x++){
            for(int y=0;y<n;y++){
                if (x == 0) {
                    if(y==0){
                        prefix[x][y]=mango[x][y];

                    } else
                         prefix[x][y]=+prefix[x][y-1]+mango[x][y];
                } else if(y==0) {
                    prefix[x][y]=prefix[x-1][y]+mango[x][y];
                } else {
                    prefix[x][y]=prefix[x-1][y]+prefix[x][y-1]-prefix[x-1][y-1]+mango[x][y];

                }
            }
        }
        int no=0;
        long largest=Integer.MIN_VALUE;
        int q1,q2,q3,q4;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                q1=prefix[i][j];
                q2=prefix[i][n-1]-q1;
                q3=prefix[n-1][j]-q1;
                q4=prefix[n-1][n-1]-q1-q2-q3;
                no=Integer.min(Integer.min(q1,q2),Integer.min(q3,q4));
                if(no>largest){
                    largest=no;

                }



            }
        }
        System.out.println(largest);
        System.out.println(Arrays.deepToString(prefix));
    }
}
