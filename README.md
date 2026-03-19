# Sistema-de-Cadastro-CLI-em-Java-Projeto-Pessoal-
# 🛡️ Sistema de Cadastro e Verificação (CLI) com Persistência em Java

Um projeto interativo construído em **Java puro** para demonstrar o domínio de **Lógica de Programação, Orientação a Objetos (POO)** e manipulação de arquivos. O sistema roda via terminal e simula um cadastro inteligente de convidados.

### 🚀 Funcionalidades Principais
* **Menu Dinâmico:** Sistema em loop contínuo (`while`) protegido por blocos `try/catch` para evitar quebras por erro de digitação do usuário.
* **Validação de Negócio e Cálculos:** Verifica a maioridade do usuário e calcula dinamicamente o ano de nascimento.
* **Lista VIP Elástica:** Utilização de `ArrayList` para permitir um número infinito de convidados cadastrados dinamicamente.
* **Persistência de Dados (File I/O):** Salva automaticamente a lista de convidados em um arquivo `lista_vip.txt` no disco rígido (`FileWriter` / `PrintWriter`), garantindo que os dados não se percam ao fechar o programa.

### 🧠 Arquitetura e POO (Orientação a Objetos)
O sistema foi construído seguindo boas práticas de engenharia de software:
* **Classes e Construtores:** O objeto `Pessoa` é instanciado de forma eficiente, recebendo parâmetros no momento de sua criação.
* **Encapsulamento (Segurança):** Atributos da classe estão blindados com o modificador `private`. A leitura e gravação dos dados ocorrem de forma segura através de métodos **Getters e Setters**.
* **Validação de Entrada no Setter:** O método `setIdade()` possui uma regra de negócio que impede o cadastro de idades negativas, protegendo a integridade dos dados do objeto.

### 🛠️ Tecnologias Utilizadas
* **Java** (JDK 14+)
* `java.util.Scanner`
* `java.util.ArrayList`
* `java.io.FileWriter` e `java.io.PrintWriter`
