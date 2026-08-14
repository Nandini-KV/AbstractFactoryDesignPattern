package com.abstractfactory;

public class MacButton implements Button{
  @Override
  public void click() {
    System.out.println("mac clicked");
  }
}
