package Pokemon;

import java.util.Random;
import Pokemon.type.TypePokemon;

public abstract class  Pokemon {

    private String nom;
    private int niveau;
    private int hp;
    private float atk ;
    private TypePokemon typePokemon;

    public Pokemon(String nom,TypePokemon typePokemon) {

        Random randomNumbers = new Random();
        int niveau = randomNumbers.nextInt(1,11);

        this.nom = nom;
        this.niveau = niveau;    // Le niveau est aléatoire, entre 0 et 10
        this.hp = niveau * 2;
        this.atk = (float)niveau/2 +1;
        this.typePokemon = typePokemon;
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

    public TypePokemon getTypePokemon() {
        return typePokemon;
    }

    public void setTypePokemon(TypePokemon typePokemon) {
        this.typePokemon = typePokemon;
    }
//#endregion

    //#region Méthodes

    public abstract void attaquer(Pokemon pokemon);

    public boolean isKO(){
        return hp == 0;     // retourne vrai si le pokémon est KO
    }

    public void soigner(){
        setHp(2*this.niveau);
    }

    public void subir(Pokemon pokemon){
        this.hp -= (int)pokemon.getAtk();
    }
    @Override
    public String toString(){
        String rep ="";
        rep +="Je m'appelle "+ this.getNom();
        rep +="\nJe suis de niveau " +this.getNiveau();
        rep +="\nJ'ai "+ this.getHp()+" points de vie";
        rep +="\nMon attaque de base est de "+ this.getAtk();
        rep +="\nJe suis de type "+this.getTypePokemon();
        return rep;
    }

    public void log(String msg){

        IO.println("\n[ "+this.getNom()+" ] \n"+msg);
    }
    //#endregion
}
