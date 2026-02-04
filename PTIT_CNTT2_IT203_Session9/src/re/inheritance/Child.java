package re.inheritance;

public class Child extends Parent {
    private double c;

    public double getC() {
        return c;
    }

    public void setC(double c) {
        this.c = c;
    }


    //
    //
     /*
     Điều kiện để ghi đè:
    - Phải kế thừa
    - Tên phương thức và tham số phải giống lớp cha
    - Kiểu trả về của phương thức ở lớp con giống hoặc là supper kiểu trả về cừ phương thức lớp cha
    - Phạm vi truy cập ở lớp cha phải lớn hơn hoặc bằng lớp con
     * */
    @Override
    public void say(){
        System.out.println("Child");
    }
}
