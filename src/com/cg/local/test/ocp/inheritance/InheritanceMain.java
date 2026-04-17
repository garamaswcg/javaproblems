package com.cg.local.test.ocp.inheritance;

public class InheritanceMain {

    public static void main(String args[]) {
        GrandChildOne grandChildOne = new GrandChildOne();
        ParentTwo parentTwo = new ChildTwo();
        parentTwo.printStatic();
        ChildTwo.printStatic();
    }
}
