# ChefNow 🍳

Aplicação Android moderna para consulta de receitas, desenvolvida em Kotlin com Jetpack Compose.

## 📱 Sobre o Projeto

ChefNow é uma aplicação móvel que permite aos utilizadores explorar receitas de forma simples e intuitiva. A aplicação consome dados de uma API externa de receitas e apresenta-os numa interface moderna com tema verde suave, remetendo para alimentação saudável.

**Projeto Académico** desenvolvido para demonstrar competências em desenvolvimento Android nativo.

## 🛠️ Tecnologias Utilizadas

### Linguagem & Framework
- **Kotlin** - Linguagem principal
- **Jetpack Compose** - UI toolkit moderno e declarativo
- **Material Design 3** - Sistema de design

### Arquitetura
- **MVVM (Model-View-ViewModel)** - Padrão arquitetural
- **Repository Pattern** - Camada de abstração de dados
- **StateFlow** - Gestão de estado reativo

### Bibliotecas
| Biblioteca | Versão | Utilização |
|------------|--------|------------|
| OkHttp3 | 4.12.0 | Cliente HTTP para chamadas à API |
| Gson | 2.10.1 | Serialização/Deserialização JSON |
| Glide | 4.16.0 | Carregamento e cache de imagens |
| Navigation Compose | 2.9.0 | Navegação entre ecrãs |
| ViewModel Compose | 2.10.0 | Gestão de estado e ciclo de vida |
| Coroutines | 1.8.1 | Programação assíncrona |

## 🏗️ Estrutura do Projeto

```
com.example.chefnow/
├── data/
│   ├── model/              # Data classes
│   │   ├── Receita.kt
│   │   ├── ReceitaResponse.kt
│   │   └── IngredientesBase.kt
│   ├── network/            # Camada de rede
│   │   ├── ApiService.kt
│   │   └── ApiConstants.kt
│   └── repository/         # Repositórios
│       └── ReceitasRepository.kt
├── ui/
│   ├── components/         # Componentes reutilizáveis
│   │   ├── SearchBar.kt
│   │   ├── ReceitaCard.kt
│   │   ├── ImageCarousel.kt
│   │   ├── GlideImage.kt
│   │   └── LoadingAndError.kt
│   ├── navigation/         # Navegação
│   │   └── Navigation.kt
│   ├── screens/            # Ecrãs principais
│   │   ├── ReceitasScreen.kt
│   │   └── ReceitaDetailScreen.kt
│   ├── theme/              # Tema e cores
│   │   ├── Color.kt
│   │   ├── Theme.kt
│   │   └── Type.kt
│   └── viewmodel/          # ViewModels
│       └── ReceitasViewModel.kt
└── MainActivity.kt
```

## 🎨 Design

### Paleta de Cores
A aplicação utiliza uma paleta de cores verdes suaves inspirada em alimentação saudável:

- **Forest Green** `#4A7C59` - Cor primária
- **Sage Green** `#9CAF88` - Cor secundária
- **Mint Green** `#B8D4A8` - Acentos
- **Pale Green** `#F4F9F2` - Background

### Funcionalidades UI
- Carrossel de imagens com destaques
- Cards de receitas com imagens
- Barra de pesquisa com filtragem em tempo real
- Navegação fluida entre ecrãs
- Suporte a modo claro e escuro

## 🌐 API

A aplicação consome a [API de Receitas](https://api-receitas-pi.vercel.app) desenvolvida por [Denilson Rabelo](https://github.com/DenilsonRabelo/API-Receitas).

### Endpoints Utilizados
- `GET /receitas/todas` - Lista todas as receitas
- `GET /receitas/descricao?descricao={termo}` - Pesquisa por descrição

## 📋 Funcionalidades

- [x] Lista de receitas com imagens
- [x] Carrossel de destaques
- [x] Pesquisa por nome/ingredientes
- [x] Filtragem local em tempo real
- [x] Detalhes completos da receita
- [x] Ingredientes formatados
- [x] Modo de preparo passo a passo
- [x] Estados de loading e erro
- [x] Placeholder personalizado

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

