package com.denysov.reflection;

import java.util.ArrayList;

public class TestVo {
    boolean isCreatedWithDefaultConstructor;
    boolean isCreatedWithIntConstructor;
    ArrayList testList;

    public TestVo() {
        isCreatedWithDefaultConstructor = true;
    }

    public TestVo(int value) {
        isCreatedWithIntConstructor = true;
    }

}
