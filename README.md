<h1>📝 Cliente PHP para Consumo de Web Service Spring Boot</h1>
<br><br>
<h3>📋 Descrição do Projeto</h3>


liente PHP desenvolvido para consumir uma API REST de calculadora implementada em Spring Boot, como parte das atividades da disciplina de Sistemas Distribuídos. Este projeto demonstra a comunicação entre sistemas heterogêneos (Java/Spring Boot e PHP) em um ambiente distribuído.


<h3>🎯 Objetivo</h3>

Implementar um cliente em PHP que consuma os endpoints da API REST de calculadora desenvolvida em Spring Boot, exemplificando os conceitos de sistemas distribuídos e comunicação entre diferentes tecnologias.

🏗️ Arquitetura do Sistema

```

┌─────────────────┐     HTTP/GET     ┌─────────────────┐

│   Cliente PHP   │ ───────────────> │  API Spring Boot│

│   (Frontend)    │ <─────────────── │   (Backend)     │

│   localhost:8000│    JSON Response │  localhost:8080 │

└─────────────────┘                  └─────────────────┘

```

    

<h3>📁 Estrutura do Projeto</h3>

```

cliente-php/

├── index.php          # Interface do usuário (formulário HTML)

├── calcular.php       # Lógica de consumo da API (cURL)

└── resultado.php      # Exibição dos resultados

```


<h3>⚙️ Pré-requisitos</h3>

Ambiente Necessário


    PHP 8.0 ou superior


    Extensão cURL habilitada no PHP


    Spring Boot Calculator API rodando em http://localhost:8080


    Servidor web (PHP embutido ou Apache/Nginx)


Instalação das Dependências


bash

```

# No Ubuntu/Debian:

sudo apt update

sudo apt install php php-curl


# Verificar instalação:

php --version

php -m | grep curl

```

<h3>🚀 Como Executar</h3>

Iniciar o Servidor Spring Boot


Certifique-se de que a API Spring Boot está rodando:

bash

```

# No diretório do projeto Spring Boot:

mvn spring-boot:run

```

Iniciar o Cliente PHP

bash

```

# Navegue até a pasta do projeto:

cd cliente-php


# Inicie o servidor PHP embutido:

php -S localhost:8000

```

Acessar a Aplicação


Abra o navegador e acesse:

text


http://localhost:8000



<h3>🧪 Testes Realizados</h3>

```

    Casos de Teste Exemplo

    Operação    Entrada 1    Entrada 2    Resultado

    Soma            10            5           15.0

    Divisão            20            4           5.0

    Multiplicação    3            7           21.0

```

Como Testar


    Acesse http://localhost:8000


    Preencha os dois números


    Selecione a operação


    Clique em "Calcular"


    Verifique o resultado na próxima página


<h3>🐛 Solução de Problemas Comuns</h3>

Erro: "Fatal error: Call to undefined function curl_init()"


Solução: Instale a extensão cURL:

bash

```

sudo apt install php-curl

sudo systemctl restart apache2  # ou seu servidor web

```

Erro: "API não encontrada"


Solução: Verifique se o Spring Boot está rodando:

bash

```

# Verifique na porta 8080:

curl http://localhost:8080/actuator/health

```

Erro: "Failed to parse pom.xml"


Solução: Corrija a estrutura do arquivo pom.xml no projeto Spring Boot.<br></br>

📊 Fluxo de Execução


    index.php → Coleta dados do usuário via formulário HTML


    calcular.php →


        Constrói a URL da API


        Envia requisição via cURL


        Processa a resposta


    resultado.php → Exibe o resultado ao usuário


🔄 Código Principal

Exemplo de Consumo (calcular.php)

php

```

// Construção da URL

$url = "http://localhost:8080/$operacao/$num1/$num2";


// Configuração do cURL

$ch = curl_init($url);

curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);

curl_setopt($ch, CURLOPT_HEADER, false);


// Execução

$resposta = curl_exec($ch);

curl_close($ch);


// Redirecionamento

header("Location: resultado.php?resposta=" . urlencode($resposta));

```



👥 Autor

```

Nome: Pedro Wilson

Matrícula: 541491

Curso: Engenharia de computação

Disciplina: Sistemas Distribuídos

Instituição: Universidade Federal do Ceará - Campus de Quixadá

``` 
