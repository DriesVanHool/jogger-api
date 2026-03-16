package com.dries.joggerapi.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class Time {
    private int minutes, seconds;

    public Time() {
    }

    public int getMinutes() {
        return minutes;
    }

    public void setMinutes(int minutes) {
        this.minutes = minutes;
    }

    public int getSeconds() {
        return seconds;
    }

    public void setSeconds(int seconds) {
        this.seconds = seconds;
    }


}
