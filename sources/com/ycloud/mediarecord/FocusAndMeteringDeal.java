package com.ycloud.mediarecord;

import com.ycloud.toolbox.camera.b;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class FocusAndMeteringDeal {
    public static final String TAG = "FocusAndMeteringDeal";
    protected AtomicLong mCurrentCameraLinkID;
    private int mSurfaceHeight;
    private int mSurfaceWidth;

    static {
    }

    public FocusAndMeteringDeal() {
        this.mCurrentCameraLinkID = new AtomicLong(-1);
    }

    public void cancelFocusAndMetering() {
        if (this.mCurrentCameraLinkID.get() == (-1)) goto L6;
        b.g().b();
        return;
    }

    public void focusAndMetering(float r9, float r10, boolean r11) {
        if (this.mCurrentCameraLinkID.get() == (-1)) goto L6;
        b.g().m(false);
        b.g().l(true);
        b.g().c(r9, r10, this.mSurfaceWidth, this.mSurfaceHeight, r11);
        return;
    }

    public void setCameraLinkID(long r2) {
        this.mCurrentCameraLinkID.set(r2);
    }

    public void surfaceChanged(int r1, int r2) {
        this.mSurfaceWidth = r1;
        this.mSurfaceHeight = r2;
    }
}
