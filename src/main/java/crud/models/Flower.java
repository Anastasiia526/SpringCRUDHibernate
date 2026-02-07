package crud.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "homeFlowers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Flower {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Size(min = 1, max = 100)
    @NotEmpty(message = "Name should not be empty")
    private String name;

    @Column(name = "latin_name")
    private String latinName;


    @Size(min = 1, max = 20, message = "Type should be up between 1 to 20 characters")
    private String type;

    @Size(min = 1, max = 20, message = "Room should be up between 1 to 20 characters")
    private String room;


    @Size(min = 1, max = 15, message = "Healthy status should be up between 1 to 15 characters")
@Column(name = "health_status")
    private String healthStatus;
}
