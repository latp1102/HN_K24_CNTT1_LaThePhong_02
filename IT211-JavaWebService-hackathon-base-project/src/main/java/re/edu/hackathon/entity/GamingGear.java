package re.edu.hackathon.entity;

import jakarta.persistence.*;
import lombok.*;
import re.edu.hackathon.common.Type;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "gaming_gear")
public class GamingGear {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String product_name;
    private String serial_code;
    private Double price;
    @Enumerated(EnumType.STRING)
    private Type type;
    private boolean is_deleted;
}
