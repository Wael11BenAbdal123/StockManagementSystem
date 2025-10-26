/**
 * Element class - Base class for stock management elements
 * Author: Wael Ben Abdallah
 * Email: benabdallah.wael@isaas.u-sfax.tn
 */

public abstract class Element {
    // Common attributes for all stock elements
    protected int id;
    protected String description;
    
    /**
     * Default constructor
     */
    public Element() {
    }
    
    /**
     * Constructor with parameters
     * @param id Element identifier
     * @param description Element description
     */
    public Element(int id, String description) {
        this.id = id;
        this.description = description;
    }
    
    /**
     * Get element ID
     * @return Element ID
     */
    public int getId() {
        return id;
    }
    
    /**
     * Set element ID
     * @param id Element ID
     */
    public void setId(int id) {
        this.id = id;
    }
    
    /**
     * Get element description
     * @return Element description
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Set element description
     * @param description Element description
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * Abstract method to display element information
     */
    public abstract void afficher();
    
    /**
     * Abstract method to validate element data
     * @return true if valid, false otherwise
     */
    public abstract boolean valider();
    
    @Override
    public String toString() {
        return "Element{id=" + id + ", description='" + description + "'}";
    }
}
