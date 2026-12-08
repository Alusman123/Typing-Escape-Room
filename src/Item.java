public final class Item {
    private final String name;
    private final String use;

    public Item(String name, String use) {
        this.name = name;
        this.use = use;
    }

    public Item(String name) { //Constructor overloading
        this(name, "no known use");
    }

    public String getName() {
        return name;
    }

    public String getUse() {
        return use;
    }
}  //Everything here is final, what item you you find cant be changed (like a blueprint).