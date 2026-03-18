package hu.szamalk.model;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Szavak {
    String filename;
    String[] szavak;

    public Szavak(){
        filename = "";
        szavak = new String[0];
    }

    public boolean load(){
        boolean both = false;
        String st = "";
        try {
            Path p = Paths.get(filename);
            st = Files.readString(p);
        } catch (Exception ex){

        }
        if(!st.isEmpty()){
            st = st.replaceAll("\n", "");
            this.szavak = st.split(" ");
        }
        return both;
    }

    public String[] getSzavak(){
        return this.szavak.clone();
    }

    public int getLeghosszabbSzo(){
        int legSz = -1;
        int legMx = 0;
        for(int i = 0; i<szavak.length; i++){
            if(szavak[i].length() > legMx) legSz = i;
        }
        return legSz;
    }

    public int getHanybanVanE(){
        int hany = 0;
        boolean hav = false;
        for(int i = 0; i < szavak.length; i++){
            hav = false;
            for(int j = 0; !hav && j < szavak[i].length(); j++){
                hav = szavak[i].charAt(j) == 'e';
                if(hav) hany++;
            }
        }
        return hany;
    }

    public boolean doCsere(int szo){
        boolean both = szo > -1 && szo < szavak.length && szavak[szo].length() > 2;
        if(both){
            String sz = szavak[szo];
            szavak[szo] = sz.charAt(sz.length()-1) + sz.substring(1, sz.length()-2) + sz.charAt(0);
        }
        return both;
    }

    public boolean getVanEgyformaSzo(){
        boolean van = false;
        for(int i = 0; !van && i < szavak.length; i++){
            for(int j = i+1; !van && j < szavak.length; j++){
                van = szavak[i].equals(szavak[j]);
            }
        }
        return van;
    }

    public int getMennyiBetu(){
        int ossz = 0;
        for(int i = 0; i < szavak.length; i++){
            ossz += szavak[i].length();
        }
        return ossz;
    }

    public int getMennyiBetu(int szo){
        return szo > -1 && szo < szavak.length ? szavak[szo].length() : -1;
    }
}
