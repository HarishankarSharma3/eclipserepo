package max;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import xmlread.ClientClass;

public class ClientBO {

    public boolean isApplicable(ClientClass c) {
        String name = c.getName();
        String adhar = c.getAdhar();
        String dob = c.getDob();
        String gender = c.getGender();
        String type = c.getType();
        int age = c.getAge();
        int amount = 0;
        int dbAge = 0;
        int dbAmount = 0;

        try (Connection con = ConUtility.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT amount, age FROM client WHERE type = ?")) {

            ps.setString(1, type);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    dbAge = rs.getInt("age");
                    dbAmount = rs.getInt("amount");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

        if ((type.equalsIgnoreCase("oldage") || type.equalsIgnoreCase("Widow") || type.equalsIgnoreCase("Handicap")) 
            && age >= dbAge) {
            amount = dbAmount;
        }

        ClientDTO cdto = new ClientDTO();
        cdto.setName(name);
        cdto.setAdhar(adhar);
        cdto.setDob(dob);
        cdto.setAge(age);
        cdto.setGender(gender);
        cdto.setAmount(amount);
        cdto.setApprove(amount > 0 ? "approved" : "not approved");
        cdto.setEntry(LocalDate.now().toString());
        cdto.setStatus(0);
        cdto.setType(type);

        UserDAO udao = new UserDAO();
        return udao.insertData(cdto);
    }

    public boolean generateAmount(ClientClass c) {
        int amount = 0;
        int dbAge = 0;
        int dbAmount = 0;
        String type = c.getType();
        int age = c.getAge();
        
        try (Connection con = ConUtility.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT amount, age FROM client WHERE type = ?")) {

            ps.setString(1, type);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    dbAge = rs.getInt("age");
                    dbAmount = rs.getInt("amount");
                }
            }

            if ((type.equalsIgnoreCase("oldage") || type.equalsIgnoreCase("Widow") || type.equalsIgnoreCase("Handicap")) 
                && age >= dbAge) {
                amount = dbAmount;
            }

            try (PreparedStatement updateStmt = con.prepareStatement("UPDATE client SET amount = ? WHERE adhar = ?")) {
                updateStmt.setInt(1, amount);
                updateStmt.setString(2, c.getAdhar());
                int rowsUpdated = updateStmt.executeUpdate();
                return rowsUpdated > 0;
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public BigDecimal getAmountByType(String type) {
        if (type == null) {
            return BigDecimal.ZERO;
        }

        switch (type.toLowerCase()) {
            case "widow":
                return BigDecimal.valueOf(400);
            case "oldage":
                return BigDecimal.valueOf(1000);
            case "handicap":
                return BigDecimal.valueOf(800);
            default:
                return BigDecimal.ZERO; // or throw an exception
        }
    }
}
