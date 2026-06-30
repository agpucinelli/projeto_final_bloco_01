package projeto_final_bloco_01;

import java.util.InputMismatchException;
import java.util.Scanner;

import projeto_final_bloco_01.util.Cores;

public class Menu {
	private static final Scanner leia = new Scanner(System.in);
	public static void main(String[] args) {
	
		int opcao;
		
		
		
		
		
		do {
		System.out.println(Cores.TEXT_YELLOW + Cores.ANSI_BLUE_BACKGROUND);	
		System.out.println("*******************************************************");
		System.out.println("                                                       ");
		System.out.println("                   LOJA DO MILHÃO                      ");
		System.out.println("                                                       ");
		System.out.println("*******************************************************");
		System.out.println("                                                       ");
		System.out.println("                  1 - CRIAR PRODUTO                    ");
		System.out.println("                  2 - LISTAR TODOS PRODUTOS            ");
		System.out.println("                  3 - BUSCAR PRODUTO P/ ID             ");
		System.out.println("                  4 - ATUALIZAR DADOS DO PRODUTO       ");
		System.out.println("                  5 - APAGAR PRODUTO                   ");
	
		System.out.println("                  0 - SAIR                             ");
		System.out.println("                                                       ");
		System.out.println("*******************************************************");
		System.out.println("Entre com a opção desejada:                            ");
		System.out.println("                                                       " + Cores.TEXT_RESET);
		
		
		
		
		try {
			opcao = leia.nextInt();
			leia.nextLine();
		} catch(InputMismatchException e) {
			opcao = -1;
			System.out.println("\nDigite um número inteiro entre 0 e 8");
			leia.nextLine();
		}
		
		if(opcao == 0) {
			System.out.println(Cores.TEXT_GREEN_BOLD_BRIGHT + "LOJA DO MILHÃO \nVolte Sempre ");
			sobre();
			leia.close();
			System.exit(0);
		}
		
		switch(opcao) {
		
		case 1:
			System.out.println("Criar Produto \n\n");
			
			keyPress();
			break;
		
		case 2:
			System.out.println("Listar produtos \n\n");
			
			keyPress();
			
			break;
		case 3:
			System.out.println("Buscar produto por ID \n\n");
			
			keyPress();
			break;
			
		case 4:
			System.out.println("Atualizar dados do produto \n\n");
			
			keyPress();
			break;
			
		case 5:
			System.out.println("Apagar produto \n\n");
			
			keyPress();
			break;
			
		
		case 0:
			System.out.println("Sair \n\n");
			keyPress();
			leia.close();
			System.exit(0);
			
		}
		
		
		
		} while (!(opcao == 0));
			System.out.println("SISTEMA ENCERRADO");
		
		leia.close();
	}
	
	public static void sobre() {
		System.out.println("\n*********************************************************");
		System.out.println("Projeto Desenvolvido por: André Pucinelli");
		System.out.println("Generation Brasil - generation@generation.org");
		System.out.println("github.com/conteudoGeneration");
		System.out.println("*********************************************************");
	}
	
	public static void keyPress() {
		System.out.println(Cores.TEXT_RESET + "\n\nPressione Enter para continuar...");
		leia.nextLine();
	}	

}


