package br.com.fuctura;

import java.sql.SQLException;

import br.com.fuctura.menu.MenuPrincipal;

public class Application {

	public static void main(String[] args) throws SQLException {
		
		  final MenuPrincipal menu = new MenuPrincipal();
		  
		  menu.menuPrincipal();
	}

}
