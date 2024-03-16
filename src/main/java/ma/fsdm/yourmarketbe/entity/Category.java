package ma.fsdm.yourmarketbe.entity;

public class Category {
    private int id;
    private String name;
    private static int c;

    public Category(String name) {
        this.id = ++c;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


}
