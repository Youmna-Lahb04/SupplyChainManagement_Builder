package java;

import java.util.ArrayList;
import java.util.List;

public class FactoryCreator {
    String country;
    List<Warehouse> warehouses= new ArrayList<>();

    public FactoryCreator country(String country){
        this.country=country;
        return this;
    }
    public FactoryCreator warehouses(String stock, String employee) {
        Warehouse warehouse = Warehouse.builder()
                .stock(stock)
                .employee(employee)
                .build();
        warehouses.add(warehouse);
        return this;
    }

    public Factory build(){
        return new Factory(country,warehouses);

    }
}
