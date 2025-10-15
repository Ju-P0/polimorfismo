public class Main {
    public static void main(String[] args) {
        Personagem e = new Explorador("Antonio", 100, 50, 100,
                    20, "Bronze");

        Personagem l = new Ladrao("Marcos", 100, 30, 70,
                    40, 30);

        Personagem m = new Monstro("Antonio", 150, 100, 0,
                    70, 6);

        e.atacar_personagem(l);
        e.atacar_personagem(l);
        e.atacar_personagem(l);
        e.atacar_personagem(l);

        e.atacar_personagem(l);







    }
}