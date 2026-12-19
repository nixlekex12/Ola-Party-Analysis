package com.yy.mediaframework.utils;

/* JADX INFO: loaded from: classes9.dex */
public class YMFSkipFrameTool {
    private int mFrameRate;
    private long mLastFramePts;
    private long targetFrameDuration;

    public YMFSkipFrameTool(int r1) {
        updateTargetFrameRate(r1);
    }

    public int getTargetFrameRate() {
        return this.mFrameRate;
    }

    public boolean skipCurrentFrame(long r8) {
        long r0 = this.mLastFramePts;
        if (r0 != 0) goto L5;
    L7:
        boolean r9 = false;
    L9:
        if (r0 != 0) goto L12;
        long r1 = TimeUtil.getTickCountLong();
    L11:
        this.mLastFramePts = r1;
    L14:
        return r9;
    L12:
        if (r9 == true) goto L14;
        r1 = r0 + this.targetFrameDuration;
        goto L11
    L5:
        if ((r8 - r0) >= this.targetFrameDuration) goto L7;
        r9 = true;
        goto L9
    }

    public void updateTargetFrameRate(int r3) {
        this.mFrameRate = r3;
        this.targetFrameDuration = 1000 / r3;
    }
}
