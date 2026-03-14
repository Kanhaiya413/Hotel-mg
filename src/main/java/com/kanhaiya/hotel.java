package com.kanhaiya;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="hotel")
public class hotel {

@Id
private int hotelId;

private String hotelName;
private String hotelStatus;
private String hotelLocation;
private double hotelPrice;

public hotel() {}

public hotel(int hotelId,String hotelName,String hotelStatus,String hotelLocation,double hotelPrice){
this.hotelId=hotelId;
this.hotelName=hotelName;
this.hotelStatus=hotelStatus;
this.hotelLocation=hotelLocation;
this.hotelPrice=hotelPrice;
}

public int getHotelId(){
return hotelId;
}

public void setHotelId(int hotelId){
this.hotelId=hotelId;
}

public String getHotelName(){
return hotelName;
}

public void setHotelName(String hotelName){
this.hotelName=hotelName;
}

public String getHotelStatus(){
return hotelStatus;
}

public void setHotelStatus(String hotelStatus){
this.hotelStatus=hotelStatus;
}

public String getHotelLocation(){
return hotelLocation;
}

public void setHotelLocation(String hotelLocation){
this.hotelLocation=hotelLocation;
}

public double getHotelPrice(){
return hotelPrice;
}

public void setHotelPrice(double hotelPrice){
this.hotelPrice=hotelPrice;
}

}