# Sistema Acadêmico -- Projeto Final de Arquitetura de Sistemas
Este projeto implementa um sistema acadêmico em Java seguindo
uma adaptação do padrão MVC clássico, utilizando boas práticas de
arquitetura, abstração e separação de responsabilidades. 
O sistema contempla entidades como Aluno, Disciplina, Biblioteca,
Reserva de Livro e Matrícula em Disciplina, oferecendo operações 
completas para gerenciamento via console.


## Arquitetura Geral
A solução segue uma adaptação do padrão MVC clássico:
**Model**: Responsável pela regra de negócio e representação dos 
dados. Inclui entidades, regras de negócio, armazenamento, 
factories e api clients.

**View**: A interface com o usuário é feita via console,
seguindo contratos definidos em interfaces.

**Controller**: Responsável por receber comandos da View e 
chamar a camada de Serviço.

A adaptação do MVC Clássico acontece com a View utilizando 
informações vindas diretamente da model, portanto seguindo 
um fluxo View -> Controller -> Model -> View.


## Padrões de Projeto Adotados
-   MVC Clássico Adaptado
-   Repository em memória
-   Abstração por interfaces


## Decisões de Design
-   Armazenamento em memória
    O projeto não exige persistência real, então optou-se por 
    estruturas simples (como listas) para manter o foco na arquitetura.
-   Controllers minimalistas
    Controllers não contêm lógica de negócio. Toda lógica é concentrada 
    em services, garantindo respeito ao MVC clássico e à sua adaptação 
    utilizada no projeto.
-   Camada Service centralizando regras de negócio
    Tudo é abstraído por contratos. Isso torna a arquitetura extensível 
    e fácil de evoluir.
-   API Clients simulados para modularidade
    Foram criados para representar módulos externos ou funcionalidades 
    complementares. Mesmo que a implementação seja interna, esse padrão 
    deixa o sistema preparado para uma arquitetura distribuída futura.


## Como Executar
1.  Instale Java 17+ e Maven 3.8+
2.  Acesse a pasta `demo`
3.  Execute:

```{=html}
<!-- -->
```
    mvn clean package
    mvn exec:java -Dexec.mainClass="com.example.MiniProjeto.App"


## Cristo é o Senhor