package Dresseur;

import Pokemon.Pokemon;
import Pokemon.type.PokemonEau;
import Pokemon.type.PokemonFeu;
import Pokemon.type.PokemonPlante;

import java.util.Optional;
import java.util.Random;
import java.util.ArrayList;

public class Dresseur {

    private String nom;
    private int argent;
    private ArrayList<Pokemon> sacADos;

    public Dresseur(String nom, int argent) {
        this.nom = nom;
        this.argent = argent;
        this.sacADos = new ArrayList<>();
    }

//#region SET/GET
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getArgent() {
        return argent;
    }

    public void setArgent(int argent) {
        this.argent = argent;
    }

    public ArrayList<Pokemon> getSacADos() {
        return sacADos;
    }

    public void setSacADos(ArrayList<Pokemon> sacADos) {
        this.sacADos = sacADos;
    }
    //#endregion
    public void capturerPokemons(){

        Random randomNumbers = new Random();
        int nbPokemon = randomNumbers.nextInt(0,3);

        for(int i=0;i<= nbPokemon;i++){
            int typePokemon = randomNumbers.nextInt(1,4);

            switch(typePokemon){

                case 1:
                    Pokemon pokPlante = new PokemonPlante("NouvPokéPlante");
                    sacADos.add(pokPlante);
                    break;
                case 2:
                    Pokemon pokEau = new PokemonEau("NouvPokéEau");
                    sacADos.add(pokEau);
                    break;
                case 3:
                    Pokemon pokFeu = new PokemonFeu("NouvPokéFeu");
                    sacADos.add(pokFeu);
                    break;
            }
        }
    }

    public boolean peutCombattre(){
        return !sacADos.isEmpty() && argent > 0 ;    // Le sac n'est pas vide et argent > 0
    }

    public Pokemon prochainPokemon() {
        for (Pokemon p : sacADos) {
            if (!p.isKO()) {
                return p;
            }
            else{
                IO.println("Tous les pokémons sont KO !");
            }
        }
        return null;
    }

    public void prendreArgent( Dresseur dresseur ){
        dresseur.setArgent(getArgent()-10);
        this.setArgent(argent+10);
    }


    public void combattre( Dresseur dresseur ){

        while(this.peutCombattre() && dresseur.peutCombattre()){
            while(!this.prochainPokemon().isKO() && !dresseur.prochainPokemon().isKO() ){

                Pokemon pokemonATK = this.prochainPokemon();
                Pokemon pokemonDEF = dresseur.prochainPokemon();

                IO.println(pokemonATK.toString());
                IO.println(pokemonDEF.toString());

                IO.println(pokemonATK.getNom() + " VS " + pokemonDEF.getNom());
                while(pokemonATK.getHp() >= 0 || pokemonDEF.getHp() >= 0 ){
                    pokemonDEF.subir(pokemonATK);
                    pokemonATK.subir(pokemonDEF);
                }
            }
            if(this.prochainPokemon() == null){
                IO.println("Le joueur "+this.getNom() +"a perdu ! Il perd 10 pièces !\n" +
                        dresseur.getNom() +"a gagné ! Il gagne 10 pièces !");
                this.prendreArgent(dresseur);
            }
            if(dresseur.prochainPokemon() == null){
                IO.println("Le joueur "+dresseur.getNom() +"a perdu ! Il perd 10 pièces !\n" +
                        this.getNom() +"a gagné ! Il gagne 10 pièces !");
                dresseur.prendreArgent(this);
            }
        }






    }

    public void pokeCenter(){
        for (Pokemon p : sacADos) {
            p.soigner();
        }
    }

    @Override
    public String toString(){

        String rep = "";
        rep += "Nom: " + nom + "\n";
        rep += "Argent: " + argent + "\n";
        rep += "Pokémon dans le sac : \n";
        for (Pokemon p : sacADos) {

            rep += "\t"+ p.getNom() + "de type " + p.getTypePokemon() + "\n";

        }

        return rep;
    }

}
