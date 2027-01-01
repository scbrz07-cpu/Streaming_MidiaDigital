# 🎧 Sistema de Streaming e Biblioteca de Mídia (Java POO)

Aplicação de console desenvolvida em **Java** que simula o funcionamento de um player de mídia e gerenciamento de playlists. O projeto foi construído para praticar **Interfaces**, **Abstração**, **Polimorfismo**, encapsulamento de coleções (`ArrayList`) e controle seguro de estado (`null`) para prevenir `NullPointerException`.

---

## 🚀 Funcionalidades

- **Criação de Playlist Personalizada:** O usuário define o nome da sua playlist ao iniciar o sistema.
- **Cadastro de Mídias:** Adição de **Músicas** (com título, duração e artista) e **Podcasts** (com título, duração e apresentador) na mesma playlist.
- **Reprodução por Título:** Busca interativa (ignorando maiúsculas e minúsculas) que inicia a reprodução da mídia e atualiza o estado de *Tocando Agora*.
- **Monitoramento de "Tocando Agora":** Exibe os detalhes da mídia em execução no momento ou informa de forma segura caso nenhuma faixa tenha sido iniciada.
- **Listagem e Duração Total:** Exibe todas as mídias adicionadas com seus respectivos formatos e calcula o tempo total acumulado da playlist em segundos.

---

## 🧠 Conceitos de POO Aplicados

- **Interfaces (`Reproduzivel`):** Define o contrato obrigatório (`reproduzir()` e `getDetalhes()`) que qualquer mídia reproduzível do sistema deve cumprir.
- **Abstração (`Midia`):** Classe abstrata que implementa `Reproduzivel` e centraliza atributos comuns (`titulo` e `duracaoSegundos`), delegando o comportamento específico às subclasses.
- **Herança e Polimorfismo (`Musica` e `PodCast`):** Subclasses que herdam de `Midia`, sobrescrevem (`@Override`) os métodos da interface com comportamentos distintos e convivem juntas na mesma lista `ArrayList<Midia>`.
- **Encapsulamento e Composição (`Playlist`):** A classe `Playlist` gerencia internamente sua coleção `ArrayList<Midia>` sem expor a estrutura diretamente à classe `Main`.
- **Tratamento Seguro de `null`:** Controle de estado através do atributo `midiaAtual` (inicializado como `null`), garantindo checagens antes do acesso para evitar `NullPointerException`.

---

## 📂 Estrutura do Projeto

```text
src/
 ├── Reproduzivel.java   # Interface com o contrato de reprodução e detalhes
 ├── Midia.java          # Classe abstrata base para os tipos de mídia
 ├── Musica.java         # Subclasse de Midia (adiciona artista e formato de música)
 ├── PodCast.java        # Subclasse de Midia (adiciona apresentador e formato de episódio)
 ├── Playlist.java       # Gerencia a lista de mídias, reprodução atual e tempo total
 └── Main.java           # Interface interativa via terminal usando Scanner
