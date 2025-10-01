import com.sun.net.httpserver.HttpServer;

import java.io.OutputStream;

import java.nio.charset.*;

import java.net.InetSocketAddress;



public class Servidor {

    public static void main(String[] args) throws Exception {


        //Escuta em todas interfaces de rede
        HttpServer servidor = HttpServer.create(new InetSocketAddress("0.0.0.0", 8080), 0);


        //rotas fixas
        servidor.createContext("/",troca -> enviarResposta(troca,"Olá, Mundo"));
        servidor.createContext("/sobre",troca -> enviarResposta(troca,"<h1> Esta é a pagina sobre do meu </h1> "));
        servidor.createContext("/contato",troca -> enviarResposta(troca,"<h1> Contato </h1> "));




        servidor.createContext("/ajuda",troca -> enviarResposta(troca,"Essa é a rota de ajuda"));
        servidor.createContext("/servicos",troca -> enviarResposta(troca,"<h1> Serviços</h1>"));
        servidor.createContext("/agradecimentos",troca -> enviarResposta(troca,"<h1> Agradecimento </h1>"));

        servidor.createContext("/index",troca ->{
            String html = """
                    <!DOCTYPE html>
                    <html lang="en">
                    <head>
                        <meta charset="UTF-8">
                        <meta name="viewport" content="width=device-width, initial-scale=1.0">
                        <title>Document</title>
                    
                    
                        <style>
                            h1{
                                color:darkblue;
                                background-color:aliceblue;
                    
                            }
                    
                    
                    
                            body{
                                background: linear-gradient(135deg, #1e1e1e, #2e2e2e);
                                text-align: center;
                    
                            }
                    
                            .botao{
                                display: inline-block;
                                margin: 20px;
                                padding: 25px;
                                background-color: azure;
                                color: black;
                                text-decoration: none;
                                border-radius: 30px;
                                box-shadow: 0 4px 10px lightskyblue;
                    
                    
                    
                            }
                            .botao:hover{
                                background-color: rgb(146, 182, 214);
                                box-shadow: rgb(146, 182, 194) ;
                            }
                    
                    
                    
                    
                        </style>
                    </head>
                    <body>
                        <h1>Bem vindo ao portal do André</h1>
                    
                        <a href="/jogos" class="botao">jogos</a>
                    
                        <a href="/musicas" class="botao">Músicas</a>
                    
                        <a href="/Series" class="botao">Séries</a>
                    
                    
                    
                    </body>
                    </html>

                    """;
            enviarResposta(troca, html);
                });

//                                  JOgos
        servidor.createContext("/jogos",troca ->{
            String jogos = """
                    <!DOCTYPE html>
                    <html lang="en">
                    <head>
                        <meta charset="UTF-8">
                        <meta name="viewport" content="width=device-width, initial-scale=1.0">
                        <title>Jogos</title>
                    </head>
                    <style>
                        body{
                    
                            background: linear-gradient(130deg, #fff, #3c94e7);
                    
                            }
                            .botao{
                                display: inline-block;
                                margin: 20px;
                                padding: 25px;
                                background-color: azure;
                                color: black;
                                text-decoration: none;
                                border-radius: 30px;
                                box-shadow: 0 4px 10px lightskyblue;
                            }
                    
                    
                  
                                
                    
                        .letra{
                    
                            color: black;
                        }
                    </style>
                    
                    
                    
                    <body>
                        <h1>JOGOS do MOMENTO</h1>
                        <ul>
                            <li class="letra">Fortnite;</li>
                            <li class="letra">Roblox;</li>
                            <li class="letra">Hades;</li>
                            <li class="letra">Hollow Knigt;</li>
                        </ul>
                        
                        <a href="/index" class="botao">inicio</a>
                        <a href="/musicas" class="botao">Músicas</a>
                        <a href="Series" class="botao">Séries</a>
                    
                    
                    </body>
                    </html>
                    """;
            enviarResposta(troca, jogos);
        });

        //Musicas
        servidor.createContext("/musica",troca ->{
            String musica = """
                    <!DOCTYPE html>
                    <html lang="en">
                    <head>
                        <meta charset="UTF-8">
                        <meta name="viewport" content="width=device-width, initial-scale=1.0">
                        <title>Musicas</title>
                    </head>
                    <style>
                        body{
                    
                            background: linear-gradient(130deg, #fff, #3c94e7);
                    
                            }
                    
                        .letra{
                    
                            color: black;
                        }
                        
                        
                        
                        .botao{
                                display: inline-block;
                                margin: 20px;
                                padding: 25px;
                                background-color: azure;
                                color: black;
                                text-decoration: none;
                                border-radius: 30px;
                                box-shadow: 0 4px 10px lightskyblue;
                            }
                    </style>
                    
                    
                    
                    <body>
                        <h1>Músicas do MOMENTO</h1>
                        <ul>
                            <li class="letra">Luther, Kendrik Lamar;</li>
                            <li class="letra">P de pecado, Grupo menos é mais;</li>
                            <li class="letra">Die With a Smile,  Lady Gaga & Bruno Mars;</li>
                            <li class="letra">5 da manhã, Nathanzinho lima;</li>
                        </ul>
                        
                        <a href="/index" class="botao">inicio</a>
                        <a href="/jogos" class="botao">jogos</a>
                            
                        <a href="Series" class="botao">Séries</a>
                    
                    
                    </body>
                    </html>
                    """;
            enviarResposta(troca, musica);
        });

        //Séries
        servidor.createContext("/Series",troca ->{
            String series = """
                    <!DOCTYPE html>
                    <html lang="en">
                    <head>
                        <meta charset="UTF-8">
                        <meta name="viewport" content="width=device-width, initial-scale=1.0">
                        <title>Séries</title>
                    </head>
                    <style>
                        body{
                    
                            background: linear-gradient(130deg, #ffffff, #030303);
                    
                            }
                    
                        .letra{
                    
                            color: black;
                        }
                        
                        .botao{
                                display: inline-block;
                                margin: 20px;
                                padding: 25px;
                                background-color: azure;
                                color: black;
                                text-decoration: none;
                                border-radius: 30px;
                                box-shadow: 0 4px 10px lightskyblue;
                            }
                    </style>
                    
                    
                    
                    <body>
                        <h1>Séries do MOMENTO</h1>
                        <ul>
                            <li class="letra">Ruptura</li>
                            <li class="letra">Follout</li>
                            <li class="letra">Round 6 pt2</li>
                            <li class="letra">Alice in Borderland</li>
                        </ul>
                        
                        <a href="/index" class="botao">inicio</a>
                        <a href="/jogos" class="botao">jogos</a>
                        <a href="/musicas" class="botao">Músicas</a>
                            
                    
                    
                    </body>
                    </html>
              
              
                    """;
            enviarResposta(troca, series);
        });
        //-------------------------------------------------------------------------------------------\\

        //rotas dinamicas
        servidor.createContext("/boasvindas",troca -> {
            String consulta = troca.getRequestURI().getQuery();
            String nome = consulta.replace("nome=", "");
            String resposta = "Seja bem-vindo "+ nome;
            enviarResposta(troca, resposta);
                });


        //iniciar o servidor
        servidor.start();
        //manter o servidor ativo

        while (true){
            Thread.sleep(1000);


        }
    }

    public static void enviarResposta(com.sun.net.httpserver.HttpExchange troca, String resposta)throws java.io.IOException{
        byte[] bytes;
        bytes = resposta.getBytes(StandardCharsets.UTF_8);



        //Confirmação de deu certo e o tamanho da mensagem

        troca.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");

        troca.sendResponseHeaders(200, bytes.length);



        //Envio para o cliente o resultado
        try(OutputStream os = troca.getResponseBody()){

            //Escreve a msg para o cliente
            os.write(bytes);
        }
    }

}