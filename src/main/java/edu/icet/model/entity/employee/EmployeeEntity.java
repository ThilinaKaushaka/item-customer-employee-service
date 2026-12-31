package edu.icet.model.entity.employee;

import edu.icet.util.UserRole;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString
@Entity
@Table(name = "employee")
public class EmployeeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private Date birthDay;
    private String address;

    @Column(unique = true,nullable = false)
    private String tpNo;

    private UserRole role;
    private String passWord;
    @Column(unique = true,nullable = false)
    private String email;

    private Boolean isDisable;
    private Date connectedDate;
    private Date resignationDate;
    private Double salary;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPassWord() { return passWord; }
    public void setPassWord(String passWord) { this.passWord = passWord; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public UserRole getRole() { return role; }
    public void setRole(UserRole role) { this.role = role; }
    public Boolean getIsDisable() { return isDisable; }
    public void setIsDisable(Boolean isDisable) { this.isDisable = isDisable; }
}
