package com.denysov.datastructures.stack;

public class Test {
    public static void main(String[] args) {
        Container<String> stringContainer = new Container<>();
        Container<Integer> intContainer = new Container<>();

        stringContainer.setValue("Hello");
//        stringContainer.setValue(10); // compilation error

//        intContainer.setValue("Hello");  // compilation error
        intContainer.setValue(10);

        String str = stringContainer.getValue();

        Integer intValue = intContainer.getValue();
    }
}

// T - type
// E - element
// K - key
// V - value

class Container<SomeType> {
    private SomeType value;

    public void setValue(SomeType value) {
        this.value = value;
    }

    public SomeType getValue() {
        return value;
    }

}
