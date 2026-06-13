# 💼 Sistema de Cálculo Salarial de Empregados em Java

## 📌 Descrição do Projeto

O Sistema de Cálculo Salarial de Empregados é uma aplicação desenvolvida na linguagem Java com o objetivo de demonstrar a aplicação dos principais conceitos da Programação Orientada a Objetos (POO).

O sistema realiza a modelação de diferentes categorias de empregados, permitindo o cálculo dos seus respetivos salários de acordo com o tipo de remuneração de cada trabalhador. A aplicação utiliza uma classe abstrata principal e várias classes especializadas que representam diferentes modelos de pagamento.

Este projeto possui fins académicos, servindo como prática dos conceitos de herança, polimorfismo, abstração, encapsulamento e tratamento de regras de negócio.

---

# 🎯 Objetivos

## Objetivo Geral

Desenvolver um sistema de gestão de remuneração de empregados utilizando Programação Orientada a Objetos na linguagem Java.

## Objetivos Específicos

* Implementar uma classe abstrata para representar um empregado genérico;
* Criar diferentes categorias de empregados através da herança;
* Aplicar o conceito de polimorfismo no cálculo dos salários;
* Utilizar encapsulamento para proteger os atributos das classes;
* Implementar validações de dados através de exceções;
* Demonstrar a reutilização de código através da herança.

---

# 🛠 Tecnologias Utilizadas

* Java;
* Programação Orientada a Objetos;
* JDK 17 ou superior;
* Terminal Linux/Windows;
* Visual Studio Code ou IntelliJ IDEA.

---

# 📂 Estrutura do Projeto

```text
Salario-Empregados-OOP/
│
├── src/
│   ├── App.java
│   │
│   └── entidades/
│       ├── Empregado.java
│       ├── EmpregadoAssalariado.java
│       ├── EmpregadoAssalariadoHora.java
│       ├── EmpregadoComissionista.java
│       └── EmpregadoComissionistaAssalariado.java
│
└── README.md
```

---

# 👨‍💼 Tipos de Empregados Implementados

## 1. Empregado Assalariado

Representa o trabalhador que recebe um salário semanal fixo, independentemente da quantidade de horas trabalhadas.

Exemplo:

* Salário semanal: 800 MT.

---

## 2. Empregado Assalariado por Hora

Representa o empregado que recebe de acordo com o número de horas trabalhadas e o valor pago por cada hora de serviço.

Exemplo:

* Salário por hora: 16.75 MT;
* Horas trabalhadas: 40 horas.

---

## 3. Empregado Comissionista

Representa o empregado que recebe um valor proporcional às suas vendas.

Exemplo:

* Vendas brutas: 10 000 MT;
* Comissão: 6%.

---

## 4. Empregado Comissionista Assalariado

É uma especialização do empregado comissionista que, além da comissão sobre as vendas, recebe um salário base fixo.

---

# 🧠 Conceitos de Programação Orientada a Objetos Aplicados

## Abstração

A classe `Empregado` foi declarada como abstrata, representando as características comuns de todos os empregados, como:

* Primeiro nome;
* Último nome;
* Número de segurança social;
* Método abstrato de cálculo de ganhos.

---

## Encapsulamento

Os atributos das classes são privados e acessados através de métodos públicos de leitura e alteração, garantindo maior segurança e controlo dos dados.

---

## Herança

A herança foi utilizada para criar diferentes tipos de empregados a partir da classe base `Empregado`.

Exemplo:

```
Empregado
    |
    ├── EmpregadoAssalariado
    |
    ├── EmpregadoAssalariadoHora
    |
    └── EmpregadoComissionista
             |
             └── EmpregadoComissionistaAssalariado
```

---

## Polimorfismo

O sistema permite tratar diferentes tipos de empregados através de uma referência comum da classe `Empregado`.

Dessa forma, o método `ganhos()` é executado de acordo com a implementação específica de cada subclasse.

---

## Sobrescrita de Métodos (Override)

As subclasses sobrescrevem métodos da classe pai, como:

* `ganhos()`;
* `toString()`.

Isso permite apresentar comportamentos específicos para cada tipo de empregado.

---

# ⚙️ Como Compilar e Executar

## 1. Entrar na pasta do projeto

```bash
cd Salario-Empregados-OOP-master
```

---

## 2. Verificar a instalação do Java

```bash
java --version
javac --version
```

---

## 3. Criar o diretório de compilação

```bash
mkdir -p out
```

---

## 4. Compilar todos os ficheiros Java

```bash
find src -name "*.java" > sources.txt
javac -d out @sources.txt
```

Caso a compilação seja concluída sem erros, nenhum aviso será apresentado.

---

## 5. Executar o sistema

Como a classe principal `App.java` não pertence a nenhum pacote, execute:

```bash
java -cp out App
```

---

## 6. Limpar os ficheiros compilados

```bash
rm -rf out
rm sources.txt
```

---

# 📋 Exemplo de Funcionamento

Ao executar a aplicação, o sistema cria diferentes tipos de empregados e apresenta as suas informações juntamente com os respetivos salários calculados.

Exemplos de empregados criados:

* João Matlhombe — Empregado Assalariado;
* Karen Mathine — Empregado Assalariado por Hora;
* Alberto Guambe — Empregado Comissionista;
* Cristino Nhambombe — Empregado Comissionista Assalariado.

---

# 🔐 Validação de Dados

O sistema possui validações para impedir valores inválidos, como:

* Salários negativos;
* Horas de trabalho menores que zero ou superiores ao limite permitido;
* Percentagens de comissão inválidas;
* Valores de vendas negativos.

Quando uma regra é violada, o sistema lança exceções do tipo `IllegalArgumentException`.

---

# 🚀 Possíveis Melhorias Futuras

* Implementação de entrada de dados pelo utilizador utilizando `Scanner`;
* Armazenamento dos empregados utilizando `ArrayList`;
* Persistência dos dados em base de dados PostgreSQL;
* Criação de interface gráfica utilizando JavaFX;
* Implementação de relatórios salariais;
* Exportação de dados para ficheiros PDF ou Excel.

---

# 👨‍💻 Autor

Projeto desenvolvido para fins de aprendizagem dos conceitos de Programação Orientada a Objetos na linguagem Java.

---

# 📄 Licença

Este projeto pode ser utilizado livremente para fins académicos e educacionais.
