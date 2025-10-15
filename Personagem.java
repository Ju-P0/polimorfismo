import java.util.ArrayList;

public class Personagem {
    protected String nome;
    protected int vida;
    protected int defesa;
    protected int sanidade;
    protected int dano_ataque;

    public Personagem(){
        nome = "Default";
        vida = 100;
        defesa = 100;
        sanidade = 100;
        dano_ataque = 50;
    }

    public Personagem(String nome, int vida, int defesa, int sanidade, int dano_ataque){
        this.nome = nome;
        this.vida = vida;
        this.defesa = defesa;
        this.sanidade = sanidade;
        this.dano_ataque = dano_ataque;
    }

    public void atacar_personagem(Personagem p){
        if (this.dano_ataque > p.vida){
            this.dano_ataque = p.vida;
        }
        if (p.vida > 10) {
            p.vida -= this.dano_ataque;
            System.out.println(this.nome + " atacou " + p.nome);
            this.falaAtaque();
            p.falaDano();
            if (p.vida == 0){
                System.out.println(this.nome + " derrotou: " + p.nome);
            }
        }
        else {
            System.out.println(p.nome + " Já foi derrotado!");
        }
    }

    public void falaAtaque(){
        System.out.println("Fala do personagem");
    }

    public void falaDano(){
        System.out.println("Fala do personagem");
    }
}
