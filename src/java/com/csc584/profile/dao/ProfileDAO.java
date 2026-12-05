package com.csc584.profile.dao;

import com.csc584.profile.model.ProfileBean;
import com.csc584.profile.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * All JDBC operations on the Profile table (insert, retrieve, search,
 * filter, update, delete). Every query uses PreparedStatement to avoid
 * SQL injection.
 */
public class ProfileDAO {

    private static final String COLUMNS =
            "studentID, name, programme, email, hobbies, introduction";

    /** INSERT a new profile. */
    public boolean insert(ProfileBean p) throws SQLException {
        String sql = "INSERT INTO Profile (" + COLUMNS + ") VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getStudentID());
            ps.setString(2, p.getName());
            ps.setString(3, p.getProgramme());
            ps.setString(4, p.getEmail());
            ps.setString(5, p.getHobbies());
            ps.setString(6, p.getIntroduction());
            return ps.executeUpdate() > 0;
        }
    }

    /** SELECT one profile by Student ID (null if not found). */
    public ProfileBean findById(String studentID) throws SQLException {
        String sql = "SELECT " + COLUMNS + " FROM Profile WHERE studentID = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, studentID);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public boolean exists(String studentID) throws SQLException {
        return findById(studentID) != null;
    }

    /** SELECT all profiles. */
    public List<ProfileBean> findAll() throws SQLException {
        return search(null, null, null);
    }

    /**
     * Search + filter in one query. Any argument that is null/blank is ignored.
     *
     * @param keyword   matches Student ID OR Name (partial, case-insensitive)  [Option A]
     * @param programme exact programme match                                    [Option D]
     * @param hobby     partial match inside the hobbies column                  [Option D]
     */
    public List<ProfileBean> search(String keyword, String programme, String hobby)
            throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT " + COLUMNS + " FROM Profile WHERE 1=1");
        List<String> params = new ArrayList<>();

        if (notBlank(keyword)) {
            sql.append(" AND (studentID LIKE ? OR name LIKE ?)");
            String like = "%" + keyword.trim() + "%";
            params.add(like);
            params.add(like);
        }
        if (notBlank(programme)) {
            sql.append(" AND programme = ?");
            params.add(programme.trim());
        }
        if (notBlank(hobby)) {
            sql.append(" AND hobbies LIKE ?");
            params.add("%" + hobby.trim() + "%");
        }
        sql.append(" ORDER BY name");

        List<ProfileBean> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setString(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(map(rs));
                }
            }
        }
        return list;
    }

    /** Distinct programmes, used to fill the filter drop-down. */
    public List<String> findProgrammes() throws SQLException {
        String sql = "SELECT DISTINCT programme FROM Profile ORDER BY programme";
        List<String> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getString(1));
            }
        }
        return list;
    }

    /** UPDATE an existing profile (Student ID is the key and cannot change). */
    public boolean update(ProfileBean p) throws SQLException {
        String sql = "UPDATE Profile SET name = ?, programme = ?, email = ?, "
                   + "hobbies = ?, introduction = ? WHERE studentID = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getProgramme());
            ps.setString(3, p.getEmail());
            ps.setString(4, p.getHobbies());
            ps.setString(5, p.getIntroduction());
            ps.setString(6, p.getStudentID());
            return ps.executeUpdate() > 0;
        }
    }

    /** DELETE a profile. */
    public boolean delete(String studentID) throws SQLException {
        String sql = "DELETE FROM Profile WHERE studentID = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, studentID);
            return ps.executeUpdate() > 0;
        }
    }

    private ProfileBean map(ResultSet rs) throws SQLException {
        return new ProfileBean(
                rs.getString("studentID"),
                rs.getString("name"),
                rs.getString("programme"),
                rs.getString("email"),
                rs.getString("hobbies"),
                rs.getString("introduction"));
    }

    private boolean notBlank(String s) {
        return s != null && !s.trim().isEmpty();
    }
}
