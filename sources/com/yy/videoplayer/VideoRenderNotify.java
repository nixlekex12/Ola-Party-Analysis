package com.yy.videoplayer;

/* JADX INFO: loaded from: classes10.dex */
public class VideoRenderNotify {
    public int mDecodeStamp;
    public int mHeight;
    public boolean mIgnoreStatistic;
    public long mPts;
    public long mRenderStamp;
    public long mStreamId;
    public long mUserGroupId;
    public int mWidth;

    public VideoRenderNotify(long r1, long r3, long r5, long r7, long r9, int r11, int r12, boolean r13) {
        this.mUserGroupId = r1;
        this.mStreamId = r3;
        this.mPts = r5;
        this.mRenderStamp = r7;
        this.mDecodeStamp = (int) r9;
        this.mWidth = r11;
        this.mHeight = r12;
        this.mIgnoreStatistic = r13;
    }

    public VideoRenderNotify(long r1, long r3, long r5, long r7, long r9, boolean r11) {
        this.mUserGroupId = r1;
        this.mStreamId = r3;
        this.mPts = r5;
        this.mRenderStamp = r7;
        this.mDecodeStamp = (int) r9;
        this.mIgnoreStatistic = r11;
    }
}
