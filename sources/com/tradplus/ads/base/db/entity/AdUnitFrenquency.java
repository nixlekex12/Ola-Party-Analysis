package com.tradplus.ads.base.db.entity;

/* JADX INFO: loaded from: classes4.dex */
public class AdUnitFrenquency extends BaseEntity {
    private long load_time;
    private int show_count;
    private long show_time;
    private int time;
    private int time_limit;
    private String version_name;

    public AdUnitFrenquency() {
    }

    public long getLoad_time() {
        return this.load_time;
    }

    public int getShow_count() {
        return this.show_count;
    }

    public long getShow_time() {
        return this.show_time;
    }

    public int getTime() {
        return this.time;
    }

    public int getTime_limit() {
        return this.time_limit;
    }

    public String getVersion_name() {
        return this.version_name;
    }

    public void setLoad_time(long r1) {
        this.load_time = r1;
    }

    public void setShow_count(int r1) {
        this.show_count = r1;
    }

    public void setShow_time(long r1) {
        this.show_time = r1;
    }

    public void setTime(int r1) {
        this.time = r1;
    }

    public void setTime_limit(int r1) {
        this.time_limit = r1;
    }

    public void setVersion_name(String r1) {
        this.version_name = r1;
    }

    public String toString() {
        return "AdUnitFrenquency{time_limit=" + this.time_limit + ", time=" + this.time + ", load_time=" + this.load_time + ", show_time=" + this.show_time + ", show_count=" + this.show_count + '}';
    }
}
