package com.yy.mobile.http;

/* JADX INFO: loaded from: classes10.dex */
public class AuthFailureError extends RequestError {
    private int code;
    private int httpCode;

    public AuthFailureError(x r1, int r2, int r3) {
        super(r1);
        this.code = r2;
        this.httpCode = r3;
    }

    @Override // com.yy.mobile.http.RequestError
    public int code() {
        return this.code;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage();
    }

    @Override // com.yy.mobile.http.RequestError
    public int httpCode() {
        return this.httpCode;
    }
}
