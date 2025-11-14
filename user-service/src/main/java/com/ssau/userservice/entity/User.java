package com.ssau.userservice.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "user", schema = "user-schema")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String login;

    @JsonIgnore
    private String password;

    private boolean enabled;
    private Long companyId;

    public User() {}

    public User(
    			Long id, 
    			String name, 
    			String email, 
    			String login, 
    			String password, 
    			Boolean enabled, 
    			Long companyId
    		   ) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.login = login;
        this.password = password;
        this.enabled = enabled;  
        this.companyId = companyId; 
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getLogin() { return login; }
    public String getPassword() { return password; }
    public boolean getEnabled() { return enabled; }
    public Long getCompanyId() { return companyId; }

    public void setName(String name) { this.name = name; }
    public void setLogin(String login) { this.login = login; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    public void setCompanyId(Long companyId) { this.companyId = companyId; }
}