package Exercise_2;

public class MyNumericClass <T extends Number> {

    private T number;

    public MyNumericClass(T number) {
        this.number = number;
    }

    public T getNumber() {
        return number;
    }

    public void setNumber(T number) {
        this.number = number;
    }

    public Double findReciprocal(){
        return 1.0/number.doubleValue();
    }

    public Double findFractionalPart(){
        if(number.doubleValue() > 0) return number.doubleValue() - number.intValue();
        else return number.doubleValue() - Math.floor(number.doubleValue());
    }

    // They are not stored in the same way, so I chose this method
    public <U extends Number> Boolean checkIfAbsValuesAreEqual(U number2){
        return Math.abs(Math.abs(number.doubleValue()) - Math.abs(number2.doubleValue())) < 1e-7;
    }

    public static void main(String[] args) {
        MyNumericClass<Float> myclass = new MyNumericClass<>(-6.65F);
        System.out.println(myclass.findFractionalPart());
        System.out.println(myclass.findReciprocal());
        System.out.println(myclass.checkIfAbsValuesAreEqual(6.65));

    }

}
