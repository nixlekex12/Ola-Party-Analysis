package com.zing.zalo.devicetrackingsdk.model;

import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public class DeviceIdInfo {
    private String deviceId;
    private long deviceIdExpiredTime;

    public DeviceIdInfo() {
        this.deviceId = "";
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public long getDeviceIdExpiredTime() {
        return this.deviceIdExpiredTime;
    }

    public void setDeviceId(String r1) {
        this.deviceId = r1;
    }

    public void setDeviceIdExpiredTime(long r1) {
        this.deviceIdExpiredTime = r1;
    }

    public String toString() {
        return String.format(Locale.getDefault(), "did: %s, expire: %d", new Object[]{this.deviceId, Long.valueOf(this.deviceIdExpiredTime)});
    }
}
