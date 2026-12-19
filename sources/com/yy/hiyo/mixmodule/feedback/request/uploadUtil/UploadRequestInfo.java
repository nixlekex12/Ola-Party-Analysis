package com.yy.hiyo.mixmodule.feedback.request.uploadUtil;

import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public class UploadRequestInfo extends e implements Serializable {
    public String bugAssignTo;
    public String bugModuleName;
    public volatile boolean hasReport;
    public final String mAppId;
    public final String mContactInfo;
    public final String mFeedbackMsg;
    public final String mImagePath;
    public final long mLogEndTime;
    public final long mLogStartTime;
    public final int mUploadRequestType;
    public final float mUploadSizeMB;
    public final String mUploadStartTime;
    public final String mVideoPath;
    public String perfPath;
    public String uid;

    public UploadRequestInfo(String r3, String r4, String r5, String r6, long r7, long r9, float r11, int r12, String r13, String r14) {
        this.mAppId = "HagoParty-android";
        this.bugAssignTo = "";
        this.bugModuleName = "";
        String.valueOf(com.yy.appbase.account.b.n());
        this.mUploadStartTime = r3;
        this.mFeedbackMsg = r4;
        this.mContactInfo = r5;
        this.mImagePath = r6;
        this.mLogStartTime = r7;
        this.mLogEndTime = r9;
        this.mUploadSizeMB = r11;
        this.mUploadRequestType = r12;
        this.mVideoPath = r13;
        this.uid = r14;
    }

    public String toString() {
        return "UploadRequestInfo{mAppId='HagoParty-android', mUploadStartTime='" + this.mUploadStartTime + "', mFeedbackMsg='" + this.mFeedbackMsg + "', mLogStartTime=" + this.mLogStartTime + ", mLogEndTime=" + this.mLogEndTime + ", mUploadSizeMB=" + this.mUploadSizeMB + ", mUploadRequestType=" + this.mUploadRequestType + ", mVideoPath=" + this.mVideoPath + '}';
    }
}
