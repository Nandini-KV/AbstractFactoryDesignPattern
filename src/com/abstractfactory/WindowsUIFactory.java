package com.abstractfactory;

public class WindowsUIFactory implements UIFactory{
  @Override
  public Button createButton() {
    return new WindowsButton();
  }

  @Override
  public CheckBox createCheckBox() {
    return new WindowsCheckBox();
  }
}
