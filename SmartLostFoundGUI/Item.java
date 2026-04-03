package model;

public class Item {
    private String name;
    private String location;
    private String status;

    public Item(String name, String location, String status) {
        this.name = name;
        this.location = location;
        this.status = status;
    }

    public String getName(){ return name; }
    public String getLocation(){ return location; }
    public String getStatus(){ return status; }

    public void setStatus(String status){
        this.status = status;
    }
}