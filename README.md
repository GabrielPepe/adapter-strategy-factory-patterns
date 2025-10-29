# Sistema de Integração de APIs de Mídia Social

Sistema unificado de gerenciamento de redes sociais implementado com os padrões **Adapter** e **Strategy**.

## Objetivo

Desenvolver um sistema de publicação de conteúdo que integra múltiplas redes sociais através de uma interface unificada.

## Arquitetura

### Padrões Utilizados

- **Adapter Pattern**: Unifica interfaces incompatíveis das diferentes APIs
- **Strategy Pattern**: Permite troca dinâmica da plataforma de publicação
- **Factory Method**: Centraliza a criação dos adapters

### Componentes

#### APIs Simuladas

- `TwitterApi`, `InstagramApi`, `LinkedInApi`, `TikTokApi`

#### Adapters

- `ISocialMediaAdapter` (interface unificada)
- `TwitterAdapter`, `InstagramAdapter`, `LinkedInAdapter`, `TikTokAdapter`

#### Modelos de Dados

- `Conteudo`, `Publicacao`, `Estatisticas`
- Enums: `TipoConteudo`, `StatusPublicacao`, `TipoPlataforma`

#### Gerenciamento

- `SocialMediaAdapterFactory` (Factory Method)
- `GerenciadorMidiaSocial` (Strategy Pattern)
- `ConfiguracaoAmbiente`

## Diagrama de Classes

O diagrama abaixo ilustra a arquitetura do sistema, destacando a implementação dos padrões **Adapter**, **Strategy** e **Factory Method**:

![Diagrama de Classes - Padrões de Design](diagrama-adapter.drawio.png)

O diagrama mostra:

- **Interface `ISocialMediaAdapter`** como contrato unificado
- **Adapters** convertendo APIs específicas para a interface comum
- **Factory Method** centralizando a criação dos adapters
- **Strategy Pattern** no `GerenciadorMidiaSocial` para troca dinâmica de plataformas
- **Relacionamentos** entre todas as classes do sistema

## Funcionalidades

- Interface unificada para diferentes APIs de mídia social
- Publicação simultânea em múltiplas plataformas
- Validação específica de conteúdo por plataforma
- Sistema de estatísticas unificado
- Configuração por ambiente (desenvolvimento/produção)
- Troca dinâmica de estratégia de publicação

## Estrutura do Projeto

```
apis/
├── TwitterApi.java
├── InstagramApi.java
├── LinkedInApi.java
└── TikTokApi.java

adapters/
├── ISocialMediaAdapter.java
├── TwitterAdapter.java
├── InstagramAdapter.java
├── LinkedInAdapter.java
└── TikTokAdapter.java

models/
├── Conteudo.java
├── Publicacao.java
├── Estatisticas.java
├── TipoConteudo.java
├── StatusPublicacao.java
└── TipoPlataforma.java

management/
├── SocialMediaAdapterFactory.java
├── GerenciadorMidiaSocial.java
└── ConfiguracaoAmbiente.java
```

## Como Executar

```bash
javac *.java
java Main
```

## Exemplos de Uso

### Strategy Pattern

```java
GerenciadorMidiaSocial gerenciador = new GerenciadorMidiaSocial();
gerenciador.definirEstrategia(TipoPlataforma.TWITTER);

Conteudo conteudo = new Conteudo("001", "Mensagem de teste");
Publicacao publicacao = gerenciador.publicarConteudo(conteudo);
```

### Factory Method

```java
ISocialMediaAdapter adapter = SocialMediaAdapterFactory.criarAdapter("instagram");
Publicacao resultado = adapter.publicarConteudo(conteudo);
```

### Publicação Multi-plataforma

```java
gerenciador.adicionarPlataforma(TipoPlataforma.TWITTER);
gerenciador.adicionarPlataforma(TipoPlataforma.INSTAGRAM);
List<Publicacao> resultados = gerenciador.publicarEmTodasPlataformas(conteudo);
```

## Vantagens dos Padrões

**Adapter Pattern**

- Integra APIs com interfaces diferentes
- Mantém código cliente simples
- Facilita manutenção das integrações

**Strategy Pattern**

- Permite troca dinâmica de algoritmos
- Elimina condicionais complexas
- Facilita adição de novas estratégias

**Factory Method**

- Centraliza criação de objetos
- Configuração dinâmica
- Facilita testes e manutenção
