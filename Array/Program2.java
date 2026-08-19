public class Program2 {
    // Pascal's Triangle
    // this question can be asked in three ways:- 1 print the element at given row
    // and column 2 print the perticular row 3 print the entire triangle

    // 1 print the element at given row and column
    public static int pascal1(int row, int col) {
        return NCR(row,col);
    }

    public static int NCR(int n , int r){
        long res = 1;
        for(int i=0;i<r;i++){
            res = res * (n-i);
            res = res / (i+1);
        }
        return (int)res;
    }

    //2 print the perticular row
    public static void pascal2(int row){
        int ans =1;
        System.out.print(ans+" ");

        for(int i=1;i<row;i++){
            ans  = ans * (row-i);
            ans = ans / i;
            System.out.print(ans+" ");
        }
    }
    //3 print the entire triangle
    

    public static void main(String[] args) {
        System.out.println(pascal1(5    , 2));
        pascal2(5);
    }
        

}