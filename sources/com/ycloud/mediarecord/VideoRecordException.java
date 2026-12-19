package com.ycloud.mediarecord;

/* JADX INFO: loaded from: classes4.dex */
public class VideoRecordException extends Exception {
    private static final long serialVersionUID = 1;
    private int mErrorCode;

    public VideoRecordException(int r1, String r2) {
        super(r2);
        this.mErrorCode = r1;
    }

    public VideoRecordException(String r1) {
        super(r1);
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }
}
