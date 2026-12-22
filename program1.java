

class Main {
    public static void main(String[] args) {
        int n=5;
        int[] arr={1,2,3,5};
        for(int i=1;i<=n;i++){
           int flag = 0;
           for(int j=0;j<arr.length;j++){
               if (arr[j]==i)
                {
                    flag=1;
                    break;
                }
            }
        
           if (flag==0){
              System.out.println("missing number:"+i);
              break;
        }
    }
}
}