package com.abstractfactory;

public class AbstractMain {
  public static void main(String [] args){

    UIFactory factory = new MacUIFactory();
    Button button=factory.createButton();
    CheckBox checkBox=factory.createCheckBox();
    button.click();
    checkBox.check();
  }

}
