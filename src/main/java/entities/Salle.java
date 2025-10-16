package entities;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "salles")
public class Salle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String code;

    @OneToMany(mappedBy = "salle", fetch = FetchType.EAGER)
    private List<Machine> machines;

    public Salle(String a1) {
    }

    public Salle() {

    }

    public String getCode() {
        return "";
    }

    public Machine[] getMachines() {
        return new Machine[0];
    }

    public void setCode(String a101) {
    }

    public int getId() {
        return 0;
    }

    // Constructeurs, getters et setters
}