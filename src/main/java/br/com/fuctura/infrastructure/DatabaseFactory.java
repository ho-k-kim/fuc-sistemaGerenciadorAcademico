package br.com.fuctura.infrastructure;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseFactory {

	public static Connection getConnection() {
		try {
			Properties props = getProps();
			String url = props.getProperty("url");
			String user = props.getProperty("user");
			String password = props.getProperty("password");

			Connection connection = DriverManager.getConnection(url, user, password);
			System.out.println("Conectado com sucesso!");
			return connection;
		} catch (SQLException e) {
			throw new RuntimeException("Erro ao conectar ao banco de dados: " + e.getMessage(), e);
		}
	}

	private static Properties getProps() {
		Properties props = new Properties();
		try (InputStream is = DatabaseFactory.class.getClassLoader().getResourceAsStream("application.properties")) {
			if (is == null) {
				throw new RuntimeException("Arquivo application.properties não encontrado na pasta resources!");
			}
			props.load(is);
			return props;
		} catch (IOException e) {
			throw new RuntimeException("Erro ao ler o arquivo application.properties: " + e.getMessage(), e);
		}
	}
}
