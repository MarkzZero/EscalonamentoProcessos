package view;

import fila.Fila;
import model.Processo;
import controller.EscalonadorController;
public class Principal {

	public static void main(String[] args) {
		try {
			Fila f = new Fila();
			EscalonadorController e = new EscalonadorController();
			
			f.insert(new Processo("Notepad.exe", 14));
			f.insert(new Processo("write.exe", 35));
			f.insert(new Processo("chrome.exe", 27));
			f.insert(new Processo("acrobat.exe", 52));
			f.insert(new Processo("firefox.exe", 18));
			f.insert(new Processo("word.exe", 25));
			
			e.escalonador(f);
		}catch(Exception e) {
			System.err.println(e.getMessage());
		}

	}

}
