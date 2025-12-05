class Main1{
      public static void main(String... args){
             System.out.println("Start");
              
             for(int i=1;i<=5;i++){
                 System.out.println("---->Outer Loop : "+i);
                     
                    for(int j=1 ; j<=3 ; j++){
                        System.out.println(" ---------> Inner Loop : "+j);
                    }
             }

             System.out.println("End");

     } 
}