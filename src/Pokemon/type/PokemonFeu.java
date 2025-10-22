package Pokemon.type;

import Pokemon.Pokemon;

public class PokemonFeu extends Pokemon {

    public PokemonFeu(String nom){
        super(nom,TypePokemon.FEU);
    }

    public void attaquer(Pokemon pokemon){
        subir(pokemon);
        log("J'attaque "+ pokemon.getNom()+ " !");
    }

    public void subir(Pokemon pokemon) {
        switch (pokemon.getTypePokemon()) {
            case EAU -> {
                this.setHp((int) (this.getHp() - pokemon.getAtk() * 2));
                log("Attaque critique ! C'est très efficace !");
            }

            case FEU, PLANTE -> {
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
