package com.projeto.services;

import com.projeto.domains.Cliente;
import com.projeto.domains.Pedido;
import com.projeto.domains.Produto;
import com.projeto.domains.GrupoProduto;  // Importando GrupoProduto
import com.projeto.domains.Marca;  // Importando Marca
import com.projeto.domains.Vendedor;
import com.projeto.domains.Loja;
import com.projeto.domains.Pagamento;  // Importando Pagamento
import com.projeto.domains.enums.StatusPedido;
import com.projeto.domains.enums.StatusProduto;
import com.projeto.domains.enums.TipoCliente;
import com.projeto.repositories.ClienteRepository;
import com.projeto.repositories.PedidoRepository;
import com.projeto.repositories.ProdutoRepository;
import com.projeto.repositories.VendedorRepository;
import com.projeto.repositories.LojaRepository;
import com.projeto.repositories.GrupoProdutoRepository;  // Repositório do GrupoProduto
import com.projeto.repositories.MarcaRepository;  // Repositório de Marca
import com.projeto.repositories.PagamentoRepository;  // Repositório de Pagamento
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class DBService {

    private final ProdutoRepository produtoRepository;
    private final VendedorRepository vendedorRepository;
    private final ClienteRepository clienteRepository;
    private final PedidoRepository pedidoRepository;
    private final LojaRepository lojaRepository;
    private final GrupoProdutoRepository grupoProdutoRepository;  // Injetando o repositório de GrupoProduto
    private final MarcaRepository marcaRepository;  // Injetando o repositório de Marca
    private final PagamentoRepository pagamentoRepository;  // Injetando o repositório de Pagamento

    @Autowired
    public DBService(ProdutoRepository produtoRepository, VendedorRepository vendedorRepository,
                     ClienteRepository clienteRepository, PedidoRepository pedidoRepository, LojaRepository lojaRepository,
                     GrupoProdutoRepository grupoProdutoRepository, MarcaRepository marcaRepository,
                     PagamentoRepository pagamentoRepository) {
        this.produtoRepository = produtoRepository;
        this.vendedorRepository = vendedorRepository;
        this.clienteRepository = clienteRepository;
        this.pedidoRepository = pedidoRepository;
        this.lojaRepository = lojaRepository;
        this.grupoProdutoRepository = grupoProdutoRepository;
        this.marcaRepository = marcaRepository;
        this.pagamentoRepository = pagamentoRepository;  // Inicializando o repositório de Pagamento
    }

    // Método para popular o banco com dados iniciais
    public void initDB() {

        // Criando o GrupoProduto
        GrupoProduto grupoProduto1 = new GrupoProduto();
        grupoProduto1.setNome("Eletrônicos");
        grupoProdutoRepository.save(grupoProduto1);

        GrupoProduto grupoProduto2 = new GrupoProduto();
        grupoProduto2.setNome("Computadores");
        grupoProdutoRepository.save(grupoProduto2);

        GrupoProduto grupoProduto3 = new GrupoProduto();
        grupoProduto3.setNome("Acessórios");
        grupoProdutoRepository.save(grupoProduto3);

        // Criando a Marca
        Marca marca1 = new Marca();
        marca1.setNome("Samsung");
        marcaRepository.save(marca1);

        Marca marca2 = new Marca();
        marca2.setNome("Dell");
        marcaRepository.save(marca2);

        Marca marca3 = new Marca();
        marca3.setNome("Sony");
        marcaRepository.save(marca3);

        // Vendedores
        Vendedor vendedor1 = new Vendedor();
        vendedor1.setNome("João Silva");
        vendedor1.setDataNasc(LocalDate.of(1985, 5, 15));
        vendedorRepository.save(vendedor1);

        Vendedor vendedor2 = new Vendedor();
        vendedor2.setNome("Maria Oliveira");
        vendedor2.setDataNasc(LocalDate.of(1990, 8, 25));
        vendedorRepository.save(vendedor2);

        // Clientes
        Cliente cliente1 = new Cliente();
        cliente1.setNome("Carlos Souza");
        cliente1.setDataNasc(LocalDate.of(1980, 2, 10));
        cliente1.setEmail("carlos.souza@gmail.com");
        cliente1.setStatus(TipoCliente.FISICO); // TipoCliente Físico
        clienteRepository.save(cliente1);

        Cliente cliente2 = new Cliente();
        cliente2.setNome("Ana Costa");
        cliente2.setDataNasc(LocalDate.of(1992, 11, 5));
        cliente2.setEmail("ana.costa@yahoo.com");
        cliente2.setStatus(TipoCliente.JURIDICO); // TipoCliente Jurídico
        clienteRepository.save(cliente2);

        // Produto 1
        Produto produto1 = new Produto();
        produto1.setDescricao("Smartphone Samsung Galaxy S21 Ultra 5G - 128GB");
        produto1.setPreco(new BigDecimal("5999.90"));
        produto1.setEstoque(new BigDecimal("50"));
        produto1.setStatus(StatusProduto.ATIVO);  // Produto ATIVO
        produto1.setGrupoProduto(grupoProduto1);  // Associando GrupoProduto
        produto1.setMarca(marca1);  // Associando Marca
        produtoRepository.save(produto1);

        // Produto 2
        Produto produto2 = new Produto();
        produto2.setDescricao("Notebook Dell Inspiron 15 - 8GB RAM, 256GB SSD, Intel i5");
        produto2.setPreco(new BigDecimal("3499.00"));
        produto2.setEstoque(new BigDecimal("30"));
        produto2.setStatus(StatusProduto.ATIVO);  // Produto ATIVO
        produto2.setGrupoProduto(grupoProduto2);  // Associando GrupoProduto
        produto2.setMarca(marca2);  // Associando Marca
        produtoRepository.save(produto2);

        // Produto 3
        Produto produto3 = new Produto();
        produto3.setDescricao("Fone de Ouvido Sony WH-1000XM4 - Noise Cancelling");
        produto3.setPreco(new BigDecimal("2299.00"));
        produto3.setEstoque(new BigDecimal("100"));
        produto3.setStatus(StatusProduto.INATIVO);  // Produto INATIVO
        produto3.setGrupoProduto(grupoProduto3);  // Associando GrupoProduto
        produto3.setMarca(marca3);  // Associando Marca
        produtoRepository.save(produto3);

        // Criando Pedidos
        Pedido pedido1 = new Pedido();
        pedido1.setObservacao("Pedido urgente de smartphone");
        pedido1.setDataPedido(LocalDate.now());
        pedido1.setProduto(produto1);
        pedido1.setVendedor(vendedor1);
        pedido1.setCliente(cliente1);
        pedido1.setStatus(StatusPedido.ORCAMENTO);  // Status do pedido
        pedidoRepository.save(pedido1);

        Pedido pedido2 = new Pedido();
        pedido2.setObservacao("Pedido para notebook Dell");
        pedido2.setDataPedido(LocalDate.now());
        pedido2.setProduto(produto2);
        pedido2.setVendedor(vendedor2);
        pedido2.setCliente(cliente2);
        pedido2.setStatus(StatusPedido.FINALIZADO);  // Status do pedido
        pedidoRepository.save(pedido2);

        Pedido pedido3 = new Pedido();
        pedido3.setObservacao("Pedido de fone de ouvido Sony");
        pedido3.setDataPedido(LocalDate.now());
        pedido3.setProduto(produto3);
        pedido3.setVendedor(vendedor1);
        pedido3.setCliente(cliente1);
        pedido3.setStatus(StatusPedido.CANCELADO);  // Status do pedido
        pedidoRepository.save(pedido3);

        // Criando Pagamentos
        Pagamento pagamento1 = new Pagamento();
        pagamento1.setValor(new BigDecimal("5999.90"));
        pagamento1.setDataPagamento(LocalDate.now());
        pagamento1.setPedido(pedido1);  // Associando pagamento ao pedido
        pagamentoRepository.save(pagamento1);

        Pagamento pagamento2 = new Pagamento();
        pagamento2.setValor(new BigDecimal("3499.00"));
        pagamento2.setDataPagamento(LocalDate.now());
        pagamento2.setPedido(pedido2);  // Associando pagamento ao pedido
        pagamentoRepository.save(pagamento2);

        Pagamento pagamento3 = new Pagamento();
        pagamento3.setValor(new BigDecimal("2299.00"));
        pagamento3.setDataPagamento(LocalDate.now());
        pagamento3.setPedido(pedido3);  // Associando pagamento ao pedido
        pagamentoRepository.save(pagamento3);

        // Criando a Loja
        Loja loja1 = new Loja();
        loja1.setDataCadastro(LocalDate.now());
        loja1.setNome("Loja 1");
        loja1.setCliente(cliente1);  // Associando cliente
        loja1.setVendedor(vendedor1);  // Associando vendedor
        loja1.setProduto(produto1);  // Associando produto
        loja1.setPedido(pedido1);  // Associando pedido
        lojaRepository.save(loja1);
    }
}