package br.com.fuctura.dao;

import br.com.fuctura.entity.Professor;
import br.com.fuctura.infrastructure.DatabaseFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProfessorDAO {

	private final Connection c = DatabaseFactory.getConnection();

	public void persist(Professor professor) throws SQLException {
		String sql = "INSERT INTO professor (nome, telefone, matricula) VALUES (?, ?, ?)";
		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, professor.getNome());
			ps.setString(2, professor.getTelefone());
			ps.setString(3, professor.getMatricula());
			ps.executeUpdate();
		}
	}

	public List<Professor> findAll() throws SQLException {
		String sql = "SELECT * FROM professor ORDER BY nome ASC";
		try (PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

			List<Professor> professores = new ArrayList<>();

			while (rs.next()) {
				Professor professor = new Professor();
				professor.setNome(rs.getString("nome"));
				professor.setTelefone(rs.getString("telefone"));
				professor.setMatricula(rs.getString("matricula"));
				professores.add(professor);
			}
			return professores;
		}
	}

	public Professor findByMatricula(String matricula) throws SQLException {
		String sql = "SELECT * FROM professor WHERE matricula = ?";

		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, matricula);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					Professor professor = new Professor();
					professor.setNome(rs.getString("nome"));
					professor.setTelefone(rs.getString("telefone"));
					professor.setMatricula(rs.getString("matricula"));
					return professor;
				}
			}
		}
		return null;
	}

	public void update(Professor professor) throws SQLException {
		if (professor.getNome() != null && !professor.getNome().trim().isEmpty()) {
			String sql = "UPDATE professor SET nome = ? WHERE matricula = ?";
			try (PreparedStatement ps = c.prepareStatement(sql)) {
				ps.setString(1, professor.getNome());
				ps.setString(2, professor.getMatricula());
				ps.executeUpdate();
			}
		}

		if (professor.getTelefone() != null && !professor.getTelefone().trim().isEmpty()) {
			String sql = "UPDATE professor SET telefone = ? WHERE matricula = ?";
			try (PreparedStatement ps = c.prepareStatement(sql)) {
				ps.setString(1, professor.getTelefone());
				ps.setString(2, professor.getMatricula());
				ps.executeUpdate();
			}
		}
	}

	public void delete(Professor professor) throws SQLException {
		String sql = "DELETE FROM professor WHERE matricula = ?";

		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, professor.getMatricula());
			ps.executeUpdate();
		}
	}
}