public class ThirdPartyDisplay {
    private String name;
    private String data;

    public ThirdPartyDisplay(String name) {
        this.name = name;
        this.data = "";
    }

    public void updateData(String newData) {
        this.data = newData;
        display();
    }

    public void display() {
        System.out.println("Third Party Display (" + name + "): " + data);
    }
}
