class patern{
    public static void main(String[] args){
            int n = 4;
            for(int i = 1;i<=n;i++){
                int total;
                if (i==1){
                    total=1;
                }
                else{
                    total = i + 1;
                }
                for(int j=1;j<=total;j++){
                    if (j==1||j==total){
                        System.out.print("1");
                    }
                    else{
                        System.out.print("0");
                    }
                }
                System.out.println();
        }
    }
}