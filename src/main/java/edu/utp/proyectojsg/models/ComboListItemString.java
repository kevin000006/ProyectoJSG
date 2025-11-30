package edu.utp.proyectojsg.models;


public class ComboListItemString {
    
    private String id;
    private String text;

    public ComboListItemString() {
    }

    public ComboListItemString(String id, String text) {
        this.id = id;
        this.text = text;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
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
        
        ComboListItemString that = (ComboListItemString)obj;
        
        return id.equals(that.id);
        
    }
    
    
}
