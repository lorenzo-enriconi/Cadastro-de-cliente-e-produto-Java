package atv;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		Cliente cliente = new Cliente();
		Produto produto = new Produto();
		
		System.out.println("--- Cadastrando cliente ---");
		
		System.out.println("CPF: ");
		cliente.setCPF(teclado.nextLine());
		System.out.println("Nome: ");
		cliente.setNome(teclado.nextLine());
		System.out.println("Email: ");
		cliente.setEmail(teclado.nextLine());
		System.out.println("Endereco: ");
		cliente.setEndereco(teclado.nextLine());
		
		System.out.println("--- Cadastrando produto ---");
		
		System.out.println("Codigo do produto: ");
		produto.setCod(teclado.nextInt());
		
		teclado.nextLine();
		
		System.out.println("Descricao do produto: ");
		produto.setDescricao(teclado.nextLine());
		System.out.println("Valor do produto: ");
		produto.setValor(teclado.nextDouble());
		
		System.out.println("Desconto dado: ");
		double desconto = (teclado.nextDouble());
		
		System.out.println("\n-- Dados do cliente ---");
		System.out.println(cliente.imprimir());
		
		System.out.println("\n--- Produto ---");
		System.out.println("Descrição: " + produto.getDescricao());
		System.out.println("Valor original: R$ " + produto.getValor());
		System.out.println("Valor com desconto: R$ " + produto.desconto(desconto));
		
		teclado.close();
		
	}
	
}
