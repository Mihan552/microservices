package com.ssau.userservice.dto;

import com.ssau.userservice.entity.User;

public class UserDto {
    private Long id;
    private String name;
    private String email;
    private String login;
    private String password;
    private String companyName;
    private Long companyId;
    private Boolean enabled;
    
    public UserDto() {}

    public UserDto(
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

    public Boolean getEnabled() { return enabled; }
    public void setEnabled(Boolean enabled) { this.enabled = enabled; }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public Long getCompanyId() { return companyId; }
    public void setCompanyId(Long companyId) { this.companyId = companyId; }

    public static User toEntity(UserDto dto) {
        return new User(
                dto.getId(),
                dto.getName(),
                dto.getEmail(),
                dto.getLogin(),
                dto.getPassword(),
                dto.getEnabled(),
                dto.getCompanyId()
        );
    }

    public static UserDto toDto(User user) {
        UserDto dto = new UserDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getLogin(),
                user.getPassword(),
                user.getEnabled(),
                user.getCompanyId()
        );
        return dto;
    }
}