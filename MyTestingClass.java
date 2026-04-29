/**
 * Helper class to test HashTable with custom hashing logic.
 */
public class MyTestingClass {
    private int id;
    private String name;

    public MyTestingClass(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Requirement 1.2: Custom hashCode without using Objects.hash()
    @Override
    public int hashCode() {
        int hash = 17; // Start with a prime number
        hash = 31 * hash + id;
        hash = 31 * hash + (name != null ? name.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof MyTestingClass)) return false;
        MyTestingClass other = (MyTestingClass) obj;
        return id == other.id && (name != null ? name.equals(other.name) : other.name == null);
    }
}