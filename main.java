import java.io.File; //io input output
import java.util.Scanner;
import java.io.FileWriter;

public class Main
{
	public static void main(String[] args) throws Exception {   //throws Exception  serve para "atira a exceção (o erro) para fora"
		System.out.println("Digite o nome da planta que quer ver a descrição");
		Scanner leitura = new Scanner(System.in);
		String nomeComum = leitura.nextLine();  //.nextLine() faz o programa parar e esperar que o utilizador escreva algo no teclado e carregue na tecla Enter.
		
		File ficheiroPlantas = new File ("lista.csv"); //aponta o ficheiro lista csv e guarda no File ficheiroPlantas
		Scanner leituraFcheiroCSV = new Scanner (ficheiroPlantas); // faz scan do ficheiro apontado e guarda em leituraFcheiroCSV
		
		boolean encontrado = false;
		
		
		while (leituraFcheiroCSV.hasNextLine()){
		    String memoriaLinha = leituraFcheiroCSV.nextLine(); //Lê a linha atual do ficheiro e guarda-a na variável memoriaLinha
		    
		    if(memoriaLinha.toLowerCase().startsWith(nomeComum.toLowerCase() + ";")){
		        System.out.println(memoriaLinha);
		        encontrado = true;
		        break;
		    }
		}
		
		leituraFcheiroCSV.close();
		
		
		if(!encontrado){
	        System.out.println("Planta não encontrada.");
        	System.out.println("Deseja adicionar o nome ao ficheiro? escreva S/N: ");
        	String confirmacao = leitura.nextLine();
        	
        	if (confirmacao.equalsIgnoreCase("S")){
		    
    		   System.out.println("Digite o nomecientifico.");
    		   String cientifico = leitura.nextLine();
    		   
    		   System.out.println("Digite o tipo (Interior/Exterior):");
    		   String tipo = leitura.nextLine();
    		   
    		   System.out.println("Digite a luz necessária:");
    		   String luz = leitura.nextLine();
    		   
    		   System.out.println("Digite a frequência de rega:");
    		   String rega = leitura.nextLine();
    		   
    		   System.out.println ("Digite a descrição da planta:");
    		   String descricao = leitura.nextLine();
    		   
    		   FileWriter inputFicheiro = new FileWriter("lista.csv", true);
    		   inputFicheiro.write("\n" + nomeComum + ";" + cientifico + ";" + tipo + ";" + luz + ";" + rega + ";" + descricao);
    		   inputFicheiro.close();
    		   
    		   System.out.println("Planta adicionada com sucesso ao lista.csv!");
		     
		    
		    }
		
		}
		
		
	}
}
