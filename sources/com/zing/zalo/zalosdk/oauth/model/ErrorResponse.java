package com.zing.zalo.zalosdk.oauth.model;

import com.zing.zalo.zalosdk.ZaloOAuthResultCode;

/* JADX INFO: loaded from: classes10.dex */
public class ErrorResponse {
    private int errorCode;
    private String errorDescription;
    private String errorMsg;
    private String errorReason;
    private int extCode;
    private String fromSource;

    public ErrorResponse(int r2, String r3) {
        this.errorCode = ZaloOAuthResultCode.findById(r2);
        this.errorMsg = r3;
        this.extCode = r2;
    }

    public ErrorResponse(int r1, String r2, String r3, String r4, String r5) {
        this.errorDescription = r4;
        this.errorMsg = r2;
        this.fromSource = r5;
        this.errorReason = r3;
        this.errorCode = ZaloOAuthResultCode.findById(r1);
        this.extCode = r1;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorDescription() {
        return this.errorDescription;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getErrorReason() {
        return this.errorReason;
    }

    public int getExtCode() {
        return this.extCode;
    }

    public String getFromSource() {
        return this.fromSource;
    }
}
