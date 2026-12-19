package com.yy.mediaframework.base;

/* JADX INFO: loaded from: classes8.dex */
public class YYUserLiveConfig {
    public long mSubSid;
    public long mTopSid;
    public long mUid;

    public YYUserLiveConfig() {
    }

    public YYUserLiveConfig(YYUserLiveConfig r1) {
        assign(r1);
    }

    public void assign(YYUserLiveConfig r3) {
        this.mUid = r3.mUid;
        this.mTopSid = r3.mTopSid;
        this.mSubSid = r3.mSubSid;
    }
}
