package com.yy.mobile.http;

/* JADX INFO: loaded from: classes10.dex */
public class ServerError extends RequestError {
    int code;
    int httpCode;

    public ServerError(x r1, int r2, int r3) {
        super(r1);
        this.code = r2;
        this.httpCode = r3;
    }

    public ServerError(String r1, int r2, int r3) {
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
}
