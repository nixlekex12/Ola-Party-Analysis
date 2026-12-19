package com.alibaba.sdk.android.oss;

import com.alibaba.sdk.android.oss.common.OSSLog;

/* JADX INFO: loaded from: classes.dex */
public class ClientException extends Exception {
    private Boolean canceled;

    public ClientException() {
        this.canceled = Boolean.FALSE;
    }

    public ClientException(String r3) {
        super("[ErrorMessage]: " + r3);
        this.canceled = Boolean.FALSE;
    }

    public ClientException(String r2, Throwable r3) {
        this(r2, r3, Boolean.FALSE);
    }

    public ClientException(String r3, Throwable r4, Boolean r5) {
        super("[ErrorMessage]: " + r3, r4);
        this.canceled = r5;
        OSSLog.logThrowable2Local(this);
    }

    public ClientException(Throwable r1) {
        super(r1);
        this.canceled = Boolean.FALSE;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String r0 = super.getMessage();
        if (getCause() != null) goto L6;
        return r0;
    L6:
        return getCause().getMessage() + "\n" + r0;
    }

    public Boolean isCanceledException() {
        return this.canceled;
    }
}
