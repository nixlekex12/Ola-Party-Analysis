package com.tradplus.ads.pushcenter.event.request;

import android.content.Context;
import com.tradplus.ads.pushcenter.event.EventBaseRequest;

/* JADX INFO: loaded from: classes4.dex */
public class EventShowEndRequest extends EventBaseRequest {
    private String error_code;
    private String load_time;
    private int track_count;
    private String url;

    public EventShowEndRequest(Context r1, String r2) {
        super(r1, r2);
    }

    public String getError_code() {
        return this.error_code;
    }

    public String getLoad_time() {
        return this.load_time;
    }

    public int getTrack_count() {
        return this.track_count;
    }

    public String getUrl() {
        return this.url;
    }

    public void setError_code(String r1) {
        this.error_code = r1;
    }

    public void setLoad_time(String r1) {
        this.load_time = r1;
    }

    public void setTrack_count(int r1) {
        this.track_count = r1;
    }

    public void setUrl(String r1) {
        this.url = r1;
    }
}
