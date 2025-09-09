package br.unipar.devbackend.agendaenderecos.dao;

import br.unipar.devbackend.agendaenderecos.model.Endereco;
import jakarta.persistence.EntityManager;

import java.util.List;

public class EnderecoDAO {
    EntityManager em;

    public EnderecoDAO(EntityManager em) {
        this.em = em;
    }

    public Endereco gravar(Endereco endereco) {
        try{
            em.getTransaction().begin();
            em.persist(endereco);
            em.getTransaction().commit();
            System.out.println("Endereco gravado com sucesso!");
            return endereco;
        }catch(Exception ex){
            em.getTransaction().rollback();
            System.out.println("Erro ao gravar: " + ex.getMessage());
            return null;
        }finally {
            if(em.isOpen()){
                em.close();
                System.out.println("EntityManeger fehado");
            }
        }
    }

    public Endereco editar(Endereco endereco) {
        try{
            em.getTransaction().begin();
            em.merge(endereco);
            em.getTransaction().commit();
            System.out.println("Endereco atualizado com sucesso!");
            return endereco;
        }catch (Exception ex){
            em.getTransaction().rollback();
            System.out.println("Erro ao editar: " + ex.getMessage());
            return null;
        }finally {
            if(em.isOpen()){
                em.close();
            System.out.println("EntityManeger fehado");
            }
        }
    }

    public Endereco findById(int id) {
        return em.find(Endereco.class, id);
    }

    public List<Endereco> findByCep(String cep) {
        return em.createQuery("SELECT t FROM Endereco t WHERE t.cep = : p_cep",
                Endereco.class).setParameter("p_cep", cep).getResultList();
    }

    public List findAll() {
        return em.createQuery("SELECT t FROM Endereco t ").getResultList();
    }

    public Boolean delete(Endereco endereco) {
        try{
            em.getTransaction().begin();
            em.remove(endereco);
            em.getTransaction().commit();
            System.out.println("Endereco removido com sucesso!");
            return true;
        }catch (Exception ex){
            em.getTransaction().rollback();
            System.out.println("Erro ao remover: " + ex.getMessage());
            return false;
        }finally {
            if(em.isOpen()){
                em.close();
                System.out.println("EntityManeger fehado"   );
            }
        }
    }

}
