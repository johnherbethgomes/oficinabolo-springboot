package br.com.sistema.model.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity(name="tbusuariologar")
public class UsuarioLogarEntity {
    @Id
    @Column(name = "Userlog_login")
    private String username;

    @Column(name = "UserLog_senha")
    private String password;



//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//        if(this.role == UserRole.ADMIN){
//            return List.of(new SimpleGrantedAuthority("ROLE_ADMIN"),new SimpleGrantedAuthority("ROLE_USER"));
//        }else {
//            return List.of(new SimpleGrantedAuthority("ROLE_USER"));
//        }
//    }
//    @Override
//    public String getPassword() {
//        return senha;
//    }
//
//    @Override
//    public String getUsername() {
//        return login;
//    }
//
//    @Override
//    public boolean isAccountNonExpired() {
//        return true;
//    }
//
//    @Override
//    public boolean isAccountNonLocked() {
//        return true;
//    }
//
//    @Override
//    public boolean isCredentialsNonExpired() {
//        return true;
//    }
//
//    @Override
//    public boolean isEnabled() {
//        return true;
//    }

}
