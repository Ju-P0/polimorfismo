public class Monstro extends Personagem{
    private int nivelCorrupcao;

    public Monstro(String nome, int vida, int defesa, int sanidade, int dano_ataque, int nivelCorrupcao){
        super(nome, vida, defesa, sanidade, dano_ataque);
        this.nivelCorrupcao = nivelCorrupcao;
    }

    public void aumentarPoder(){
        nivelCorrupcao += 5;
        dano_ataque += 10;
        System.out.println(this.nome + "aumentou seu dano de ataque para: " + this.dano_ataque +
                "porém sua corrupção também aumentou para: " + this.nivelCorrupcao);
    }

    public void falaAtaque(){
        System.out.println("RAAaaaaaWWWwwwwRRRRrrrr!");
    }

    public void falaDano(){
        System.out.println("WWWwwwwwRRrrraaaaaaa!");
    }
}
