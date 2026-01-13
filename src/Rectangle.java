
    public class Rectangle {

        double width;
        double height;

        public double getHeight( ) {
            return height;
        }

        public void setHeight( double h ) {
            height = h;
        }

        public double getWidth( ) {
            return width;
        }

        public void setWidth( double w ) {
            width = w;
        }

        public double calcArea() {
            double area = width  * height;
            return area;
        }
    }

