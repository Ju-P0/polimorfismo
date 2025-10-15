public class Ladrao extends Personagem {
    private int quantidadeItensRoubados;

    public Ladrao(String nome, int vida, int defesa, int sanidade, int dano_ataque, int quantidadeItensRoubados) {
        super(nome, vida, defesa, sanidade, dano_ataque);
        this.quantidadeItensRoubados = quantidadeItensRoubados;
    }

    public void roubarItem() {
        quantidadeItensRoubados++;
        System.out.println(this.nome + " roubou um item! Total de itens: " + quantidadeItensRoubados);
    }

    public void falaAtaque(){
        System.out.println("Não entre no meu caminho!");
    }

    public void falaDano(){
        System.out.println("Você vai ver!");
    }
}