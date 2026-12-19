package java;

import java.util.ArrayList;
import java.util.List;

public class CompanyCreator {
     String ceo;
     List<Factory> factories = new ArrayList<>();
   public CompanyCreator ceo (String ceo){
       this.ceo=ceo;
       return this;
   }
   public CompanyCreator factory(String country,String... data){
       FactoryCreator fc= Factory.builder()
               .country(country);
       for (int i = 0; i < data.length; i += 2) {

           String stock = data[i];
           String employee = data[i + 1];

           fc.warehouses(stock, employee);
       }

       Factory factory = fc.build();

       factories.add(factory);

       return this;
   }

   public Company build(){
       return new Company(ceo,factories);
   }
}
