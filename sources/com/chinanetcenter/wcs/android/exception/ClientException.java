package com.chinanetcenter.wcs.android.exception;

/* JADX INFO: loaded from: classes2.dex */
public class ClientException extends Exception {
    private Boolean canceled;

    public ClientException() {
        this.canceled = Boolean.FALSE;
    }

    public ClientException(String r1) {
        super(r1);
        this.canceled = Boolean.FALSE;
    }

    public ClientException(String r2, Throwable r3) {
        this(r2, r3, Boolean.FALSE);
    }

    public ClientException(String r1, Throwable r2, Boolean r3) {
        super(r1, r2);
        this.canceled = r3;
    }

    public ClientException(Throwable r1) {
        super(r1);
        this.canceled = Boolean.FALSE;
    }

    public Boolean isCanceledException() {
        return this.canceled;
    }
}
