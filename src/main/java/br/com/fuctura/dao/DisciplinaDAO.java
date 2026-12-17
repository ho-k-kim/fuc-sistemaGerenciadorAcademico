package br.com.fuctura.dao;

import br.com.fuctura.entity.Disciplina;
import br.com.fuctura.infrastructure.DatabaseFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DisciplinaDAO {

	private final Connection c = DatabaseFactory.getConnection();

	public void persist(Disciplina disciplina) throws SQLException {
		String sql = "INSERT INTO disciplina (nome, carga_horaria, codigo, professor_matricula) VALUES (?, ?, ?, ?)";
		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, disciplina.getNome());
			ps.setString(2, disciplina.getCargaHoraria());
			ps.setString(3, disciplina.getCodigo());
			ps.setString(4, disciplina.getProfessorMatricula());
			ps.executeUpdate();
		}
	}

	public List<Disciplina> findAll() throws SQLException {
		String sql = "SELECT * FROM disciplina ORDER BY nome ASC";
		try (PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

			List<Disciplina> disciplinas = new ArrayList<>();

			while (rs.next()) {
				Disciplina disciplina = new Disciplina();
				disciplina.setNome(rs.getString("nome"));
				disciplina.setCargaHoraria(rs.getString("carga_horaria"));
				disciplina.setCodigo(rs.getString("codigo"));
				disciplina.setProfessorMatricula(rs.getString("professor_matricula"));
				disciplinas.add(disciplina);
			}
			return disciplinas;
		}
	}

	public Disciplina findByCodigo(String codigo) throws SQLException {
		String sql = "SELECT * FROM disciplina WHERE codigo = ?";

		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, codigo);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					Disciplina disciplina = new Disciplina();
					disciplina.setNome(rs.getString("nome"));
					disciplina.setCargaHoraria(rs.getString("carga_horaria"));
					disciplina.setCodigo(rs.getString("codigo"));
					disciplina.setProfessorMatricula(rs.getString("professor_matricula"));
					return disciplina;
				}
			}
		}
		return null;
	}

	public void update(Disciplina disciplina) throws SQLException {
		if (disciplina.getNome() != null && !disciplina.getNome().trim().isEmpty()) {
			String sql = "UPDATE disciplina SET nome = ? WHERE codigo = ?";
			try (PreparedStatement ps = c.prepareStatement(sql)) {
				ps.setString(1, disciplina.getNome());
				ps.setString(2, disciplina.getCodigo());
				ps.executeUpdate();
			}
		}

		if (disciplina.getCargaHoraria() != null && !disciplina.getCargaHoraria().trim().isEmpty()) {
			String sql = "UPDATE disciplina SET carga_horaria = ? WHERE codigo = ?";
			try (PreparedStatement ps = c.prepareStatement(sql)) {
				ps.setString(1, disciplina.getCargaHoraria());
				ps.setString(2, disciplina.getCodigo());
				ps.executeUpdate();
			}
		}

		if (disciplina.getProfessorMatricula() != null && !disciplina.getProfessorMatricula().trim().isEmpty()) {
			String sql = "UPDATE disciplina SET professor_matricula = ? WHERE codigo = ?";
			try (PreparedStatement ps = c.prepareStatement(sql)) {
				ps.setString(1, disciplina.getProfessorMatricula());
				ps.setString(2, disciplina.getCodigo());
				ps.executeUpdate();
			}
		}
	}

	public void delete(Disciplina disciplina) throws SQLException {
		String sql = "DELETE FROM disciplina WHERE codigo = ?";

		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, disciplina.getCodigo());
			ps.executeUpdate();
		}
	}
}
