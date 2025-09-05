package co.com.crediya.model.user;

import co.com.crediya.model.role.Role;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder(toBuilder = true)
public class User {
    private String idUser;
    private String firstName;
    private String lastName;
    private String email;
    private String documentId;
    private String phoneNumber;
    private Role role;
    private BigDecimal baseSalary;
}
