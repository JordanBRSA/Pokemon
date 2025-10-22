package Pokemon.type;

import Pokemon.Pokemon;

public class PokemonPlante extends Pokemon{

    public PokemonPlante(String nom){
        super(nom,TypePokemon.PLANTE);
    }

    public void attaquer(Pokemon pokemon){
        subir(pokemon);
        log("J'attaque "+ pokemon.getNom()+ " !");
    }

    public void subir(Pokemon pokemon) {
        switch (pokemon.getTypePokemon()) {
            case FEU  -> {
                this.setHp((int) (this.getHp() - pokemon.getAtk() * 2));
                log("Attaque critique ! C'est très efficace !");
            }

            case EAU, PLANTE-> {
                this.setHp((int) (this.getHp() - pokemon.getAtk() * 0.5));
                log("C'est peu efficace...");
            }

            default -> {
                this.setHp((int)(this.getHp()-pokemon.getAtk()));
                log("Dégats normaux, pas de multiplicateur.");
            }
        }
    }

}
