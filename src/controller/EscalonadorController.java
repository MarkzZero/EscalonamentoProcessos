package controller;

import fila.Fila;
import model.Processo;

public class EscalonadorController {
	public void escalonador(Fila f) {
		while(!f.isEmpty()) {
			try {
				Processo p = (Processo) f.remove();
				if(p.getQtdRetornos() > 1) {
					System.out.println("Executando: " + p);
					p.decrementa();
				f.insert(p);
				}else {
					System.out.println("Finalizado: " + p);
				}
			} catch (Exception e) {
				System.err.println(e.getMessage());
			}
		}
	}
}
