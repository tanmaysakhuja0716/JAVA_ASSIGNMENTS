class FoodItem
{
    int id;
    String n;
    double p;

    static String c = "UCampus Cafeteria";
    static double s = 10.0;
    static int t = 0;

    void addFoodItem(int i, String a, double b)
    {
        id = i;
        n = a;
        p = b;
        t++;
    }

    double calculateFinalPrice()
    {
        return p + (p * s / 100);
    }

    void displayItemDetails()
    {
        System.out.println("ID : " + id);
        System.out.println("Name : " + n);
        System.out.println("Price : " + p);
        System.out.println("Final Price : " + calculateFinalPrice());
        System.out.println();
    }

    static void changeServiceCharge(double x)
    {
        s = x;
    }

    static void displayCafeteriaDetails()
    {
        System.out.println("Cafeteria : " + c);
        System.out.println("Service Charge : " + s + "%");
        System.out.println("Total Food Items : " + t);
        System.out.println();
    }
}
public class UCampus
{
    public static void main(String[] args)
    {
        FoodItem i1 = new FoodItem();
        FoodItem i2 = new FoodItem();
        FoodItem i3 = new FoodItem();

        i1.addFoodItem(101, "Veg Sandwich", 80);
        i2.addFoodItem(102, "Cold Coffee", 120);
        i3.addFoodItem(103, "Paneer Wrap", 150);

        FoodItem.displayCafeteriaDetails();

        i1.displayItemDetails();
        i2.displayItemDetails();
        i3.displayItemDetails();

        FoodItem.changeServiceCharge(15);

        System.out.println("After Updating Service Charge");
        System.out.println();

        i1.displayItemDetails();
        i2.displayItemDetails();
        i3.displayItemDetails();
    }
}