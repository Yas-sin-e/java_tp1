public class TestPersone{
  public static void main (String[]args){
    Personne p1=new Personne("yasine","Ben ALI",20,"homme");
    Personne p2=new Personne();
    p1.afficher();
    p2.afficher();
    if(p1.sameLastName(p2)){
      System.out.println("they have the same (prenom)");
    }else{
            System.out.println("they don't have the same (prenom)");

    }
    p1.plusAge(p2);
  }
}