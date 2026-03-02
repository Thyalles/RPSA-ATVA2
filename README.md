# Pesquisa de Padrões de Projeto Estruturais

## Pesquisa Teórica

O foco destes padrões é explicar como montar objetos e classes em estruturas maiores, mantendo-as flexíveis e eficientes.

### 1. Adapter
* **Problemas que resolve:**
  Resolve a incompatibilidade entre interfaces. É comum quando você precisa integrar uma biblioteca de terceiros ou um sistema legado ao seu código moderno, mas as assinaturas dos métodos não coincidem. Ele evita que você tenha que alterar o código original (que muitas vezes é inacessível).
* **Como resolve:**
  Ele cria uma classe intermediária (o adaptador) que atua como um tradutor. O cliente chama métodos na interface do adaptador, que por sua vez converte esses pedidos em chamadas que o objeto original (incompatível) consegue entender.
* **Componentes de Implementação:**
  - Cliente: Contém a lógica de negócio.
  - Interface do Cliente (Target): O protocolo que o cliente espera usar.
  - Adaptador: A classe que implementa a interface do cliente e envolve o objeto incompatível.
  - Adaptado (Adaptee): A classe que precisa de adaptação para funcionar no novo contexto.

### 2. Bridge
* **Problemas que resolve:**
  Resolve a "explosão de classes" em hierarquias que crescem em múltiplas dimensões independentes. Por exemplo, se você tem classes de Forma (Círculo, Quadrado) e Cor (Vermelho, Azul), a herança simples exigiria criar CirculoVermelho, CirculoAzul, etc.
* **Como resolve:**
  O padrão propõe a separação entre a Abstração (lógica de alto nível) e a Implementação (detalhes de plataforma). Em vez de herança, utiliza-se a composição: a Abstração contém uma referência para um objeto de Implementação.
* **Componentes de Implementação:**
  - Abstração: Define a interface de controle.
  - Abstração Refinada: Extensões da interface de controle.
  - Implementador: Interface comum para todas as implementações concretas.
  - Implementador Concreto: O código específico de detalhe.

### 3. Composite
* **Problemas que resolve:**
  É utilizado quando o modelo de negócio pode ser representado como uma árvore (estruturas parte-todo). Ele resolve a dificuldade de tratar objetos individuais e grupos de objetos (recipientes) de forma uniforme.
* **Como resolve:**
  Define uma interface comum para todos os elementos da árvore. Tanto os itens finais ("Folhas") quanto os agrupamentos ("Compostos") implementam essa interface. O cliente interage com a árvore sem precisar saber se está lidando com um objeto simples ou uma estrutura inteira.
* **Componentes de Implementação:**
  - Componente: Interface comum para folhas e recipientes.
  - Folha (Leaf): Elemento básico que realiza o trabalho.
  - Composto (Composite): Elemento que armazena filhos e delega o trabalho a eles.

### 4. Decorator
* **Problemas que resolve:**
  Resolve a rigidez da herança para adicionar funcionalidades. Se você quiser adicionar comportamentos a um objeto em tempo de execução sem afetar outros objetos da mesma classe, a herança exigiria a criação de muitas subclasses para cada combinação de funções.
* **Como resolve:**
  Utiliza "invólucros" (wrappers). O objeto original é colocado dentro de um objeto decorador que possui a mesma interface. O decorador executa sua lógica extra e então passa a chamada para o objeto que ele está envolvendo.
* **Componentes de Implementação:**
  - Componente: Interface do objeto original.
  - Componente Concreto: A classe base que receberá novas funções.
  - Decorador Base: Classe que mantém a referência ao componente original.
  - Decoradores Concretos: Implementam os comportamentos adicionais.

### 5. Facade
* **Problemas que resolve:**
  Resolve a complexidade de interagir com sistemas extensos ou bibliotecas complexas. Frequentemente, para realizar uma tarefa simples, o cliente precisa instanciar diversas classes e chamar métodos em uma ordem específica.
* **Como resolve:**
  Fornece uma interface simplificada e única para um subsistema complexo. A Fachada não esconde o sistema totalmente, mas oferece um "atalho" para as funcionalidades mais comuns, reduzindo o acoplamento entre o cliente e o subsistema.
* **Componentes de Implementação:**
  - Fachada (Facade): Provê acesso simplificado a recursos específicos.
  - Classes de Subsistema: O conjunto de classes que compõem a lógica complexa interna.

### 6. Flyweight
* **Problemas que resolve:**
  Resolve problemas de alto consumo de memória RAM. É útil quando a aplicação precisa criar uma quantidade massiva de objetos similares (ex: milhões de árvores em um jogo ou caracteres em um documento).
* **Como resolve:**
  Divide o estado do objeto em Intrínseco (estado constante e compartilhado) e Extrínseco (estado contextual e único). O estado intrínseco fica armazenado em um único objeto compartilhado (o Flyweight), economizando memória.
* **Componentes de Implementação:**
  - Flyweight: Contém a parte compartilhada do estado.
  - Flyweight Factory: Gerencia a criação e o cache de objetos flyweight.
  - Contexto: Contém o estado extrínseco que varia para cada instância.

### 5. Proxy
* **Problemas que resolve:**
  Resolve a necessidade de controlar o acesso a um objeto real. Isso pode ser necessário para segurança (Proxy de Proteção), carregamento tardio/lazy loading (Proxy Virtual) ou log de operações (Proxy de Log).
* **Como resolve:**
  Cria-se um objeto substituto (Proxy) que implementa a mesma interface do objeto real. O Proxy intercepta as chamadas, realiza suas tarefas de controle e, se necessário, repassa a solicitação para o objeto de serviço real.
* **Componentes de Implementação:**
  - Interface do Serviço: Define o contrato comum.
  - Serviço Real: A classe que contém a lógica de negócio pesada ou sensível.
  - Proxy: Controla o acesso ao serviço real.
---
