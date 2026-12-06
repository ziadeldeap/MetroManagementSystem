/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.ArrayList;

/**
 *
 * @author ziadeldeap
 */
public class Station {
    
    private String stationId;
    private String name;
    private String location;

    public Station(String stationId, String name, String location){
        this.stationId = stationId;
        this.name = name;
        this.location = location;
    }
    
    public String getStationId(){
        return stationId;
    }
    public String getName(){
        return name;
    }
    public String getLocation(){
        return location;
    }
   
    public void setStationId(String stationId){
        this.stationId =stationId;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setLocation(String location){
        this.location=location;
    }

    @Override 
    public String toString(){
        return stationId + "-" + name + "-" + location;
    }

    public String toFileString(){  
        return stationId + "|" + name + "|" + location;
    }

    public static Station fromFileString(String line){ 
        String[] data = line.split("\\|",-1);
        if (data.length !=3){
            throw new IllegalArgumentException("Invalid station data");
        }
        return new Station(data[0], data[1], data[2]);

    }
    public static Station findStationById(ArrayList<Station> availableStations, String stationId) {
        if (availableStations == null) {
            return null;
        }
        for (Station s : availableStations) {
            if (s != null && stationId.equalsIgnoreCase(s.getStationId())) {
                return s;
            }
        }
        return null;
    }
}
