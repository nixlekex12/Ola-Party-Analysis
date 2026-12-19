package com.yy.mediaframework.utils;

/* JADX INFO: loaded from: classes9.dex */
public class TimerUtil {
    private boolean isOpen;
    private long mEndTime;
    private String mFuncName;
    private long mStartTime;
    private String mTAG;

    public TimerUtil(String r1, String r2, boolean r3) {
        this.mTAG = r1;
        this.mFuncName = r2;
        this.isOpen = r3;
        start();
    }

    private void start() {
    }

    public void end() {
    }
}
