package ra.web.entity;

import lombok.*;

import javax.persistence.*;

@Entity
@Table(name = "customers")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password;
    private String email;
    private String phone;
    private Boolean status = true;
    @Enumerated(EnumType.STRING)
    private Role role;

}
