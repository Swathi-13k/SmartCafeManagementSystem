public class MenuItem {

    int id;
    String name;
    int price;

    MenuItem(int id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    void displayItem() {
        System.out.println(id + ". " + name + " - ₹" + price);
    }
}