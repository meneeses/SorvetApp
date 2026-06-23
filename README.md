# 🍦 SorvetApp

O **SorvetApp** é um aplicativo Android moderno desenvolvido para gerenciamento de catálogos de sorveterias e gelaterias. Ele permite que os administradores gerenciem produtos (sorvetes, açaís, milkshakes) de forma eficiente, com suporte a diferentes tamanhos, categorias e status de disponibilidade.

## 🚀 Funcionalidades

- **Catálogo Completo:** Visualização de produtos organizados por categorias.
- **Gestão de Produtos:** Adição, edição e exclusão de itens com detalhes como:
  - Nome e Descrição.
  - Categoria (Gelato, Sorvete, Açaí, etc).
  - Preços variados por tamanho (P, M, G).
  - Status de disponibilidade e destaque (promoção).
- **Tela de Comunidade:** Espaço para interação ou novidades sobre os produtos.
- **Destaques:** Seção dedicada para produtos em promoção ou recomendados.
- **Banco de Dados Local:** Persistência de dados offline para garantir que o catálogo esteja sempre acessível.

## 🛠️ Tecnologias Utilizadas

Este projeto foi construído com as melhores práticas de desenvolvimento Android moderno:

- **[Kotlin](https://kotlinlang.org/):** Linguagem principal do projeto.
- **[Jetpack Compose](https://developer.android.com/jetpack/compose):** Toolkit moderno para construção de interfaces nativas.
- **[Room Database](https://developer.android.com/training/data-storage/room):** Camada de persistência sobre o SQLite para salvamento local.
- **[ViewModel & StateFlow](https://developer.android.com/topic/libraries/architecture/viewmodel):** Gerenciamento de estado da UI de forma reativa.
- **[Navigation Compose](https://developer.android.com/jetpack/compose/navigation):** Navegação entre telas de forma fluida.
- **[Material Design 3](https://m3.material.io/):** Design system atualizado para uma experiência de usuário elegante.

## 📁 Estrutura do Projeto

```text
com.joao.sorvetapp/
├── data/           # Modelos de dados, Room Database e DAOs
├── ui/
│   ├── components/ # Componentes reutilizáveis (ProductCard, etc)
│   ├── screens/    # Telas do aplicativo (Home, Add, Edit, List)
│   └── theme/      # Definições de cores (PinkPrimary), fontes e formas
└── viewmodel/      # Lógica de negócio e ponte entre UI e Dados
```

## 📸 Screenshots

*(Espaço reservado para imagens do app)*
<table>
  <tr>
    <td><img src="https://via.placeholder.com/200x400?text=Home" width="200"></td>
    <td><img src="https://via.placeholder.com/200x400?text=Lista+Produtos" width="200"></td>
    <td><img src="https://via.placeholder.com/200x400?text=Edição" width="200"></td>
  </tr>
</table>

## 🏁 Como Começar

1. Clone o repositório:
   ```bash
   git clone https://github.com/seu-usuario/sorvetapp.git
   ```
2. Abra o projeto no **Android Studio (Iguana ou superior)**.
3. Sincronize o Gradle.
4. Execute o app em um emulador ou dispositivo físico com Android 8.0 (API 26) ou superior.

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

---
Desenvolvido com ❤️ por [João](https://github.com/seu-usuario)
