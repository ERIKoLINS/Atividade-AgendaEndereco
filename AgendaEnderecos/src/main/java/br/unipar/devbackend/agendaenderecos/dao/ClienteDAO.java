package br.unipar.devbackend.agendaenderecos.dao;

import br.unipar.devbackend.agendaenderecos.model.Cliente;
import jakarta.persistence.EntityManager;

import java.util.List;

public class ClienteDAO {
    EntityManager em;

    public ClienteDAO(EntityManager em) {
        this.em = em;
    }
    public Cliente inserirCliente(Cliente cliente) {
       try{
           em.getTransaction().begin();
           em.persist(cliente);
           em.getTransaction().commit();
           System.out.println("Cliente inserido com sucesso");
           return cliente;
       }catch (Exception e){
           em.getTransaction().rollback();
           System.out.println("Erro ao inserir cliente");
           return null;
       }finally {
           if(em.isOpen()){
               em.close();
               System.out.println("EntityManeger fechado");
           }
       }
    }

    public Cliente alterarCliente(Cliente cliente) {
        try{
           em.getTransaction().begin();
           em.merge(cliente);
           em.getTransaction().commit();
           System.out.println("Cliente alterado com sucesso");
           return cliente;
        }catch (Exception e){
            em.getTransaction().rollback();
            System.out.println("Erro ao alterar cliente");
            return null;
        }finally {
            if(em.isOpen()){
                em.close();
                System.out.println("EntityManeger fechado");
            }
        }
    }

    public Cliente findById(int id) {
        return  em.find(Cliente.class, id);
    }

    public List<Cliente> findByNome(String nome) {
        return em.createQuery("SELECT t FROM Cliente t WHERE t.nome = : p_nome",
                Cliente.class).setParameter("p_nome", nome).getResultList();
    }

    public List<Cliente> findAll(){
        return em.createQuery("SELECT t FROM Cliente t ", Cliente.class).getResultList();
    }

    public Boolean excluirCliente(Cliente cliente) {
        try {
            em.getTransaction().begin();
            em.remove(cliente);
            em.getTransaction().commit();
            System.out.println("Cliente removido com sucesso");
            return true;
        }catch (Exception ex){
            em.getTransaction().rollback();
            System.out.println("Erro ao remover cliente");
            return false;
        }finally {
            if(em.isOpen()){
                em.close();
                System.out.println("EntityManeger fechado");
            }
        }
    }
}
