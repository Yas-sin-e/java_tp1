public class TestPoint{

  public static void main(String[]args){
    Point p1;
    p1=new Point(3,5);
    Point p2=new Point ("a");
    Point p3=new Point("b",3,5);
    System.out.println("\n ---------------------------\n");
    System.out.println("les points créés sont :");
    p1.affiche();
    p2.affiche();
    p3.affiche();
    System.out.println("\n ---------------------------\n");
    if (p1.coinsidence(p3) == true)
      System.out.println("Les 2 points p1 et p3 coïncident");
    else
      System.out.println("Les 2 points ne coïncident pas");
    System.out.println("\n ---------------------------\n");
System.out.println("translation des point ");
p1.transation_Horizontale (4);
p2.transation_verticale (3);
p3.translation (5,2);
p1.affiche ();
p2.affiche ();
p3.affiche ();
p1.setNom("c");
p1.affiche ();
System.out.println("\n ---------------------------\n");
System.out.println("modification des attributs des points") ;
p1.setNom("SRI21");
p2.setabs(25);
p3.setord(50);
p1.affiche ();
p2.affiche ();
p3.affiche ();
System.out.println("\n ---------------------------\n");
System.out.println("utilisation des méthodes get");
String x=p1.getnom();
int y=p1.getabs();
int z=p1.getord();
System.out.println(" le nom du point p1 est : " + x);
System.out.println(" son abscisse est : " + y);
System.out.println(" son ordonnée est : " + z);
  }

}