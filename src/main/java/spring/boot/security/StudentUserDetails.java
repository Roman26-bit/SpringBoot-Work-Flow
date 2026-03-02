package spring.boot.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import spring.boot.model.Student;

import java.util.Collection;
import java.util.Collections;


public class StudentUserDetails implements UserDetails {

    public StudentUserDetails(Student student) {
        this.student = student;
    }
    private final Student student;

    @Override
    public String getUsername() {
        return student.getUsn();
    }

    @Override
    public String getPassword() {
        return student.getPassword();
    }

    public Student getStudent() {
        return student;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptyList();
    }

    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled() { return true; }

    @Override
    public String toString() {
        return "StudentUserDetails{" +
                "student=" + student +
                '}';
    }


}


