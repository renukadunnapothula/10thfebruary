
class Rectangle {

    // variables
    double length;
    double width;

    // constructor to initialize values
    Rectangle(double l, double w) {
        length = l;
        width = w;
    }

    // method to calculate area
    double calculateArea() {
        return length * width;
    }
}