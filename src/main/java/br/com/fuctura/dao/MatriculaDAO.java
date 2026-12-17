package br.com.fuctura.dao;

import br.com.fuctura.entity.Matricula;
import br.com.fuctura.infrastructure.DatabaseFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MatriculaDAO {

	private final Connection c = DatabaseFactory.getConnection();

	public void persist(Matricula matricula) throws SQLException {
		String sql = "INSERT INTO matricula (data_matricula, aluno_matricula, disciplina_codigo) VALUES (?, ?, ?)";
		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setObject(1, matricula.getDataMatricula());
			ps.setString(2, matricula.getAlunoMatricula());
			ps.setString(3, matricula.getDisciplinaCodigo());
			ps.executeUpdate();
		}
	}

	public List<Matricula> findAll() throws SQLException {
		String sql = "SELECT * FROM matricula ORDER BY id ASC";
		try (PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

			List<Matricula> matriculas = new ArrayList<>();

			while (rs.next()) {
				Matricula matricula = new Matricula();
				matricula.setId(rs.getInt("id"));
				matricula.setDataMatricula(rs.getObject("data_matricula", LocalDate.class));
				matricula.setAlunoMatricula(rs.getString("aluno_matricula"));
				matricula.setDisciplinaCodigo(rs.getString("disciplina_codigo"));
				matriculas.add(matricula);
			}
			return matriculas;
		}
	}

	public Matricula findById(Integer id) throws SQLException {
		String sql = "SELECT * FROM matricula WHERE id = ?";

		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setInt(1, id);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					Matricula matricula = new Matricula();
					matricula.setId(rs.getInt("id"));
					matricula.setDataMatricula(rs.getObject("data_matricula", LocalDate.class));
					matricula.setAlunoMatricula(rs.getString("aluno_matricula"));
					matricula.setDisciplinaCodigo(rs.getString("disciplina_codigo"));
					return matricula;
				}
			}
		}
		return null;
	}

	public void update(Matricula matricula) throws SQLException {
		if (matricula.getDataMatricula() != null) {
			String sql = "UPDATE matricula SET data_matricula = ? WHERE id = ?";
			try (PreparedStatement ps = c.prepareStatement(sql)) {
				ps.setObject(1, matricula.getDataMatricula());
				ps.setInt(2, matricula.getId());
				ps.executeUpdate();
			}
		}

		if (matricula.getAlunoMatricula() != null && !matricula.getAlunoMatricula().trim().isEmpty()) {
			String sql = "UPDATE matricula SET aluno_matricula = ? WHERE id = ?";
			try (PreparedStatement ps = c.prepareStatement(sql)) {
				ps.setString(1, matricula.getAlunoMatricula());
				ps.setInt(2, matricula.getId());
				ps.executeUpdate();
			}
		}

		if (matricula.getDisciplinaCodigo() != null && !matricula.getDisciplinaCodigo().trim().isEmpty()) {
			String sql = "UPDATE matricula SET disciplina_codigo = ? WHERE id = ?";
			try (PreparedStatement ps = c.prepareStatement(sql)) {
				ps.setString(1, matricula.getDisciplinaCodigo());
				ps.setInt(2, matricula.getId());
				ps.executeUpdate();
			}
		}
	}

	public void delete(Matricula matricula) throws SQLException {
		String sql = "DELETE FROM matricula WHERE id = ?";

		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setInt(1, matricula.getId());
			ps.executeUpdate();
		}
	}
}
