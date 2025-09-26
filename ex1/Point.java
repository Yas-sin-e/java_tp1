public class Point{

    private String nom;
    private int  abs;
    private int ordonne;

    // constrcuteur 
    public Point( String nom,int abs, int ordonne){
      this.nom=nom;
      this.abs=abs;
      this.ordonne=ordonne;

    }
    //constructuer avec 2 parameter
    public Point (String nom,int abs){
      this.nom=nom;
      this.abs=abs;
      ordonne=0;
    }
    public Point (int abs,int ordonne){
      this.ordonne=ordonne;
      this.abs=abs;
      this.nom="";
    }
    // constructeur avec 1 parametre:
    public Point (String nom){
      this.nom=nom;
      this.abs=0;
      this.ordonne=0;

    }
    public void affiche(){
      System.out.println(nom+"("+ abs+","+ordonne+")" );
    }
    public void transation_Horizontale(int a){
      abs+=a;
    }
    public void transation_verticale(int v){
      ordonne+=v;
    }
    public void translation(int x,int y){
      abs+=x;
      ordonne+=y;
    }
    //    (type_de retoure)
    public boolean coinsidence(Point p){
      return(this.abs==p.abs)&&(this.ordonne==p.ordonne);

    } 
    // getters
    public String getnom(){
      return nom;
    }
    public int getabs(){
      return abs;
    }
    public int getord(){
      return ordonne;
    }
    // setters
    public void setNom(String ch){
      this.nom=ch;
    }
    public void setabs(int x){
      this.abs=x;
    }
    public void setord(int y){
      this.ordonne=y;
    }

    
}
