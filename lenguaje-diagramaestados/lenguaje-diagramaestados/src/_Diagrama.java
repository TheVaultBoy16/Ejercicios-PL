public class _Diagrama {
   public static void main(String[] args) {
      int a=0, b=0, c=0, d=0;
      //Estado: estado1
      a=6;
      b=1;
      c=0;
      d=0;
      System.out.println("Estado: estado1");
      System.out.println("   a"+" = "+a);
      System.out.println("   b"+" = "+b);
      System.out.println("   c"+" = "+c);
      System.out.println("   d"+" = "+d);
      if (  !((a > b))){
         //Estado: estado2
         System.out.println("Estado: estado2");
         System.out.println("   a"+" = "+a);
         System.out.println("   b"+" = "+b);
         System.out.println("   c"+" = "+c);
         System.out.println("   d"+" = "+d);
         if ( b > c){
            //Estado: estado4
            d=b;
            b=c;
            c=d;
            System.out.println("Estado: estado4");
            System.out.println("   a"+" = "+a);
            System.out.println("   b"+" = "+b);
            System.out.println("   c"+" = "+c);
            System.out.println("   d"+" = "+d);
         }
         else
         if (  !((b > c))){
            //Estado: estado5
            System.out.println("Estado: estado5");
            System.out.println("   a"+" = "+a);
            System.out.println("   b"+" = "+b);
            System.out.println("   c"+" = "+c);
            System.out.println("   d"+" = "+d);
         }
      }
      else
      if ( a > b){
         //Estado: estado3
         d=a;
         a=b;
         b=d;
         System.out.println("Estado: estado3");
         System.out.println("   a"+" = "+a);
         System.out.println("   b"+" = "+b);
         System.out.println("   c"+" = "+c);
         System.out.println("   d"+" = "+d);
         if ( b > c){
            //Estado: estado4
            d=b;
            b=c;
            c=d;
            System.out.println("Estado: estado4");
            System.out.println("   a"+" = "+a);
            System.out.println("   b"+" = "+b);
            System.out.println("   c"+" = "+c);
            System.out.println("   d"+" = "+d);
         }
         else
         if (  !((b > c))){
            //Estado: estado5
            System.out.println("Estado: estado5");
            System.out.println("   a"+" = "+a);
            System.out.println("   b"+" = "+b);
            System.out.println("   c"+" = "+c);
            System.out.println("   d"+" = "+d);
         }
      }
   }
}