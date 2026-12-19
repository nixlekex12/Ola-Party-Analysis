package com.thunder.livesdk;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderVideoCanvas {
    public int mRenderMode;
    public int mSeatIndex;
    public String mUid;
    public Object mView;

    public ThunderVideoCanvas(Object r1, int r2, String r3) {
        this.mView = r1;
        this.mRenderMode = r2;
        this.mUid = r3;
        this.mSeatIndex = -1;
    }

    public ThunderVideoCanvas(Object r1, int r2, String r3, int r4) {
        this.mView = r1;
        this.mRenderMode = r2;
        this.mUid = r3;
        this.mSeatIndex = r4;
    }
}
