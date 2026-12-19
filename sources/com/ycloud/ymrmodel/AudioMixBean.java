package com.ycloud.ymrmodel;

/* JADX INFO: loaded from: classes5.dex */
public class AudioMixBean {
    public double mDelayTime;
    public String mFilepath;
    public String mProcessFilePath;
    public String mProcessFileSuffix;
    public double mStartTime;
    public float mVideoVolume;

    public AudioMixBean(String r1, double r2, double r4, float r6, String r7) {
        this.mFilepath = r1;
        this.mDelayTime = r2;
        this.mStartTime = r4;
        this.mVideoVolume = r6;
        this.mProcessFileSuffix = r7;
        this.mProcessFilePath = r1;
    }
}
