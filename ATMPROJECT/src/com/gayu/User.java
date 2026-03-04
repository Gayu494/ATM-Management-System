package com.gayu;

public class User {


  private String atmNumber ;
  private int pinNumber;
  private double balanceAmount;
  

 User(String atmNumber,int pinNumber,double balanceAmount)
{
	this.atmNumber=atmNumber;
	this.pinNumber=pinNumber;
	this.balanceAmount=balanceAmount;
	
}
public String getatmNumber()
{
	return atmNumber	;
}
public int getpinNumber()
{
	return pinNumber;
}
public double getbalanceAmount()
{
	return balanceAmount;
}
public void setBalance(double balanceAmount)
{
	this.balanceAmount=balanceAmount;
			
}
}
	