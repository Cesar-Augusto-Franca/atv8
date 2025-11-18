import java.util.InputMismatchException;
import java.util.Scanner;

class Lutador {
    private int vida;
    private int energia;
    private final int maxEnergia = 100;

    public Lutador(int vida, int energia) {
        this.vida = vida;
        this.energia = energia;
    }

    public int getVida() {
        return vida;
    }

    public int getEnergia() {
        return energia;
    }


    public void receberDano(int dano) {
        vida -= dano;
        if (vida < 0) {
            vida = 0;  // evita vida negativa
        }
    }

    // Método para recuperar energia, limitando ao máximo
    public void defender(int energiaRecuperada) {
        if (energia + energiaRecuperada > maxEnergia) {
            energia = maxEnergia;
        } else {
            energia += energiaRecuperada;
        }
    }


    public void especial(int custoEnergia, int dano, Lutador alvo) {
        if (energia >= custoEnergia) {
            energia -= custoEnergia;
            alvo.receberDano(dano);
            System.out.println("Golpe especial realizado! Causou " + dano + " de dano.");
        } else {
            System.out.println("Energia insuficiente para usar o golpe especial.");
        }
    }


    public void atacar(int dano, Lutador alvo) {
        if (this.vida > 0) {
            if (alvo.getVida() > 0) {
                alvo.receberDano(dano);
                System.out.println("Ataque realizado com sucesso! Dano causado: " + dano);
            } else {
                System.out.println("Ataque não realizado: O alvo já está fora de combate.");
            }
        } else {
            System.out.println("Ataque não realizado: O lutador atacante está fora de combate.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Lutador lutador1 = new Lutador(100, 50);
        Lutador lutador2 = new Lutador(100, 50);

        int escolha = 0;
        boolean entradaValida = false;

        do {
            try {
                System.out.println("\nMenu de Ação:");
                System.out.println("1 - Atacar");
                System.out.println("2 - Golpe Especial");
                System.out.println("3 - Defender");
                System.out.println("4 - Sair");
                System.out.print("Escolha uma ação: ");

                escolha = scanner.nextInt();

                  if (escolha < 1 || escolha > 4) {
                    System.out.println("Opção inválida. Escolha entre 1 e 4.");
                    entradaValida = false;
                    continue;
                }

                entradaValida = true;

                switch (escolha) {
                    case 1: // ataque normal
                        lutador1.atacar(10, lutador2);
                        break;
                    case 2: // especial
                        lutador1.especial(20, 25, lutador2);
                        break;
                    case 3: // defender
                        lutador1.defender(15);
                        System.out.println("Defesa ativada. Energia recuperada!");
                        break;
                    case 4:
                        System.out.println("Saindo do jogo.");
                        break;
                }

                System.out.println("Status Lutador 1 - Vida: " + lutador1.getVida() + ", Energia: " + lutador1.getEnergia());
                System.out.println("Status Lutador 2 - Vida: " + lutador2.getVida() + ", Energia: " + lutador2.getEnergia());

            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Por favor, digite apenas números.");
                scanner.nextLine(); // limpa buffer para evitar loop infinito
                entradaValida = false;
            }
        } while (escolha != 4);

        scanner.close();
    }
}