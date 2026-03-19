package hu.szamalk.view;

public class SzavakV {
    public String MM(Mit m){
        String s = "";
        switch (m){
            case HanybanVanE:
                s = "Szavak mennyisége, amik tartalmaznak e betűt: ";
                break;
            case HanySzo:
                s = "Szavak mennyisége a szövegben: ";
                break;
        }
        return s;
    }

    public void Ertek(Mit m, int e){
        System.out.println(MM(m) + e);
    }

    public void f2_Leghosszabb(String szo){
        System.out.println("Leghoszabb szó: " + szo + " (" + szo.length() + " betű)");
    }

    public void f4_Csere(String szo1, String szo2){
        System.out.println("Eredeti szó: " + szo1);
        System.out.println("Felcserélt: " + szo2);
    }

    public void f5_VanEgyforma(boolean van){
        System.out.println((van ? "Van" : "Nincs") + " egyforma szó a szövegben.");
    }

    public void f6_MibolMennyiBetuSzovegben(){

    }

    public void f6_MibolMennyiBetuAdottSzoban(){

    }
}
