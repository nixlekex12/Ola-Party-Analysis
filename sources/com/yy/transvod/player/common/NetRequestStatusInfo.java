package com.yy.transvod.player.common;

/* JADX INFO: loaded from: classes10.dex */
public class NetRequestStatusInfo {
    public boolean mConnected;
    public int mHttpCode;
    public String mServerIp;
    public String mUrl;

    public NetRequestStatusInfo() {
        this.mServerIp = "";
        this.mHttpCode = -1;
    }

    public static native void nativeClassInit();

    public String toString() {
        return "NetRequestStatusInfo:  mUrl=" + this.mUrl + " serverIP=" + this.mServerIp + " mConnected=" + this.mConnected + " mHttpCode=" + this.mHttpCode;
    }
}
