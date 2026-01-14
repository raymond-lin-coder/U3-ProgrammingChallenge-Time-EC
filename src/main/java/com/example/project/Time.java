package com.example.project;


public class Time{
    //PRIVATE INSTANCE VARIABLES HERE
    private int hour;
    private int minute;
    private int seconds;
    //CONSTRUCTOR HERE 
    //constructure should take in 3 parameters (int hour, int minute, int seconds)
    public Time(int hour, int minute, int seconds) {
        this.hour = hour;
        this.minute = minute;
        this.seconds = seconds;
    }

    //GETTERS 
    public int getHour() {
        return hour;
    }
    public int getMinute() {
        return minute;
    }
    public int getSeconds() {
        return seconds;
    }

    public String info(){
        String paddedHour = "" + hour;
        String paddedMinute = "" + minute;
        String paddedSeconds = "" + seconds;
        if (hour < 10) {
            paddedHour = "0" + paddedHour;
        }
        if (minute < 10) {
            paddedMinute = "0" + paddedMinute;
        }
        if (seconds < 10) {
            paddedSeconds = "0" + paddedSeconds;
        }
        return paddedHour + ":" + paddedMinute + ":" + paddedSeconds;
    }


    public void tick(){
      seconds ++;
      if (seconds == 60) {
        seconds = 0;
        minute ++;
      }
      if (minute == 60) {
        minute = 0;
        hour ++;
      }
      if (hour == 24) {
        hour = 0;
      }
    }


    public void add(Time time2){
       this.seconds += time2.getSeconds();
       if (this.seconds >= 60) {
            this.seconds -= 60;
            this.minute ++;
       }
       this.minute += time2.getMinute();
       if (this.minute >= 60) {
            this.minute -= 60;
            this.hour ++;
       }
       this.hour += time2.getHour();
       if (this.hour >= 24) {
            this.hour -= 24;
       }
    }
}

