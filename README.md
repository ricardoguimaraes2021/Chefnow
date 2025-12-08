<p align="center">
  <img src="chefnow_logo.png" alt="ChefNow Logo" width="200"/>
</p>

<h1 align="center">ChefNow 🍳</h1>

<p align="center">
  <strong>Aplicação Android moderna para consulta de receitas</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android"/>
  <img src="https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin"/>
  <img src="https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose"/>
  <img src="https://img.shields.io/badge/Hilt-FF6F00?style=for-the-badge&logo=android&logoColor=white" alt="Hilt"/>
</p>

---

## 📱 Sobre o Projeto

**ChefNow** é uma aplicação móvel que permite aos utilizadores explorar receitas de forma simples e intuitiva. A aplicação consome dados de uma API externa de receitas e apresenta-os numa interface moderna com tema verde suave, remetendo para alimentação saudável.

**Projeto Académico** desenvolvido para demonstrar competências em desenvolvimento Android nativo com Clean Architecture.

## ✨ Funcionalidades

- 🔍 **Pesquisa de Receitas** - Encontra receitas por nome ou ingredientes
- 🏷️ **Filtros por Categoria** - Filtra por doce, salgado ou agridoce
- 🎠 **Carrossel de Destaques** - Visualiza receitas em destaque
- 📖 **Detalhes Completos** - Ingredientes formatados e modo de preparo passo a passo
- 🌙 **Tema Claro/Escuro** - Suporte a modo de cor do sistema
- ⚡ **Carregamento Rápido** - Interface responsiva com estados de loading

## 📸 Screenshots

<p align="center">
  <img src="screenshots/01_splash.png" width="180" alt="Splash Screen"/>
  <img src="screenshots/02_home.png" width="180" alt="Ecrã Principal"/>
  <img src="screenshots/03_scroll.png" width="180" alt="Lista de Receitas"/>
  <img src="screenshots/04_details_doce.png" width="180" alt="Detalhes - Doce"/>
</p>

<p align="center">
  <img src="screenshots/05_details_agridoce.png" width="180" alt="Detalhes - Agridoce"/>
</p>

## 🛠️ Tecnologias

| Tecnologia | Descrição |
|------------|-----------|
| **Kotlin** | Linguagem de programação |
| **Jetpack Compose** | UI toolkit moderno |
| **Clean Architecture + MVVM** | Arquitetura em camadas |
| **Hilt** | Dependency Injection |
| **Retrofit** | HTTP Client |
| **Glide** | Image Loading |
| **Navigation Compose** | Navegação |
| **Kotlin Coroutines + Flow** | Programação assíncrona |

## 🏗️ Arquitetura

A aplicação segue a **Clean Architecture** combinada com **MVVM**, garantindo escalabilidade, testabilidade e separação de responsabilidades.

### Estrutura de Camadas

```
app/src/main/java/com/example/chefnow/
│
├── domain/                          # 🎯 DOMAIN LAYER (Kotlin Puro)
│   ├── model/                       # Modelos de domínio
│   │   └── Receita.kt               # Receita, IngredienteBase, ReceitasResult
│   │
│   ├── repository/                  # Interfaces de repositório
│   │   └── ReceitasRepository.kt
│   │
│   └── usecase/                     # Casos de uso (lógica de negócio)
│       ├── GetReceitasUseCase.kt
│       └── SearchReceitasUseCase.kt
│
├── data/                            # 📦 DATA LAYER
│   ├── remote/
│   │   ├── api/                     # Serviços de API
│   │   │   └── ReceitasApiService.kt
│   │   └── dto/                     # Data Transfer Objects
│   │       └── ReceitaDtos.kt       # DTOs + Mappers
│   │
│   └── repository/                  # Implementações de repositório
│       └── ReceitasRepositoryImpl.kt
│
├── di/                              # 💉 DEPENDENCY INJECTION
│   ├── NetworkModule.kt             # Retrofit, OkHttp
│   └── RepositoryModule.kt          # Binds Interface → Impl
│
├── ui/                              # 🎨 PRESENTATION LAYER
│   ├── navigation/                  # Navegação
│   │   ├── NavRoutes.kt
│   │   └── ChefnowNavHost.kt
│   │
│   ├── screens/
│   │   ├── ReceitasScreen.kt
│   │   └── ReceitaDetailScreen.kt
│   │
│   ├── components/                  # Componentes reutilizáveis
│   │   ├── SearchBar.kt
│   │   ├── ReceitaCard.kt
│   │   ├── ImageCarousel.kt
│   │   ├── GlideImage.kt
│   │   └── LoadingAndError.kt
│   │
│   ├── viewmodel/
│   │   └── ReceitasViewModel.kt
│   │
│   └── theme/                       # Material Design 3
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
│
├── util/                            # 🛠️ UTILITIES
│   ├── Constants.kt
│   └── Resource.kt                  # Wrapper para estados
│
├── ChefnowApplication.kt            # @HiltAndroidApp
└── MainActivity.kt                  # @AndroidEntryPoint
```

