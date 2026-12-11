# Livro de Receitas

App Android desenvolvido para a **Prova Final de Programação Mobile 1** (Engenharia de Software, 6º semestre).
É a evolução do projeto da Parcial (Views XML) para **Jetpack Compose**.

## Objetivo

Um livro de receitas simples: o usuário vê a lista de receitas, abre uma delas para ver
ingredientes e modo de preparo e marca a receita como **concluída** depois de prepará-la.
As receitas concluídas aparecem com o selo "✓ Concluída" e também numa tela própria.

## Segredos e dados sensíveis

O app **não usa chaves de API, senhas nem acesso à rede**. Os dados vêm do arquivo local
`app/src/main/assets/receitas.json`. Não há nada sensível no repositório, no histórico do git
nem no Logcat (o app não escreve logs). Por precaução, o `secrets.properties` está no `.gitignore`.

## Telas

Todas as telas são *composables* dentro de uma **Activity única** (`MainActivity`).

| Tela | Composable | O que tem |
|---|---|---|
| Lista de receitas | `ListaReceitasScreen` | `TopAppBar` com o botão "Concluídas" + `LazyColumn` de cards (foto, nome, tempo, quantidade de ingredientes e selo de concluída) |
| Detalhe da receita | `DetalheReceitaScreen` | `LazyColumn` com foto, ingredientes, modo de preparo, card de dica (opcional) e checkbox "Receita concluída" |
| Concluídas | `ConcluidasScreen` | `LazyColumn` só com as receitas concluídas; mostra mensagem quando a lista está vazia |

## Como os requisitos da Prova Final foram atendidos

- **3 telas conectadas, 100% Jetpack Compose:** lista, detalhe e concluídas, sem nenhum layout XML (`ui/screens/`).
- **`LazyColumn`:** as três telas usam `items(..., key = { it.id })` com chave estável.
- **`ViewModel`:** `ReceitasViewModel` guarda o estado da UI (`StateFlow<ReceitasUiState>`) e as ações (`carregar`, `alternarConcluida`). `NavegacaoViewModel` guarda a pilha de telas, que sobrevive à rotação.
- **Corrotinas:** `ReceitasViewModel.carregar()` usa `viewModelScope.launch`; `ReceitasRepository` lê o arquivo com `suspend` + `withContext(Dispatchers.IO)`. O `CancellationException` é repassado, nunca engolido.
- **Feedback para cada estado:** `ReceitasUiState` é uma `sealed interface` com **Carregando** (indicador de progresso), **Erro** (mensagem + botão "Tentar novamente"), **Vazio** (mensagem) e **Sucesso** (lista). O `when` das telas trata os quatro casos.
- **Navigation 3 em Activity única:** `NavDisplay` + `NavEntry` em `MainActivity`; as rotas são a `sealed class AppRoute` (`Lista`, `Detalhe(receitaId)`, `Concluidas`).
- **Valores opcionais:** `Receita.dica: String?` e `Receita.imagem: String?`. A dica é exibida com `receita.dica?.let { ... }`; a imagem passa por `imagemRes: Int?`; e `find { ... }` retorna `Receita?` (se for `null`, aparece "Receita não encontrada").
- **`kotlinx.serialization`:** `Receita` e `Ingrediente` são `@Serializable`; `ReceitasRepository` desserializa com `Json { ignoreUnknownKeys = true }.decodeFromString<List<Receita>>(texto)`.
- **Dados em JSON local:** `assets/receitas.json` (sem API nem banco de dados).
- **Data classes imutáveis:** `Receita` valida os dados no `init` com `require`; para marcar como concluída é criada uma cópia com `copy(concluida = ...)`.

## Como rodar

**Pré-requisitos:** Android Studio recente (compatível com Android Gradle Plugin 9.3) e Android SDK 37 instalado.
Use o JDK 17 ou superior (recomendado o 21) como **Gradle JDK**, em *Settings → Build Tools → Gradle*.
Na primeira vez o Gradle baixa as dependências, então é preciso ter internet.

