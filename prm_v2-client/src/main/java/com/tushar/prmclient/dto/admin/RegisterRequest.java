package com.tushar.prmclient.dto.admin;

public class RegisterRequest {

    private String fullName;
    private String email;
    private String username;
    private String password;
    private Long roleId;
    private Department department;

    public RegisterRequest() {
    }

    public RegisterRequest(String fullName, String email, String username, String password, Long roleId,
                            Department department) {
        this.fullName = fullName;
        this.email = email;
        this.username = username;
        this.password = password;
        this.roleId = roleId;
        this.department = department;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}
