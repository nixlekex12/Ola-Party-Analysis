package com.yy.hiyo.mixmodule.feedback.request.uploadUtil;

/* JADX INFO: loaded from: classes8.dex */
public class AutoUploadRequestInfo extends UploadRequestInfo {
    public final int mAutoUploadRetryTimes;

    public AutoUploadRequestInfo(String r16, String r17, String r18, String r19, long r20, long r22, float r24, int r25, int r26) {
        super(r16, r17, r18, r19, r20, r22, r24, r25, "", String.valueOf(com.yy.appbase.account.b.n()));
        this.mAutoUploadRetryTimes = r26;
    }

    @Override // com.yy.hiyo.mixmodule.feedback.request.uploadUtil.UploadRequestInfo
    public String toString() {
        return "AutoUploadRequestInfo{mAutoUploadRetryTimes=" + this.mAutoUploadRetryTimes + "} " + super.toString();
    }
}
