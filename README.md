<div align="center">

# 🦉 Owlter

**Mapeando riscos, salvando vidas com tecnologia.**

Plataforma colaborativa para monitorar desastres naturais, com alertas, abrigos e feedback da comunidade.

![React](https://img.shields.io/badge/React-19-61DAFB?logo=react&logoColor=black)
![Vite](https://img.shields.io/badge/Vite-6-646CFF?logo=vite&logoColor=white)
![Framer Motion](https://img.shields.io/badge/Framer%20Motion-12-0055FF?logo=framer&logoColor=white)
![Java](https://img.shields.io/badge/Java-Console-ED8B00?logo=openjdk&logoColor=white)
![MySQL](https://img.shields.io/badge/SQL-MySQL-4479A1?logo=mysql&logoColor=white)

</div>

---


## 📌 Sobre o projeto

Muitos desastres naturais se agravam pela falta de informação rápida e confiável. O **Owlter** propõe um sistema colaborativo em que as pessoas:

- recebem e publicam **alertas** de eventos como enchentes e deslizamentos, com localização e grau de severidade;
- consultam **abrigos** próximos;
- enviam **feedbacks** (comentário, mídia e avaliação) sobre alertas e abrigos;
- **confirmam ou negam** os relatos de outros usuários, ajudando a validar a informação.

A entrega reúne **três partes**:

| Parte | O que é | Tecnologias |
|---|---|---|
| 🌐 **OwlterSite** | Site institucional do projeto (Home com pitch, Sobre e FAQ) | React, Vite, React Router, Framer Motion |
| ☕ **OwlterJava** | Modelagem orientada a objetos e menu interativo no console | Java |
| 🗄️ **SQL** | Criação das tabelas (DDL) e exemplos de inserção, atualização e exclusão (DML) | SQL (sintaxe MySQL) |

> ℹ️ Cada parte funciona de forma independente: o app Java guarda os dados em memória e não se conecta ao banco, e o site é apresentação do projeto, sem integração com alertas reais.

---

## 🌐 OwlterSite

Site responsivo com transições animadas entre as páginas.

### Páginas

| Rota | Página | Conteúdo |
|---|---|---|
| `/` | Home | Mensagem principal, vídeo do pitch incorporado do YouTube e cards com os recursos da plataforma: alertas em tempo real, mapa interativo, comunidade colaborativa e feedback inteligente |
| `/sobre` | Sobre | Por que o projeto existe: prevenção de tragédias, fortalecimento da resposta local e redução de impactos sociais e ambientais |
| `/faq` | FAQ | Seis perguntas frequentes em formato de sanfona (o que é a plataforma, quem pode usar, de onde vêm as informações, custo e como contribuir) |

### Detalhes de interface

- Animações de entrada e saída de página com **Framer Motion**.
- Cabeçalho que troca de versão (logo escura/clara) ao rolar a página.
- Rolagem automática ao topo a cada mudança de rota.
- Cards animados com efeito de destaque ao passar o mouse.

### Como executar

Pré-requisito: [Node.js](https://nodejs.org/) 20 ou superior.

```bash
cd OwlterSite
npm install
npm run dev
```

Abra o endereço exibido no terminal (por padrão, `http://localhost:5173`).

| Comando | Descrição |
|---|---|
| `npm run dev` | Servidor de desenvolvimento |
| `npm run build` | Build de produção (pasta `dist`) |
| `npm run preview` | Visualiza o build localmente |
| `npm run lint` | Executa o ESLint |

---

## ☕ OwlterJava

Aplicação de console que implementa as regras do domínio em classes e as expõe em um menu interativo. Os dados ficam apenas em memória durante a execução.

### Menu

```text
Owlter
├── 1. Gerenciar usuário
│   ├── Cadastrar • Logar (telefone e senha) • Mostrar informações
│   ├── Trocar senha • Adicionar email • Remover email
│   └── Atualização geral de dados • Deslogar
├── 2. Gerenciar alertas
│   └── Postar • Excluir • Alterar • Listar • Detalhes
├── 3. Gerenciar feedbacks
│   ├── Postar • Excluir • Alterar • Checar informações
│   └── Up/downvote • Adicionar mídia • Remover mídia
└── 0. Sair
```

### Diagrama de classes

```mermaid
classDiagram
    class Usuario {
        -int idUsuario
        -String nomeUsuario
        -String telefoneUsuario
        -String senhaUsuario
        -LocalDate dataNascimento
        -String emailUsuario
        -String fotoPerfilUsuario
        +trocarSenha(senhaAtual, novaSenha)
        +validarMaioridade() boolean
        +login(telefone, senha) boolean
        +atualizarUsuarioCompleto(nome, email, telefone)
        +getResumoContato() String
    }
    class Categoria {
        -int idCategoria
        -String nomeCategoria
        -String descricaoPadraoCategoria
        +getResumoCategoria() String
    }
    class Alerta {
        -int idAlerta
        -double latitudeAlerta
        -double longitudeAlerta
        -int severidadeAlerta
        -String descricaoAlerta
        -boolean isAtivo
        +setPosicao(latitude, longitude)
        +excluirAlerta()
        +excluirDescicao()
        +getResumoAlerta() String
    }
    class Abrigo {
        -int idAbrigo
        -String nomeAbrigo
        -String descricaoAbrigo
        -String contatoAbrigo
        -double latitudeAbrigo
        -double longitudeAbrigo
        +getResumoAbrigo() String
    }
    class Feedback {
        -int idFeedback
        -String comentarioFeedback
        -String midiaFeedback
        -int ratingFeedback
        -boolean isAtivo
        +adicionarMidia(midia)
        +excluirMidia()
        +excluirFeedback()
        +getResumoFeedback() String
    }
    class Voto {
        -int idVoto
        +upvote()
        +downvote()
    }

    Usuario "1" --> "0..*" Alerta : cria
    Usuario "1" --> "0..*" Feedback : escreve
    Usuario "1" --> "0..*" Voto : registra
    Categoria "1" --> "0..*" Alerta : classifica
    Alerta "1" --> "0..*" Feedback : recebe
    Abrigo "1" --> "0..*" Feedback : recebe
    Feedback "1" --> "0..*" Voto : recebe
```

### Como executar

Pré-requisito: JDK 8 ou superior.

Pela linha de comando, a partir da pasta `OwlterJava`:

```bash
javac -encoding UTF-8 -d out model/*.java app/*.java
java -cp out app.Menu
```

Ou abra a pasta `OwlterJava` em uma IDE (IntelliJ, Eclipse ou VS Code) e execute a classe `app.Menu`.

---

## 🗄️ Banco de dados

Script `DDL e DML Owlter.sql`, com sintaxe MySQL. Ele cria o banco `Owlter`, seis tabelas e dados de exemplo para demonstrar `INSERT`, `UPDATE` e `DELETE`.

### Modelo relacional

```mermaid
erDiagram
    TB_USUARIOS ||--o{ TB_ALERTAS : cria
    TB_CATEGORIAS ||--o{ TB_ALERTAS : classifica
    TB_USUARIOS ||--o{ TB_FEEDBACKS : escreve
    TB_ALERTAS |o--o{ TB_FEEDBACKS : recebe
    TB_ABRIGOS |o--o{ TB_FEEDBACKS : recebe
    TB_USUARIOS ||--o{ TB_VOTOS : registra
    TB_FEEDBACKS ||--o{ TB_VOTOS : recebe

    TB_USUARIOS {
        int id_usuario PK
        string nm_usuario
        string nr_telefone
        string ds_senha
        date dt_nascimento
        string ds_email UK
        string ds_foto_perfil
    }
    TB_CATEGORIAS {
        int id_categoria PK
        string nm_categoria
        text ds_descricao_padrao
    }
    TB_ABRIGOS {
        int id_abrigo PK
        string nm_abrigo
        text ds_descricao
        string ds_contato
        decimal vl_longitude
        decimal vl_latitude
    }
    TB_ALERTAS {
        int id_alerta PK
        int id_usuario FK
        int id_categoria FK
        decimal vl_latitude
        decimal vl_longitude
        int ds_severidade
        text ds_descricao
    }
    TB_FEEDBACKS {
        int id_feedback PK
        int id_usuario FK
        int id_alerta FK
        int id_abrigo FK
        text ds_comentario
        string ds_midia
        int nr_rating
    }
    TB_VOTOS {
        int id_voto PK
        int id_usuario FK
        int id_feedback FK
        enum vl_voto
    }
```

### Regras de integridade

- `ds_email` é único em `tb_usuarios`.
- `ds_severidade` (alertas) e `nr_rating` (feedbacks) aceitam valores de **1 a 5** (`CHECK`).
- `vl_voto` aceita apenas `confirmar` ou `negar` (`ENUM`).
- Um feedback pode se referir a um alerta **ou** a um abrigo (`id_alerta` e `id_abrigo` são opcionais).
- Coordenadas usam `DECIMAL(10,7)`.

### Como executar

No MySQL (Workbench, DBeaver ou terminal):

```bash
mysql -u <usuario> -p < "SQL/DDL e DML Owlter.sql"
```

---

## 📁 Estrutura da entrega

```text
Entrega/
├── Java/
│   ├── OwlterJava/
│   │   ├── app/Menu.java                  # menu interativo (main)
│   │   └── model/                         # Abrigo, Alerta, Categoria, Feedback, Usuario, Voto
│   └── UML Owlter.png                     # diagrama de classes
├── OwlterSite/                            # site React + Vite
│   ├── public/
│   └── src/
│       ├── assets/images/
│       ├── components/                    # Header, Footer, InfoCard
│       ├── pages/                         # Home, Sobre, FAQ
│       ├── App.jsx                        # rotas e transições
│       └── main.jsx
├── SQL/
│   ├── DDL e DML Owlter.sql               # criação das tabelas e exemplos de DML
│   └── ER Owlter.png                      # diagrama entidade-relacionamento
└── Pitch + Instruções.txt
```

---

## 🛠️ Tecnologias

| Área | Tecnologias |
|---|---|
| Site | React 19, Vite 6, React Router DOM 7, Framer Motion 12, ESLint 9 |
| Aplicação de console | Java (`java.time`, `java.util`) |
| Banco de dados | SQL com sintaxe MySQL |
| Modelagem | Diagrama de classes (UML) e diagrama entidade-relacionamento |

---

## 🔮 Próximos passos

- Integrar o app Java ao banco de dados (JDBC) em vez de manter os dados em memória.
- Criar uma API e conectar o site aos alertas e abrigos.
- Implementar o mapa interativo e as notificações em tempo real descritos na Home.
- Armazenar senhas com hash em vez de texto puro.

