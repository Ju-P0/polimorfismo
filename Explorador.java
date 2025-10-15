public class Explorador extends Personagem{
    private String rankGuilda;

    public Explorador(String nome, int vida, int defesa, int sanidade, int dano_ataque, String rankGuilda){
        super(nome, vida, defesa, sanidade, dano_ataque);
        this.rankGuilda = rankGuilda;
    }

    public void subirNivelGuilda(String rankGuilda){
        this.rankGuilda = rankGuilda;
        dano_ataque += 5;
        System.out.println(this.nome + "subiu de rank na guilda para:" + this.rankGuilda + "!");
    }

    public void falaAtaque(){
        System.out.println("Eu ganharei esta batalha!");
    }

    public void falaDano(){
        System.out.println("Eu não posso decepcionar meus amigos!");
    }
}
