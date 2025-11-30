package edu.utp.proyectojsg.models;


public class ComboListItem {
    
    private int id;
    private String text;

    public ComboListItem() {
    }

    public ComboListItem(int id, String text) {
        this.id = id;
        this.text = text;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return text;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id);
    }

    @Override
    public boolean equals(Object obj) {
    
        if (this == obj) return true;        
        if (obj == null || getClass() != obj.getClass()) return false;
        
        ComboListItem that = (ComboListItem)obj;
        
        return id == that.id;
        
    }
    
    
    
    
}
