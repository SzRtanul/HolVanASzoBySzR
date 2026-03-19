package hu.szamalk.model;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Szavak {
    private String filename;
    private String[] szavak;

    public Szavak(){
        filename = "";
        szavak = new String[0];
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public void setSzavak(String[] szavak) {
        this.szavak = szavak.clone();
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
            setSzavak(st);
        }
        return both;
    }

    public boolean setSzavak(String bst){
        String st = bst.replaceAll("\n", "");
        this.szavak = st.split(" ");
        return true;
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
        System.out.println("Kr: " + szavak[szo].length()
        );
        boolean both = szo > -1 && szo < szavak.length && szavak[szo].length() > 2;
        if(both){
            String sz = this.szavak[szo];
            this.szavak[szo] = sz.charAt(sz.length()-1) + sz.substring(1, sz.length()-1) + sz.charAt(0);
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
            ossz += szavak[i].length()+1;
        }
        return szavak.length > 0 ? ossz-1 : ossz;
    }

    public int getMennyiBetu(int szo){
        return szo > -1 && szo < szavak.length ? szavak[szo].length() : -1;
    }

    public Set<Character> getBetuSzoban(int szo){
        boolean both = szo >-1 && szo < szavak.length;
        if(!both) return null;
        Set<Character> ch = new HashSet<>();
        for(int i = 0; i < szavak[szo].length(); i++){
            ch.add(szavak[szo].charAt(i));
        }
        return ch;
    }

    public Map<Character, Integer> getMelyikbolHanySzoban(int szo){
        var ch = getBetuSzoban(szo);
        if(ch == null) return null;
        Map<Character, Integer> mch = new HashMap<>();
        for(Character c : ch){
            mch.put(c, 0);
        }
        for(int i = 0; i < szavak[szo].length(); i++){
            char sps = szavak[szo].charAt(i);
            mch.put(sps, mch.get(sps)+1);
        }
        return mch;
    }

    public Map<Character, Integer> getMelyikbolHanySzovegben(){
        Set<Character> ch = new HashSet<>();
        Map<Character, Integer> mch = new HashMap<>();
        for(int i = 0; i < szavak.length; i++){
            for(Map.Entry<Character, Integer> c : getMelyikbolHanySzoban(i).entrySet()){
                if(!ch.add(c.getKey())) mch.put(c.getKey(), 0);
                else mch.put(c.getKey(), mch.get(c.getKey()) + c.getValue());
            }
        }
        return mch;
    }
}
