package com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.error;

import com.yy.mobile.http.RequestError;

/* JADX INFO: loaded from: classes10.dex */
public class UnzipError extends RequestError {
    int code;
    int httpCode;

    public UnzipError(String r1, int r2, int r3) {
        super(r1);
        this.code = r2;
        this.httpCode = r3;
    }

    public UnzipError(String r1, Throwable r2, int r3, int r4) {
        super(r1, r2);
        this.code = r3;
        this.httpCode = r4;
    }

    @Override // com.yy.mobile.http.RequestError
    public int code() {
        return this.code;
    }

    @Override // com.yy.mobile.http.RequestError
    public int httpCode() {
        return this.httpCode;
    }

    @Override // java.lang.Throwable
    public String toString() {
        String r0 = getLocalizedMessage();
        if (r0 == null) goto L7;
        return "UnzipError: " + r0;
    L7:
        if (getCause() != null) goto L9;
        return "UnzipError";
    L9:
        return "UnzipError: " + getCause().toString();
    }
}
