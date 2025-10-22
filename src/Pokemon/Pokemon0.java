package Pokemon;

import java.util.Random;

public class Pokemon0{

    private String nom;
    private int niveau;
    private int hp;
    private float atk ;

    public Pokemon0(String nom) {

        Random randomNumbers = new Random();
        int niveau = randomNumbers.nextInt(1,11);

        this.nom = nom;
        this.niveau = niveau;    // Le niveau est aléatoire, entre 0 et 10
        this.hp = niveau * 2;
        this.atk = (float)niveau/2 +1;

    }

    //#region GET/SET
    public float getAtk() {
        return atk;
    }

    public void setAtk(float atk) {
        this.atk = atk;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getNiveau() {
        return niveau;
    }

    public void setNiveau(int niveau) {
        this.niveau = niveau;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }
//#endregion

    //#region Méthodes

    public boolean isKO(){
        return hp == 0;     // retourne vrai si le pokémon est KO
    }

    public void soigner(){
        setHp(2*this.niveau);
    }
    //#endregion

    public void attaquer(Pokemon0 pokemon){

        pokemon.setHp((int)(pokemon.getHp() - this.getAtk()));
        log("J'attaque "+ pokemon.getNom()+" !");
    }

    @Override
    public String toString(){
        String rep ="";
        rep +="Je m'appelle "+ this.getNom();
        rep +="\nJe suis de niveau " +this.getNiveau();
        rep +="\nJ'ai "+ this.getHp()+" points de vie";
        rep +="\nMon attaque de base est de "+ this.getAtk();
        return rep;
    }

    public void log(String msg){

        IO.println("\n[ "+this.getNom()+" ] \n"+msg);
    }
}
