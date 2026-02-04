package BTH;

import java.util.Random;

public class Shape {
    public float perimeter;
    public float area;

    public void calculateShape(int width, int length){
        perimeter = (width + length) * 2;
        area = width * length;
    }

    public void calculateShape(int a, int b, int c){
        perimeter = a + b + c;
        int p = ((a + b + c)/2);
        area = (float) Math.sqrt((p*(p - a)*(p - b)*(p-c)));
    }

    public void calculateShape(int r){
        perimeter = (float) (2 * Math.PI * r);
        area = (float) (Math.PI * r * r);
    }

    public static void main(String[] args) {
        Shape[] arr = new Shape[10];
        Random rand = new Random();
        for (int i = 0; i < 10; i++) {
            int type = rand.nextInt(3);

            if (type == 0) {
                Rectangle rect = new Rectangle(rand.nextInt(10) + 1, rand.nextInt(10) + 1);
                rect.calculateShape(rect.width, rect.length);
                arr[i] = rect;
            } else if (type == 1) {
                Triangle tri = new Triangle(3, 4, 5);
                tri.calculateShape(tri.a, tri.b, tri.c);
                arr[i] = tri;
            } else {
                Circle circ = new Circle(rand.nextInt(10) + 1);
                circ.calculateShape(circ.r);
                arr[i] = circ;
            }
        }

        for(int i = 0; i < 10; i++){
            System.out.println("Hình thứ " + (i+1) + ": " + arr[i].getClass().getSimpleName() +
                    " - Chu vi: " + arr[i].perimeter + " - Diện tích: " + arr[i].area);
        }
    }
}
