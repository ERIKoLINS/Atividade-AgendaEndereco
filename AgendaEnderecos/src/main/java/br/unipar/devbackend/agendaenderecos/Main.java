package br.unipar.devbackend.agendaenderecos;

import br.unipar.devbackend.agendaenderecos.dao.ClienteDAO;
import br.unipar.devbackend.agendaenderecos.dao.EnderecoDAO;
import br.unipar.devbackend.agendaenderecos.model.Cliente;
import br.unipar.devbackend.agendaenderecos.model.Endereco;
import br.unipar.devbackend.agendaenderecos.utils.EntityManagerUtil;
import jakarta.persistence.EntityManager;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        EntityManagerUtil.getEmf();

//
//        EnderecoDAO dao = new EnderecoDAO(EntityManagerUtil.getEm());
//        List<Endereco> enderecos = dao.findByCep("12345678");
//
//        for(Endereco end : enderecos){
//            System.out.println("CEP " +  end.getCep() +
//                    " Lougradoro " + end.getLogradouro()+
//                    " Bairro " + end.getBairro()+
//                    " Localidade " + end.getLocalidade()+
//                    "/" + end.getUf());
//        }

        ClienteDAO clienteDAO = new ClienteDAO(EntityManagerUtil.getEm());
        List<Cliente> clientes = clienteDAO.findByNome("Erik");

        for (Cliente cli : clientes) {
            System.out.println("NOME " +  cli.getNome() +
                    " Email " + cli.getEmail() +
                    " Endereço " + cli.getEnderecos() +
                    " Data de nascimento " + cli.getDataNascimento());
        }

        EntityManagerUtil.closeEmf();

    }
//    public static void main(String[] args) {
//        EntityManagerUtil.getEmf();
//
//        EntityManager em = EntityManagerUtil.getEm();
//        Cliente cliente = em.find(Cliente.class, 1);
//
//        try{
//            em.getTransaction().begin();
//            em.remove(cliente);
//            em.getTransaction().commit();
//        }catch(Exception e){
//            em.getTransaction().rollback();
//            System.out.println("Algo de errado não esta certo " + e.getMessage());
//        } finally {
//            if(em.isOpen()){
//                em.close();
//                System.out.println("EntityManager closed");
//            }
//            System.out.println("Cliete removido com sucesso" + cliente.getNome());
//        }
//        EntityManagerUtil.closeEmf();
//    }

//    public static void main(String[] args) {
//        EntityManagerUtil.getEmf();
//
//        EntityManager em = EntityManagerUtil.getEm();
//        Cliente cliente = em.find(Cliente.class, 1);
//
//        System.out.println("Email anterior do " + cliente.getNome() + ": " + cliente.getEmail());
//
//        cliente.setEmail("Lins123@gmail.com");//edita email
//
//        try{
//            em.getTransaction().begin();// bloco de transação
//            em.merge(cliente); //merge = uptade != persist = insert
//            em.getTransaction().commit();
//        }catch(Exception e){
//            em.getTransaction().rollback();
//            System.out.println("Algo de errado não esta certo : " + e.getMessage());
//        }finally {
//            if(em.isOpen()){
//                em.close();
//                System.out.println("EntityManager fechado");
//                System.out.println("Email novo do " + cliente.getNome() + ": " + cliente.getEmail());
//            }
//
//        }
//        EntityManagerUtil.closeEmf();
//    }
//    public static void main(String[] args) {
//        EntityManagerUtil.getEmf();
//
//        EntityManager em = EntityManagerUtil.getEm();
//
//        List<Cliente> clientes = new ArrayList<>();
//        clientes = em.createQuery("SELECT t FROM Cliente t", Cliente.class).getResultList();
//
//        for(Cliente cli : clientes){
//            System.out.println(cli.getId() + "-" + cli.getNome());
//        }
//    }
}
