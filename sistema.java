
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

class Pessoa {
private String nome;
private int idade;

public Pessoa(String nome, int idade) {
this.nome = nome;
this.setIdade(idade);
}

public String getNome() {
return this.nome;
}
public int getIdade() {
return this.idade;
}

public void setIdade(int novaIdade) {
        if (novaIdade < 0) {
            System.out.println("⚠️ ALERTA: Idade inválida! Ajustando para 0.");
            this.idade = 0;
        } else {
            this.idade = novaIdade;
        }
    }

public void calcularAno() {
int anoAtual = 2026;
int anoNascimento = anoAtual - this.idade;
System.out.println(this.getNome() + " nasceu no ano de " + anoNascimento + ".");
}
}

public class Sistema {

public static void main(String[] args) {
Scanner teclado = new Scanner(System.in);
int continuar = 1;

while (continuar == 1) {
System.out.println("\n--- MENU PRINCIPAL ---");
System.out.println("1 - Teste maioridade");
System.out.println("2 - Descobrir ano de nascimento");
System.out.println("3 - Lista de convidados VIP");
System.out.println("4 - Sair");
System.out.println("Escolha uma opcao:");
try {
int opcao = teclado.nextInt();
teclado.nextLine();

switch (opcao) {
                    case 1 -> {
                        System.out.println("Digite seu nome:");
                        String nomeDigitado = teclado.nextLine();
                        System.out.println("Digite sua idade:");
                        int idadeDigitada = teclado.nextInt();
                        teclado.nextLine();
                        Pessoa pessoa1 = new Pessoa(nomeDigitado, idadeDigitada);
                        System.out.println("Oi, Mundo!? meu nome e: " + pessoa1.getNome() + " e eu tenho: " + pessoa1.getIdade() + " anos.");

                        if (pessoa1.getIdade() >= 18) {
                            System.out.println("Voce ja e maior de idade e pode tirar carteira de motorista!");
                        } else {
                            System.out.println("Você ainda e menor de idade.");
                        }
                        pessoa1.calcularAno();
                    }
                    case 2 -> {
System.out.println("Quantos anos voce tem ou vai fazer este ano?");
int idadeCase2 = teclado.nextInt();
Pessoa pessoaCase2 = new Pessoa("Você", idadeCase2);
pessoaCase2.calcularAno();
}

case 3 -> {
ArrayList<Pessoa> listaConvidados = new ArrayList<>();
System.out.println("--- LISTA DE CONVIDADOS VIP ---");
int adicionarMais = 1;

                        while (adicionarMais == 1) {
                            System.out.println("Digite o nome do convidado " + (listaConvidados.size() + 1) + ":");
                            String nomeConvidado = teclado.nextLine();
                            System.out.println("Digite a idade do convidado " + (listaConvidados.size() + 1) + ":");
                            int idadeConvidado = teclado.nextInt();
teclado.nextLine();
listaConvidados.add(new Pessoa(nomeConvidado, idadeConvidado));
System.out.println("Convidado adicionado com sucesso!");
                            System.out.println("Deseja adicionar mais convidados? (1 - Sim, 0 - Nao)");
                            adicionarMais = teclado.nextInt();
                            teclado.nextLine();
                        }
                        System.out.println("\n--- Lista de convidados ---");
                        for (int i = 0; i < listaConvidados.size(); i++) {
                            Pessoa p = listaConvidados.get(i);
                            System.out.println((i + 1) + " - " + p.getNome() + " (" + p.getIdade() + " anos)");
                        }
                        System.out.println("\nSalvando a lista no seu computador...");
                        try {
                            FileWriter arquivo = new FileWriter("lista_vip.txt", true);
                            PrintWriter gravador = new PrintWriter(arquivo);

                            gravador.println("--- NOVOS CONVIDADOS ADICIONADOS ---");
                            for (int i = 0; i < listaConvidados.size(); i++) {
                                Pessoa p = listaConvidados.get(i);
                                gravador.println((i + 1) + " - " + p.getNome() + " (" + p.getIdade() + " anos)");
                            }

                            gravador.close();
                            System.out.println("Sucesso! Verifique o arquivo 'lista_vip.txt' na pasta do seu projeto!");

                        } catch (Exception erroArquivo) {
                            System.out.println("Ops! Deu um erro ao tentar criar o arquivo.");
                        }
                    }

    case 4 -> {
    System.out.println("Encerrando o sistema...");
    continuar = 0;
    }
    default -> System.out.println("Opcao invalida! Tente novamente.");
    }
    } catch (Exception e) {
    System.out.println("Entrada invalida! Por favor, digite um numero.");
    teclado.nextLine(); 
    }
    }
    System.out.println("Programa encerrado. Ate logo!");
    }
    }
