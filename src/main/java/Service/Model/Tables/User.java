package Service.Model.Tables;

import Service.Core.CurrentDateTime;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;


import jakarta.persistence.*;

@Getter
@Setter
@Entity(name="tSYS_User1")
@Table(name="tSYS_User1")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class User {



    @Column(name = "anID")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "acName")
    private String name;

    @Column(name = "acLastName")
    private String lastName;

    @Column(name = "acLoginName")
    private String loginName;

    @Column(name = "acMail")
    private String mail;

    @Column(name = "acPassword")
    private String password;

    @Column(name = "acSalt")
    private String salt;

    @Column(name = "anIDAccessLevel")
    private Long idAccessLevel;

    @Column(name = "anIDSecurityLevel")
    private Long idSecurityLevel;

    @Column(name = "anIDDepartment", insertable=false, updatable=false)
    private Long idDepartment;



    @Column(name = "abActive")
    private boolean active;

    @Column(name = "acINGCommercialistName")
    private String ingCommercialistName;

    @Column(name = "anIDUserInserted")
    private Integer userInserted = 1;

    @Column(name = "anIDUserUpdated")
    private Integer userUpdated = 1;

    @Column(name = "adDateInserted")
    private String dateInserted = new CurrentDateTime().getDatetime();

    @Column(name = "adDateUpdated")
    private String dateUpdated = new CurrentDateTime().getDatetime();

    @Column(name = "anIDBFUser")
    private Long idBFUser;

    @Column(name="acINGUserName")
    private String ingUserName;

    @Column(name="acINGPassword")
    private String ingPassword;

    @Column(name="acBFPassword")
    private String bfPassword;
}