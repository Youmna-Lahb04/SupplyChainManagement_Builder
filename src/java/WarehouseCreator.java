package java;

public class WarehouseCreator {
    String stock;
    String employee;
    public WarehouseCreator employee(String employee){
        this.employee=employee;
        return this;
    }
    public WarehouseCreator stock(String stock){
        this.stock=stock;
        return this;
    }

    public Warehouse build(){
        return new  Warehouse(stock,employee);
    }

}
