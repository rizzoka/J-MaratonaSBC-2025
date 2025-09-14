package aplicacao;

import java.util.Arrays;
import java.util.Scanner;

public class J {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] tarefas = new int[10];
		
		for(int i = 0; i < 10; i++) {
			do {
				tarefas[i] = sc.nextInt();
			} while (!(tarefas[i] >= 1 && tarefas[i] <=4));
		}
		
		String tarefa = Arrays.toString(tarefas); 
		
		int falta = 0;
		if(!(tarefa.contains("1"))) {
			falta++;
		}
		if(!(tarefa.contains("2"))) {
			falta++;
		}
		if(!(tarefa.contains("3"))) {
			falta++;
		}
		if(!(tarefa.contains("4"))) {
			falta++;
		}
		
		System.out.println(falta);
		sc.close();
	}

}
