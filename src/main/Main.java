package main;

import Dresseur.Dresseur;
import Pokemon.Pokemon0;
import Pokemon.Pokemon;
import Pokemon.type.PokemonEau;
import Pokemon.type.PokemonFeu;

public class Main {

    private static void testPokemon0(){
        Pokemon0 p1 = new Pokemon0("Rhinolove");
        Pokemon0 p2 = new Pokemon0("Chovsourir");
        p1.log(p1.toString());
        p2.log(p2.toString());
        p1.attaquer(p2);
        p2.log(p2.toString());
    }

    private static void testPokemonTypes(){
        PokemonEau p1 = new PokemonEau("PokéEAU");
        PokemonFeu p2 = new PokemonFeu("PokéFEU");
        p1.log(p1.toString());
        p2.log(p2.toString());
        p1.attaquer(p2);
        p2.attaquer(p1);
        p1.log(p1.toString());
        p2.log(p2.toString());
    }

    private static void testDresseur(){

        Dresseur d1 = new Dresseur("Dresseur Rouge",20);
        Dresseur d2 = new Dresseur("Dresseur Bleu",20);

        d1.capturerPokemons();
        d2.capturerPokemons();


        IO.print(d1.peutCombattre());
        IO.println(d1.getSacADos().toArray().length);

        IO.print(d2.peutCombattre());
        IO.println(d2.getSacADos().toArray().length);

        IO.print("\n");
        IO.println(d1.toString());
        IO.println(d2.toString());

        d1.combattre(d2);

    }

    public static void main(String[] args) {

//        IO.println("---------- TEST POKEMON 0 ----------");
//        testPokemon0();
//
//        IO.println("---------- TEST POKEMON TYPES ----------");
//        testPokemonTypes();
//
        IO.println("---------- TEST DRESSEUR ----------");
        testDresseur();
    }
}


