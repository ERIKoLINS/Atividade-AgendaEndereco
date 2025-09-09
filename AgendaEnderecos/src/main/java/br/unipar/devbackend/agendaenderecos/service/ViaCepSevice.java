package br.unipar.devbackend.agendaenderecos.service;

import jakarta.xml.bind.JAXBException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.jar.JarException;

public class ViaCepSevice {
    public String buscarCep(String cep) throws IOException, JAXBException {

        String url = "https://viacep.com.br/ws/" + cep + "/xml/";

        URL urlViaCep = new URL(url);
        HttpURLConnection connection = (HttpURLConnection) urlViaCep.openConnection();
        connection.setRequestMethod("GET");

        BufferedReader leitor = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        String linha;
        StringBuilder resposta = new StringBuilder();

        while ((linha = leitor.readLine()) != null){
            resposta.append(linha);
        }
        leitor.close();
        return resposta.toString();
    }
}
