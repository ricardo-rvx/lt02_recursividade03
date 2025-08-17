package view;

import java.awt.desktop.OpenFilesEvent;
import java.util.Scanner;

import controller.OpController;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		OpController op = new OpController();
		int tamanho = sc.nextInt();
		int c = 0;
		int [] vetor = new int[tamanho];
		for(int i=0;i<tamanho;i++) {
			vetor[i] = sc.nextInt();
			if(vetor[i]<0) {
				i--;
				System.out.println("Apenas numeros inteiros");
			}
		}
		System.out.println(op.paresvetor(vetor, tamanho, c));
	}
}
