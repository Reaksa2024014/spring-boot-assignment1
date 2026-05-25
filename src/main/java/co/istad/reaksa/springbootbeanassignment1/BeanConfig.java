package co.istad.reaksa.springbootbeanassignment1;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class BeanConfig {

    @Bean (name = "Latte")
    public Coffee myCoffee1(){
        Coffee myCoffee = new Coffee();
        myCoffee.setCode("110L");
        myCoffee.setName("Latte");
        myCoffee.setPrice(2.5);
        myCoffee.setIsAvailable(true);
        return myCoffee;
    };


    @Bean (name = "Mocha")
    public Coffee myCoffee2(){
        Coffee myCoffee = new Coffee();
        myCoffee.setCode("110M");
        myCoffee.setName("Mocha");
        myCoffee.setPrice(3.5);
        myCoffee.setIsAvailable(true);
        return myCoffee;
    };


    @Bean (name = "Americano")
    public Coffee myCoffee3(){
        Coffee myCoffee = new Coffee();
        myCoffee.setCode("110A");
        myCoffee.setName("Americano");
        myCoffee.setPrice(1.5);
        myCoffee.setIsAvailable(true);
        return myCoffee;
    };

    @Bean
    public ArrayList<Coffee> CoffeeList (Coffee Latte, Coffee Mocha, Coffee Americano){
        ArrayList<Coffee> myCoffeeList = new ArrayList<>();
        myCoffeeList.add(Latte);
        myCoffeeList.add(Mocha);
        myCoffeeList.add(Americano);
        return myCoffeeList;

    }






}
