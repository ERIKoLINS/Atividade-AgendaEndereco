package br.unipar.devbackend.agendaenderecos;

import br.unipar.devbackend.agendaenderecos.dao.ClienteDAO;
import br.unipar.devbackend.agendaenderecos.dao.EnderecoDAO;
import br.unipar.devbackend.agendaenderecos.model.Cliente;
import br.unipar.devbackend.agendaenderecos.model.Endereco;
import br.unipar.devbackend.agendaenderecos.service.ViaCepSevice;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.xml.bind.JAXBException;

import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class MainViaCep {
    public static void main(String[] args) throws IOException, JAXBException {
        // Scanner para capturar entrada do usuário pelo console
        Scanner sc = new Scanner(System.in);

        //carrega a unidade de persistencia do persistence.xml
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("agendaenderecosPU");
        EntityManager em = emf.createEntityManager();

        // Instancia DAOs e serviço para consumir a API ViaCEP
        EnderecoDAO enderecoDAO = new EnderecoDAO(em);
        ClienteDAO clienteDAO = new ClienteDAO(em);
        ViaCepSevice viaCep = new ViaCepSevice();

        // === ETAPA 1: Usuário digita o CEP ===
        System.out.print("Digite o CEP: ");
        String cep = sc.nextLine();

        // === ETAPA 2: Verifica se o CEP já está no banco ===
        List<Endereco> enderecos = enderecoDAO.findByCep(cep); // busca lista de endereços por CEP
        Endereco endereco;

        if (!enderecos.isEmpty()) {
            // Se encontrou pelo menos 1 endereço, reutiliza o primeiro da lista
            endereco = enderecos.get(0);
            System.out.println(" Endereço encontrado no banco: " +
                    endereco.getLogradouro() + " - " +
                    endereco.getLocalidade() + "/" + endereco.getUf());
        } else {
            // Se não encontrou, consulta a API ViaCEP
            System.out.println(" Endereço não encontrado no banco. Consultando ViaCEP...");

            // Faz a requisição ao ViaCEP e converte o XML em objeto Endereco
            endereco = Endereco.unmarshalFromString(viaCep.buscarCep(cep));

            // Se o CEP retornado for inválido (não existe), encerra o programa
            if (endereco.getCep() == null) {
                System.out.println("CEP inválido!");
                em.close();
                emf.close();
                return; // sai do programa
            }

            // Grava o novo endereço no banco
            EnderecoDAO enderecoDAONovo = new EnderecoDAO(emf.createEntityManager());
            enderecoDAONovo.gravar(endereco);
            System.out.println("Endereço cadastrado com sucesso!");
        }

        // === ETAPA 3: Solicita os dados do cliente ===
        System.out.print("Digite o nome do cliente: ");
        String nome = sc.nextLine();

        System.out.print("Digite o email do cliente: ");
        String email = sc.nextLine();

        System.out.print("Digite a data de nascimento (yyyy-mm-dd): ");
        String dataNascStr = sc.nextLine();

        // Converte a string digitada pelo usuário em um objeto Date
        Date dataNascimento = java.sql.Date.valueOf(dataNascStr);

        // Cria o objeto cliente e seta os dados informados
        Cliente cliente = new Cliente();
        cliente.setNome(nome);
        cliente.setEmail(email);
        cliente.setDataNascimento(dataNascimento);

        // Faz a associação entre cliente e endereço
        endereco.setCliente(cliente);              // endereço aponta para o cliente
        cliente.getEnderecos().add(endereco);      // cliente contém a lista de endereços

        // === ETAPA 4: Salva o cliente no banco ===
        ClienteDAO clienteDAONovo = new ClienteDAO(emf.createEntityManager());
        clienteDAONovo.inserirCliente(cliente);

        System.out.println("Cliente cadastrado com sucesso!");

        // === ETAPA FINAL: Fecha todos os recursos ===
        em.close();
        emf.close();
        sc.close();
    }
}
