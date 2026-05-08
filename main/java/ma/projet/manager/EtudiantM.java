package ma.projet.manager;

import ma.projet.connexion.Connexion;
import ma.projet.model.Etudiant;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EtudiantM {

    private Connection cn = Connexion.getCn();

    public boolean create(Etudiant o) {
        String sql = "INSERT INTO Etudiant (nom, prenom, sexe, filiere) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, o.getNom());
            ps.setString(2, o.getPrenom());
            ps.setString(3, o.getSexe());
            ps.setString(4, o.getFiliere());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erreur create : " + e.getMessage());
            return false;
        }
    }

    public boolean delete(Etudiant o) {
        String sql = "DELETE FROM Etudiant WHERE id = ?";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, o.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erreur delete : " + e.getMessage());
            return false;
        }
    }

    public boolean update(Etudiant o) {
        String sql = "UPDATE Etudiant SET nom=?, prenom=?, sexe=?, filiere=? WHERE id=?";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, o.getNom());
            ps.setString(2, o.getPrenom());
            ps.setString(3, o.getSexe());
            ps.setString(4, o.getFiliere());
            ps.setInt(5, o.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erreur update : " + e.getMessage());
            return false;
        }
    }

    public Etudiant findById(int id) {
        String sql = "SELECT * FROM Etudiant WHERE id = ?";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Etudiant(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("sexe"),
                        rs.getString("filiere"));
            }
        } catch (SQLException e) {
            System.out.println("Erreur findById : " + e.getMessage());
        }
        return null;
    }

    public List<Etudiant> findAll() {
        List<Etudiant> liste = new ArrayList<>();
        String sql = "SELECT * FROM Etudiant";
        try (Statement st = cn.createStatement();
                ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                liste.add(new Etudiant(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("sexe"),
                        rs.getString("filiere")));
            }
        } catch (SQLException e) {
            System.out.println("Erreur findAll : " + e.getMessage());
        }
        return liste;
    }
}