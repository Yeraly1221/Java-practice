package org.example;

import java.util.Optional;

class Car{
    String name;
    Car(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


}

public class Optinal {
    /*
    public interface GlobalRateRepository extends JpaRepository<GlobalRate, Long>{
    Optional<GlobalRate> findByTrafficType(TrafficType trafficType);
     */
    /* Этот метод ишет тип тарифа и если найдет или же
    не найдет выкидывает Optional
     */
    // Optional это обертка для значений может и бить или же не быть

    public static void main(String[] args) {
        Car car = new Car("Lada");
        Optional<String> name = Optional.of(car.getName());

        String realName = name.orElse("no name");
        /*
        если есть значение возврашяет значение если нет то No name
         */
        System.out.println(realName);
    }



}
