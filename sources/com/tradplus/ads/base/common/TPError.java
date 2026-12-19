package com.tradplus.ads.base.common;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class TPError {
    private String errorCode;
    private String errorMessage;
    private String tpErrorCode;

    public TPError() {
        this.tpErrorCode = "2";
    }

    public TPError(String r2) {
        this.tpErrorCode = "2";
        setTpErrorCode(r2);
    }

    public TPError(String r2, String r3) {
        this.tpErrorCode = "2";
        setTpErrorCode(r2);
        setErrorMessage(r3);
    }

    public static String parseErrorCode(int r1) {
        if (r1 != 3) goto L5;
        return "3";
    L5:
        if (r1 != 204) goto L7;
        return "7";
    L7:
        if (r1 != 408) goto L9;
        return "3";
    L9:
        return r1 + "";
    }

    public String getEmsg() {
        StringBuilder r0 = new StringBuilder();
        r0.append("errCode:");
        String r1 = this.errorCode;
        if (r1 != null) goto L5;
        r1 = "0";
    L5:
        r0.append(r1);
        r0.append(",errMsg:");
        String r2 = this.errorMessage;
        if (r2 != null) goto L8;
        r2 = "unknown error";
    L8:
        r0.append(r2);
        return r0.toString();
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public String getTpErrorCode() {
        return this.tpErrorCode;
    }

    public void setErrorCode(String r1) {
        this.errorCode = r1;
    }

    public void setErrorMessage(String r1) {
        this.errorMessage = r1;
    }

    public void setTpErrorCode(String r2) {
        if (r2 != null) goto L5;
    L22:
        String r3 = "2";
    L23:
        this.tpErrorCode = r3;
        return;
    L5:
        if (TextUtils.equals(r2, "Third-party network failed to respond in a timely manner.") == false) goto L8;
        r3 = "3";
        goto L23
    L8:
        if (TextUtils.equals(r2, "Frequency is limited") == false) goto L11;
        r3 = "4";
        goto L23
    L11:
        if (TextUtils.equals(r2, "Can not init config data.") == false) goto L14;
        r3 = "12";
        goto L23
    L14:
        if (TextUtils.equals(r2, "Didn't find valid adv.Show Failed") == false) goto L17;
        r3 = "14";
        goto L23
    L17:
        if (TextUtils.equals(r2, "Native Network or Custom Event adapter was configured incorrectly.") == false) goto L20;
        r3 = "17";
        goto L23
    L20:
        if (TextUtils.equals(r2, "Context is not Acvitiy context") == false) goto L22;
        r3 = "20";
        goto L23
    }
}
