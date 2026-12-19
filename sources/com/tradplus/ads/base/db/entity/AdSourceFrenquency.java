package com.tradplus.ads.base.db.entity;

/* JADX INFO: loaded from: classes4.dex */
public class AdSourceFrenquency extends BaseEntity {
    private int capping_day;
    private int capping_hour;
    private int dayCount;
    private String dayTime;
    private int hourCount;
    private String hourTime;
    private int pacing_min;
    private long showTime;
    private String version_name;

    public AdSourceFrenquency() {
    }

    public int getCapping_day() {
        return this.capping_day;
    }

    public int getCapping_hour() {
        return this.capping_hour;
    }

    public int getDayCount() {
        return this.dayCount;
    }

    public String getDayTime() {
        return this.dayTime;
    }

    public int getHourCount() {
        return this.hourCount;
    }

    public String getHourTime() {
        return this.hourTime;
    }

    public int getPacing_min() {
        return this.pacing_min;
    }

    public long getShowTime() {
        return this.showTime;
    }

    public String getVersion_name() {
        return this.version_name;
    }

    public void setCapping_day(int r1) {
        this.capping_day = r1;
    }

    public void setCapping_hour(int r1) {
        this.capping_hour = r1;
    }

    public void setDayCount(int r1) {
        this.dayCount = r1;
    }

    public void setDayTime(String r1) {
        this.dayTime = r1;
    }

    public void setHourCount(int r1) {
        this.hourCount = r1;
    }

    public void setHourTime(String r1) {
        this.hourTime = r1;
    }

    public void setPacing_min(int r1) {
        this.pacing_min = r1;
    }

    public void setShowTime(long r1) {
        this.showTime = r1;
    }

    public void setVersion_name(String r1) {
        this.version_name = r1;
    }
}
