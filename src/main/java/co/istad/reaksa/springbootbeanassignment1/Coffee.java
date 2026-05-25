package co.istad.reaksa.springbootbeanassignment1;


import lombok.Getter;
import lombok.Setter;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;



@Getter
@Setter
@Component
@Scope("prototype")
public class Coffee {
    private String code;
    private String name;
    private Double price;
    private Boolean isAvailable;

}
