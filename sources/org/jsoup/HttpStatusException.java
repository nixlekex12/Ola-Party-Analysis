package org.jsoup;

import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
public class HttpStatusException extends IOException {
    private int statusCode;
    private String url;

    public HttpStatusException(String r1, int r2, String r3) {
        super(r1);
        this.statusCode = r2;
        this.url = r3;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getUrl() {
        return this.url;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + ". Status=" + this.statusCode + ", URL=" + this.url;
    }
}
