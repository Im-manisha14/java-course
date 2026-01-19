class Main {
  public static void main(String[] args) {
    //to convert primitive to string
    String a=Integer.toString(123);
    String b=Double.toString(45.67);
    String c=Character.toString('Z');
    String d=Boolean.toString(true);
    String x=a+b+c+d;
    System.out.println(x);
    //utility methods of wrapper classes
    char letter='m';
    System.out.println(Character.isLetter(letter));
    System.out.println(Character.isUpperCase(letter));



  }
}
