package sn.supdeco.academieapi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Cours {

    @Id
    private Long id;
    private String code;
    private String intitule;
    private int credits;

}
