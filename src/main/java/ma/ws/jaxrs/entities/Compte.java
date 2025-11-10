package ma.ws.jaxrs.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Compte {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double solde;

    private LocalDate dateCreation;

    @Enumerated(EnumType.STRING)
    private TypeCompte type;

    @PrePersist
    void prePersist() {
        if (dateCreation == null) dateCreation = LocalDate.now();
    }
}
