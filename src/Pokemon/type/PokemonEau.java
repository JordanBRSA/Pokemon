package Pokemon.type;

import Pokemon.Pokemon;

public class PokemonEau extends Pokemon {

    public PokemonEau(String nom){
        super(nom,TypePokemon.EAU);
    }

    public void attaquer(Pokemon pokemon){
        subir(pokemon);
        log("J'attaque "+ pokemon.getNom()+ " !");
    }

    public void subir(Pokemon pokemon){
        switch (pokemon.getTypePokemon()){
            case PLANTE:
                this.setHp((int) (this.getHp() - pokemon.getAtk() * 2));
                log("Attaque critique ! C'est très efficace !");
                break;

            case EAU, FEU:
                this.setHp((int)(this.getHp()-pokemon.getAtk() * 0.5));
                log("C'est peu efficace...");
                break;

            default:
                this.setHp((int)(this.getHp()-pokemon.getAtk()));
                log("Dégats normaux, pas de multiplicateur.");
                break;
        }
    }
}

