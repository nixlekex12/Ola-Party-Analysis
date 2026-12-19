package com.tradplus.ads.pushcenter.event.request;

import android.content.Context;
import com.tradplus.ads.pushcenter.event.EventBaseRequest;

/* JADX INFO: loaded from: classes4.dex */
public class EventVideoCloseRequest extends EventBaseRequest {
    private String errorCode;
    private String is_play_finish;

    public EventVideoCloseRequest(Context r1, String r2) {
        super(r1, r2);
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public String getIs_play_finish() {
        return this.is_play_finish;
    }

    public void setErrorCode(String r1) {
        this.errorCode = r1;
    }

    public void setIs_play_finish(String r1) {
        this.is_play_finish = r1;
    }
}
