package com.abstractfactory;

public class MacCheckBox implements CheckBox{
  @Override
  public void check() {
    System.out.println("mac checked");
  }
}
