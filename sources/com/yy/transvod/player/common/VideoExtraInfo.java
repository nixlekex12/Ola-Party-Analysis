package com.yy.transvod.player.common;

/* JADX INFO: loaded from: classes10.dex */
public class VideoExtraInfo {
    public byte[] mStrExtraInfo;
    public String mUid;
    public String mUrl;

    public VideoExtraInfo() {
        this.mUrl = "";
        this.mUid = "";
    }

    public static native void nativeClassInit();

    public String toString() {
        StringBuilder r0 = new StringBuilder("VideoExtraInfo: ");
        r0.append(" url=");
        r0.append(this.mUrl);
        r0.append(" uid=");
        r0.append(this.mUid);
        if (this.mStrExtraInfo == null) goto L6;
        r0.append(" mStrExtraInfo.size=");
        r0.append(this.mStrExtraInfo.length);
    L6:
        return r0.toString();
    }
}
