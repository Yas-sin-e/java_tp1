public class Personne{
  private String nom;
  private String prenom;
  private int age;
  private String sexe;
  // les constructeur :
  public Personne (){
    this.nom="Med";
    this.prenom="Ben ALI";
    this.age=30;
  }
  public Personne (String nom, String prenom , int age,String sexe){
    this.nom=nom;
    this.age=age;
    this.sexe=sexe;
    this.prenom=prenom;
  }
    //les setters (void)  : modificateur 
    public void setNom(String nom){
      this.nom=nom;
    }
    public void setAge(int age){
      this.age=age;
    }
    public void setPrenom(String prenom){
      this.prenom=prenom;
    }
    public void setSexe(String sexe){
      this.sexe=sexe;
    }

    //les gettes (function ) : accesseurs
    public String getNom(){
      return nom;
    }
    public String getPrenom(){
      return prenom;
    }
    public String getSexe(){
      return sexe;
    }
    public int getage(){
      return age;
    }
    public void afficher(){
      //System.out.println("le nom "+this.nom+"le prenom "+this.prenom+"age: "+this.age+"sexe"+this.sexe);
      //System.out.println("le nom "+nom+" le prenom "+prenom+"   age: "+age+"sexe"+sexe);
      System.out.println("le nom: "+getNom()+" le prenom: "+getPrenom()+"   age: "+getage()+" sexe: "+getSexe());
    }
    public boolean sameLastName(Personne p){
      return (this.prenom==p.prenom);
      
    }
    public void plusAge(Personne p){
      if(this.age>p.age){
        System.out.println("le plus age est "+this.nom);
      }else{
        System.out.println("le plus age est "+p.nom);
      }
    }


}