package controller;

public class OpController {
	public OpController() {
		super();
	}
	public int paresvetor(int[] vetor, int tamanho, int c) {
		if(tamanho==0) {
			return c;
		}
		else {
			if(vetor[tamanho-1]%2==0) {c++;}
			return paresvetor(vetor, tamanho-1,c);
		}
	}
}
