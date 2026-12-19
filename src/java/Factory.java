package java;

import java.util.ArrayList;
import java.util.List;

public class Factory {
    String country;
    //String[] warehouses;
    List<Warehouse> warehouses;
     Factory(String country,List <Warehouse> warehouses) {
         this.country=country;
        this.warehouses=warehouses;
    }
    public static FactoryCreator builder() {
        return new FactoryCreator();
    }
    public String report (){
        StringBuilder sb = new StringBuilder();
        String prefix = country.substring(0, 1);
        sb.append(prefix).append(":<");
        for (int i = 0; i < warehouses.size(); i++) {
            if (i > 0) {
                sb.append(",");
            }
            Warehouse w = warehouses.get(i);
            sb.append(prefix)
                    .append("e")
                    .append(i + 1)
                    .append(":")
                    .append(w.report());
        }
        sb.append(">");
        return sb.toString();
    }
    public int stock(){
         //somme de tous les stockes des warehouses dans une factoruy
        int somme=0;
        for (Warehouse warehouse:warehouses){
            somme+=warehouse.getStock();
        }
         return somme;
    }
}
