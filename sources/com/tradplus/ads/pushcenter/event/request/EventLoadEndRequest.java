package com.tradplus.ads.pushcenter.event.request;

import android.content.Context;
import com.tradplus.ads.pushcenter.event.EventBaseRequest;

/* JADX INFO: loaded from: classes4.dex */
public class EventLoadEndRequest extends EventBaseRequest {
    private String error_code;
    private String error_message;
    private String load_time;
    private String url;

    public EventLoadEndRequest(Context r1, String r2) {
        super(r1, r2);
    }

    public String getError_code() {
        return this.error_code;
    }

    public String getError_message() {
        return this.error_message;
    }

    public String getLoad_time() {
        return this.load_time;
    }

    public String getUrl() {
        return this.url;
    }

    public void setError_code(String r1) {
        this.error_code = r1;
    }

    public void setError_message(String r1) {
        this.error_message = r1;
    }

    public void setLoad_time(String r1) {
        this.load_time = r1;
    }

    public void setUrl(String r1) {
        this.url = r1;
    }
}
