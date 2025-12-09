📝 Cliente PHP para Consumo de Web Service Spring Boot
📋 Descrição do Projeto

Cliente PHP desenvolvido para consumir uma API REST de calculadora implementada em Spring Boot, como parte das atividades da disciplina de Sistemas Distribuídos. Este projeto demonstra a comunicação entre sistemas heterogêneos (Java/Spring Boot e PHP) em um ambiente distribuído.
🎯 Objetivo

Implementar um cliente em PHP que consuma os endpoints da API REST de calculadora desenvolvida em Spring Boot, exemplificando os conceitos de sistemas distribuídos e comunicação entre diferentes tecnologias.
🏗️ Arquitetura do Sistema
text

┌─────────────────┐     HTTP/GET     ┌─────────────────┐
│   Cliente PHP   │ ───────────────> │  API Spring Boot│
│   (Frontend)    │ <─────────────── │   (Backend)     │
│   localhost:8000│    JSON Response │  localhost:8080 │
└─────────────────┘                  └─────────────────┘

📁 Estrutura do Projeto
text

cliente-php/
├── index.php          # Interface do usuário (formulário HTML)
├── calcular.php       # Lógica de consumo da API (cURL)
└── resultado.php      # Exibição dos resultados

⚙️ Pré-requisitos
Ambiente Necessário

    PHP 8.0 ou superior

    Extensão cURL habilitada no PHP

    Spring Boot Calculator API rodando em http://localhost:8080

    Servidor web (PHP embutido ou Apache/Nginx)

Instalação das Dependências
bash

# No Ubuntu/Debian:
sudo apt update
sudo apt install php php-curl

# Verificar instalação:
php --version
php -m | grep curl

🚀 Como Executar
1. Iniciar o Servidor Spring Boot

Certifique-se de que a API Spring Boot está rodando:
bash

# No diretório do projeto Spring Boot:
mvn spring-boot:run

2. Iniciar o Cliente PHP
bash

# Navegue até a pasta do projeto:
cd cliente-php

# Inicie o servidor PHP embutido:
php -S localhost:8000

3. Acessar a Aplicação

Abra o navegador e acesse:
text

http://localhost:8000

🔧 Endpoints da API Consumida

O cliente consome os seguintes endpoints da API Spring Boot:
Operação	Endpoint	Método	Exemplo
Soma	/somar/{n1}/{n2}	GET	/somar/10/5
Subtração	/subtrair/{n1}/{n2}	GET	/subtrair/10/5
Multiplicação	/multiplicar/{n1}/{n2}	GET	/multiplicar/10/5
Divisão	/dividir/{n1}/{n2}	GET	/dividir/10/5
🧪 Testes Realizados
Casos de Teste Exemplo
Operação	Entrada 1	Entrada 2	Resultado
Soma	10	5	15.0
Divisão	20	4	5.0
Multiplicação	3	7	21.0
Como Testar

    Acesse http://localhost:8000

    Preencha os dois números

    Selecione a operação

    Clique em "Calcular"

    Verifique o resultado na próxima página

🐛 Solução de Problemas Comuns
Erro: "Fatal error: Call to undefined function curl_init()"

Solução: Instale a extensão cURL:
bash

sudo apt install php-curl
sudo systemctl restart apache2  # ou seu servidor web

Erro: "API não encontrada"

Solução: Verifique se o Spring Boot está rodando:
bash

# Verifique na porta 8080:
curl http://localhost:8080/actuator/health

Erro: "Failed to parse pom.xml"

Solução: Corrija a estrutura do arquivo pom.xml no projeto Spring Boot.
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

📈 Melhorias Futuras Sugeridas

    Tratamento de erros HTTP para respostas diferentes de 200

    Migração para POST com parâmetros no corpo da requisição

    Interface mais robusta com validação JavaScript

    Logging de requisições e respostas

    Suporte a HTTPS para comunicação segura

🎓 Aprendizados

    Comunicação entre sistemas heterogêneos

    Uso da biblioteca cURL em PHP

    Consumo de APIs REST

    Depuração em ambientes distribuídos

    Tratamento de erros de configuração

👥 Autor

Nome: Pedro Wilson
Matrícula: 541491
Curso: Engenharia de computação
Disciplina: Sistemas Distribuídos
Instituição: Universidade Federal do Ceará - Campus de Quixadá

