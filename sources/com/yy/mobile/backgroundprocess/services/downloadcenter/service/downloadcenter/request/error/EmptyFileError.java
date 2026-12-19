package com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.error;

import com.yy.mobile.http.RequestError;

/* JADX INFO: loaded from: classes10.dex */
public class EmptyFileError extends RequestError {
    int code;
    int httpCode;

    public EmptyFileError(String r1, int r2, int r3) {
        super(r1);
        this.code = r2;
        this.httpCode = r3;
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
        if (r0 != null) goto L5;
        return "EmptyFileError";
    L5:
        return "EmptyFileError: " + r0;
    }
}