1. Clone o repositório:
   ```bash
   git clone https://github.com/DaviTunes/livro-de-receitas.git
   ```
2. No Android Studio: **File → Open** e selecione a pasta do projeto.
3. Aguarde o **Gradle Sync** terminar.
4. Escolha um emulador (Android 7.0 / API 24 ou superior) ou um celular com depuração USB ativada e clique em **Run**.

Também é possível gerar o APK pela linha de comando:

```bash
./gradlew assembleDebug
```

O APK fica em `app/build/outputs/apk/debug/app-debug.apk`. Não é necessário criar nenhum arquivo de segredos para compilar ou rodar.

## Como testar o fluxo

1. Ao abrir o app aparece o indicador de carregamento (cerca de 0,8 s) e depois a lista com 6 receitas.
2. Toque em **Bolo de Cenoura**: o detalhe abre com ingredientes, passos e a dica.
3. Marque **Receita concluída**: o status muda para a mensagem verde.
4. Volte: o card do bolo mostra **✓ Concluída**. Toque em **Concluídas** na barra: o bolo está na lista.
5. Abra **Pão de Queijo**: essa receita não tem dica, então a seção "Dica" não aparece.
6. Gire a tela num detalhe: a tela e o estado se mantêm.

### Como ver os estados Erro e Vazio

Em `app/src/main/assets/receitas.json`:

- **Vazio:** troque o conteúdo por `[]` e rode o app.
- **Erro:** quebre o JSON (apague uma vírgula) ou use `"tempoPreparoMinutos": 0` e rode. O botão "Tentar novamente" recarrega.
- Também dá para ver o estado vazio na tela **Concluídas** antes de concluir qualquer receita.

Depois restaure o arquivo original.

## Bibliotecas usadas

| Biblioteca | Para quê |
|---|---|
| Jetpack Compose (BOM) + Material 3 | Interface (`Scaffold`, `TopAppBar`, `Card`, `LazyColumn`, `Checkbox`) |
| `androidx.activity-compose` | `setContent` e `enableEdgeToEdge()` |
| `androidx.navigation3` (`runtime` e `ui`) | Navegação entre as telas (`NavDisplay`) |
| `androidx.lifecycle` (`viewmodel-compose`, `runtime-compose`) | `ViewModel` e `collectAsStateWithLifecycle` |
| `kotlinx-serialization-json` | Converter o JSON em objetos |
| `androidx.core-ktx` | Extensões do AndroidX |

`junit`, `androidx.test.ext:junit` e `espresso-core` vieram do template do Android Studio e não são usadas diretamente pelo app.

## Estrutura

```
app/src/main/
├── assets/receitas.json               # Dados das receitas
├── java/com/example/prova_parcial_mobile/
│   ├── MainActivity.kt                # Activity única + NavDisplay (Navigation 3)
│   ├── data/ReceitasRepository.kt     # Leitura do JSON (corrotina + serialization)
│   ├── model/
│   │   ├── Ingrediente.kt
│   │   ├── Receita.kt
│   │   └── ReceitaImagens.kt          # Nome da imagem -> R.drawable
│   ├── navigation/AppRoute.kt         # Rotas
│   ├── viewmodel/
│   │   ├── ReceitasViewModel.kt
│   │   ├── ReceitasUiState.kt         # Carregando / Erro / Vazio / Sucesso
│   │   └── NavegacaoViewModel.kt
│   └── ui/
│       ├── theme/Theme.kt
│       ├── components/                # CardReceita e telas de estado
│       └── screens/                   # Lista, Detalhe e Concluídas
└── res/
    ├── drawable-nodpi/                # Fotos das receitas (.jpg)
    └── values/                        # Textos e tema da janela
```

## Imagens

As fotos ficam em `res/drawable-nodpi/` e são ligadas a cada receita pelo campo `imagem` do
`receitas.json` (nome do arquivo sem a extensão). Foram reduzidas para no máximo 600 px para
manter o app e o repositório leves, e são usadas apenas para fins acadêmicos.
