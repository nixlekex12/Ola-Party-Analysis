package com.yy.mediaframework.stat;

/* JADX INFO: loaded from: classes9.dex */
public class YMFLiveExceptionStat {
    private static YMFLiveExceptionStat mInstance;
    public IYMFExceptionListener mExceptionListener;
    private boolean mExistError;
    private String tag;

    public YMFLiveExceptionStat() {
        this.tag = "YMFLive";
    }

    public static YMFLiveExceptionStat getInstance() {
        if (mInstance != null) goto L6;
        mInstance = new YMFLiveExceptionStat();
    L6:
        return mInstance;
    }

    public void notifyException(YMFLiveExceptionType r2) {
        IYMFExceptionListener r0 = this.mExceptionListener;
        if (r0 == null) goto L6;
        r0.onVideoLiveAbnormalStateNotification(r2);
        return;
    }

    public void setYMFExceptionListener(IYMFExceptionListener r1) {
        this.mExceptionListener = r1;
    }
}
