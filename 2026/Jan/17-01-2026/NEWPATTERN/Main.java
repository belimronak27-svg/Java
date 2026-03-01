class Main{
    public static void main(String[] args) {
        int n = 5;
        for (int i = 1;i<=n;i++){
            for (int j = 1;j<=4;j++){
                if (j<=i){
                    System.out.print(j);//System.out.print(j<=i ? j :"");--ternari operator -- 
                }
            }
            System.out.println();
        }
    }
}