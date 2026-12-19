package com.yy.appbase.service.model;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.kvo.DataStatus;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;

/* JADX INFO: loaded from: classes5.dex */
public class NetCheckUpload extends e {
    public DataStatus dataStatus;

    @KvoFieldAnnotation(name = "finishCheck")
    public Object finishCheck;

    @SerializedName("need")
    @KvoFieldAnnotation(name = "need")
    public boolean need;

    @SerializedName("version")
    @KvoFieldAnnotation(name = "version")
    public long version;

    public NetCheckUpload() {
        this.dataStatus = new DataStatus();
        this.finishCheck = new Object();
    }

    public void reset() {
        this.dataStatus.reset();
    }

    public String toString() {
        return "{need:" + this.need + ",version:" + this.version + "}";
    }
}