### Princípios Aplicados

#### 1. Separação de Camadas

| Camada | Responsabilidade | Dependências |
|--------|------------------|--------------|
| **Domain** | Lógica de negócio pura | Nenhuma (Kotlin puro) |
| **Data** | Acesso a dados | Domain |
| **Presentation** | UI e estado | Domain |

#### 2. Use Cases

Cada operação de negócio é encapsulada num Use Case com:
- Operador `invoke()` para chamada como função
- Retorno `Flow<Resource<T>>` para operações assíncronas
- Tratamento específico de `HttpException` e `IOException`

```kotlin
class GetReceitasUseCase @Inject constructor(
    private val repository: ReceitasRepository
) {
    operator fun invoke(page: Int, limit: Int): Flow<Resource<ReceitasResult>> = flow {
        emit(Resource.Loading())
        try {
            val result = repository.getTodasReceitas(page, limit)
            emit(Resource.Success(result))
        } catch (e: HttpException) {
            emit(Resource.Error("Erro de servidor: ${e.code()}"))
        } catch (e: IOException) {
            emit(Resource.Error("Verifique a sua ligação à internet"))
        }
    }
}
```

#### 3. DTOs vs Domain Models

- **DTOs**: Contêm anotações `@SerializedName`, nunca saem da camada Data
- **Domain Models**: Kotlin puro, usados em toda a aplicação
- **Mappers**: Funções de extensão para conversão (ex: `dto.toReceita()`)

#### 4. Repository Pattern

- **Interfaces** definidas no Domain
- **Implementações** no Data
- DI com `@Binds` para desacoplamento

#### 5. State Management

```kotlin
// Estado imutável
data class ReceitasUiState(
    val receitas: List<Receita> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val searchQuery: String = ""
)

// ViewModel processa Flows com .onEach
getReceitasUseCase(page)
    .onEach { result ->
        _uiState.value = when (result) {
            is Resource.Loading -> _uiState.value.copy(isLoading = true)
            is Resource.Success -> _uiState.value.copy(receitas = result.data.receitas)
            is Resource.Error -> _uiState.value.copy(errorMessage = result.message)
        }
    }
    .launchIn(viewModelScope)
```

### Fluxo de Dados

```
┌─────────────┐     ┌──────────────┐     ┌────────────┐     ┌──────────────┐
│   Screen    │────▶│  ViewModel   │────▶│  Use Case  │────▶│  Repository  │
│ (Composable)│◀────│  (StateFlow) │◀────│  (Flow)    │◀────│  (Interface) │
└─────────────┘     └──────────────┘     └────────────┘     └──────────────┘
                                                                    │
                                                                    ▼
                                                            ┌──────────────┐
                                                            │  Repository  │
                                                            │   (Impl)     │
                                                            └──────────────┘
                                                                    │
                                                                    ▼
                                                            ┌──────────────┐
                                                            │   Remote     │
                                                            │ (Retrofit)   │
                                                            └──────────────┘
```

## 🎨 Design

### Paleta de Cores
A aplicação utiliza uma paleta de cores verdes suaves inspirada em alimentação saudável:

- **Forest Green** `#4A7C59` - Cor primária
- **Sage Green** `#9CAF88` - Cor secundária
- **Mint Green** `#B8D4A8` - Acentos
- **Pale Green** `#F4F9F2` - Background

## 🌐 API

A aplicação consome a [API de Receitas](https://api-receitas-pi.vercel.app) desenvolvida por [Denilson Rabelo](https://github.com/DenilsonRabelo/API-Receitas).

### Endpoints Utilizados
- `GET /receitas/todas` - Lista todas as receitas
- `GET /receitas/descricao?descricao={termo}` - Pesquisa por descrição
- `GET /receitas/categoria?categoria={categoria}` - Pesquisa por categoria

## 🚀 Como Executar

### Pré-requisitos
- Android Studio Hedgehog ou superior
- JDK 11+
- Android SDK 24+ (minSdk)

### Passos

1. Clone o repositório:
```bash
git clone https://github.com/ricardoguimaraes2021/Chefnow.git
```

2. Abra o projeto no Android Studio

3. Sincronize as dependências Gradle

4. Execute a aplicação num emulador ou dispositivo físico

## 📁 Configuração do Projeto

| Propriedade | Valor |
|-------------|-------|
| minSdk | 24 |
| targetSdk | 36 |
| compileSdk | 36 |
| Kotlin | 2.0.21 |
| Gradle | 8.13.1 |

## 👨‍💻 Autor

**Ricardo Guimarães**
- GitHub: [@ricardoguimaraes2021](https://github.com/ricardoguimaraes2021)

## 📄 Licença

Este projeto foi desenvolvido para fins académicos.

## 🙏 Agradecimentos

- [Denilson Rabelo](https://github.com/DenilsonRabelo) pela API de Receitas
- Documentação oficial do [Android Developers](https://developer.android.com)
- Comunidade Kotlin e Jetpack Compose
