# 🐾 Sistema de Cadastro de Pets

Sistema de gerenciamento de pets desenvolvido em Java, com persistência em arquivos `.txt`.

## 📋 Funcionalidades

- Cadastrar um novo pet
- Alterar os dados de um pet cadastrado
- Deletar um pet cadastrado
- Listar todos os pets cadastrados
- Buscar pets por filtros (nome, sexo, idade, peso, raça, endereço)

## 🛠️ Tecnologias utilizadas

- Java 17
- Orientação a Objetos
- Persistência em arquivos `.txt`

## 📁 Estrutura do projeto

src/
├── application/     # Classe Main
├── entities/        # Classe Pet
├── enums/           # Enums Tipo e Sexo
├── exceptions/      # Exceções customizadas
├── services/        # Regras de negócio
├── ui/              # Interface com o usuário
└── util/            # Constantes

## 🚀 Como rodar o projeto

1. Clone o repositório:
```bash
git clone https://github.com/seu-usuario/seu-repositorio.git
```

2. Certifique-se de que o arquivo `formulario.txt` está na raiz do projeto

3. Compile e execute a classe `Main.java`

## 📌 Regras de negócio

- O pet deve ter nome e sobrenome obrigatoriamente
- O nome não pode conter caracteres especiais ou números
- O tipo e sexo do pet são definidos por Enum
- O peso deve estar entre 0.5kg e 60kg
- A idade não pode ser maior que 20 anos
- A raça não pode conter números ou caracteres especiais
- Campos não informados são preenchidos com `NAO INFORMADO`

## 👨‍💻 Autor

Feito por Guilherme Menegotto 
[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=flat&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/guilhermemenegotto/)
