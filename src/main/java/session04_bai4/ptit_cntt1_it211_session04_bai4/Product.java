package session04_bai4.ptit_cntt1_it211_session04_bai4;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Product{
    @Id
    private String id;
    private String name;
    private Double price;
    private Integer quantity;
    private Boolean status;
}
