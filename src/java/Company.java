package java;

import java.util.ArrayList;
import java.util.List;

public class Company {
    String ceo;
    List<Factory> factories;
     Company(String ceo, List<Factory> factories) {
        this.ceo = ceo;
        this.factories=factories;
    }
    public String report() {
        StringBuilder sb = new StringBuilder();
        sb.append(ceo.replace(" ", ""));
        sb.append(":|");
        for (int i = 0; i < factories.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(factories.get(i).report());
        }
        sb.append("|");
        return sb.toString();
    }
    public int currentProductionCapacity() {
        int somme = 0;
        for (Factory factory : factories) {
            somme += factory.stock();
        }
        return somme;
    }
    public static CompanyCreator builder(){
        return new CompanyCreator();
    }
}
