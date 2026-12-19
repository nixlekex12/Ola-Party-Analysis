package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class TouchEvent extends EventBase {

    @SerializedName("event_type")
    public int eventType;

    @SerializedName("finger_id")
    public int fingerID;

    @SerializedName("height")
    public int height;

    @SerializedName("timestamp")
    public long timestamp;

    @SerializedName("width")
    public int width;

    @SerializedName("x")
    public float x;

    @SerializedName("y")
    public float y;

    public TouchEvent(float r2, float r3, int r4, int r5, int r6, int r7, long r8) {
        super("event_touch");
        this.x = r2;
        this.y = r3;
        this.eventType = r4;
        this.fingerID = r5;
        this.width = r6;
        this.height = r7;
        this.timestamp = r8;
    }
}
