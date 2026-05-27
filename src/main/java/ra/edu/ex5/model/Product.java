package ra.edu.ex5.model;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JacksonXmlRootElement(localName = "product")
public class Product {
    private Long id;
    private String name;
    private Double price;
    private Integer quantity;
}