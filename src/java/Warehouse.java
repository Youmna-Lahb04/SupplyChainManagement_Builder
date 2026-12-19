package java;

public class Warehouse {
    String stock;
    String employee;
     Warehouse( String stock, String employee) {
         this.stock = stock;
         this.employee = employee;
     }
     public  static WarehouseCreator builder(){
         return new WarehouseCreator();
     }
     public String report(){
         return stock + "-" + employee;
     }

     //pour le calcul de la somme des stcoks  , on ne peut pas juste concatener les chaines
     public int getStock(){
         return Integer.parseInt(stock);
     }

}
