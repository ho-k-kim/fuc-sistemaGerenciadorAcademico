package br.com.fuctura.dao;

import br.com.fuctura.entity.Aluno;
import br.com.fuctura.infrastructure.DatabaseFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {

	private final Connection c = DatabaseFactory.getConnection();

	public void persist(Aluno aluno) throws SQLException {
		String sql = "INSERT INTO aluno (matricula, celular, nome, idade) VALUES (gerar_matricula(), ?, ?, ?)";
		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, aluno.getCelular());
			ps.setString(2, aluno.getNome());
			ps.setInt(3, aluno.getIdade());
			ps.executeUpdate();
		}
	}

	public List<Aluno> findAll() throws SQLException {
		String sql = "SELECT * FROM aluno ORDER BY nome ASC";
		try (PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

			List<Aluno> alunos = new ArrayList<>();

			while (rs.next()) {
				Aluno aluno = new Aluno();
				aluno.setMatricula(rs.getString("matricula"));
				aluno.setNome(rs.getString("nome"));
				aluno.setIdade(rs.getInt("idade"));
				aluno.setCelular(rs.getString("celular"));
				alunos.add(aluno);
			}
			return alunos;
		}
	}

	public Aluno findByMatricula(String matricula) throws SQLException {
		String sql = "SELECT * FROM aluno WHERE matricula = ?";

		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, matricula);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					Aluno aluno = new Aluno();
					aluno.setMatricula(rs.getString("matricula"));
					aluno.setNome(rs.getString("nome"));
					aluno.setCelular(rs.getString("celular"));
					aluno.setIdade(rs.getInt("idade"));
					return aluno;
				}
			}
		}
		return null;
	}

	public void update(Aluno aluno) throws SQLException {
		if (aluno.getNome() != null && !aluno.getNome().trim().isEmpty()) {
			String sql = "UPDATE aluno SET nome = ? WHERE matricula = ?";
			try (PreparedStatement ps = c.prepareStatement(sql)) {
				ps.setString(1, aluno.getNome());
				ps.setString(2, aluno.getMatricula());
				ps.executeUpdate();
			}
		}

		if (aluno.getIdade() > 0) {
			String sql = "UPDATE aluno SET idade = ? WHERE matricula = ?";
			try (PreparedStatement ps = c.prepareStatement(sql)) {
				ps.setInt(1, aluno.getIdade());
				ps.setString(2, aluno.getMatricula());
				ps.executeUpdate();
			}
		}

		if (aluno.getCelular() != null && !aluno.getCelular().trim().isEmpty()) {
			String sql = "UPDATE aluno SET celular = ? WHERE matricula = ?";
			try (PreparedStatement ps = c.prepareStatement(sql)) {
				ps.setString(1, aluno.getCelular());
				ps.setString(2, aluno.getMatricula());
				ps.executeUpdate();
			}
		}
	}

	public void delete(Aluno aluno) throws SQLException {
		String sql = "DELETE FROM aluno WHERE matricula = ?";

		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, aluno.getMatricula());
			ps.executeUpdate();
		}
	}
}
