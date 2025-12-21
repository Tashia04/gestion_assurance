package repository.implement;

import entity.Assurance;
import repository.Database;
import repository.IAssurance;
import repository.ICrud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AssuranceRepository implements ICrud<Assurance> {
    private Connection connection;

    public AssuranceRepository() {
        this.connection = new Database().getConnection();
    }

    @Override
    public List<Assurance> getAll() {
        List<Assurance> assurances = new ArrayList<>();
        String sql = "select * from assurance";
        try {
            PreparedStatement pstmt= this.connection.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();//recuperer le resultat de type assurance
            while(rs.next()){// on va parcourir le rs
                assurances.add(castAssurance(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }
        return assurances;

    }



    @Override
    public void insert(Assurance assurance) {
        String sql = "INSERT INTO assurance(\"numeroContrat\",\"nomClient\",\"montantCotisation\") VALUES (?,?,?)";

        try {
            PreparedStatement statement= this.connection.prepareStatement(sql);
            statement.setString(1, assurance.getNumeroContrat());
            statement.setString(2, assurance.getNomClient());
            statement.setDouble(3,assurance.getMontantCotisation());
            statement.executeUpdate();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM assurance WHERE id = ?";
        try {
            PreparedStatement statement = this.connection.prepareStatement(sql);
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Assurance get(int id) {
        Assurance assurance = null;
        String sql = "Select * from assurance where id = ?";
        try {
            PreparedStatement statement = this.connection.prepareStatement(sql);
            statement.setInt(1, id);
            ResultSet rs = statement.executeQuery();
            while(rs.next()){
                 assurance =castAssurance(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return assurance;
    }

    @Override
    public void update(Assurance assurance) {
        String sql ="Update assurance set nomClient=?,montantCotisation=? where id = ?";
        try {
            PreparedStatement statement =this.connection.prepareStatement(sql);
            statement.setString(1, assurance.getNomClient());
            statement.setDouble(2,assurance.getMontantCotisation());
            statement.setInt(3,assurance.getId());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
    private Assurance castAssurance(ResultSet rs) throws SQLException {
        Assurance assurance = new Assurance(
                rs.getInt("id"),
                rs.getString("numeroContrat"),
                rs.getString("nomClient"),
                rs.getDouble("montantCotisation")


        );
        return assurance;
    }

}
