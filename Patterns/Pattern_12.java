public class Pattern_12 {
  public static void main(String[] args) {
    int n =4;
    int spaces = 2 * (n - 1);

    for(int i = 1; i<=n ; i++){
      //number
      for(int j=1; j<=i; j++){
        System.out.print(j+" ");
      }
      //Spaces
      for(int j=1; j<=spaces; j++){
        System.out.print("  ");
      }
      //Number
      for(int j=i; j>=1; j--){
        System.out.print(j+" ");
      }
      System.out.println();
      spaces = spaces - 2;
    }
  }
}
