package model;

public class Map {
    private int id;
    private String name;
    private int sites;

    public Map (){

    }

    public Map(int id, String name, int sites){
        setId(id);
        setName(name);
        setSites(sites);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSites() {
        return sites;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSites(int sites) {
        this.sites = sites;
    }

    public void showData(){
        System.out.println("Map name: " + name);
        System.out.println("Sites: " + sites);
        System.out.println();
    }
}
