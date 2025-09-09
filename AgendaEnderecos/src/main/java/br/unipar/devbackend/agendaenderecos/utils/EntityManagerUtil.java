package br.unipar.devbackend.agendaenderecos.utils;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EntityManagerUtil {

    private static EntityManagerFactory emf;
    private static EntityManager em;

    //ele é feito para fazer a requisições no banco de dados
    private EntityManagerUtil(){} //construtor vazio para evitar instanciação interna

    public static EntityManagerFactory getEmf(){ //cria fabrica
        if (emf == null){
            emf = Persistence.createEntityManagerFactory("agendaenderecosPU");
            System.out.println("Conexão com o banco de dados estabelecida");
        }
        return emf;
    }
    public static void closeEmf(){
        if (emf != null && emf.isOpen()){
            emf.close();
            System.out.println("Conexão com o banco de dados encerrada");
        }
    }
    public static EntityManager getEm(){
        if (emf != null || ! emf.isOpen()){
            em = emf.createEntityManager();
            System.out.println("EntityManager criado");

        }
        return em;
    }
}
