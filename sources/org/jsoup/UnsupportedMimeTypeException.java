package org.jsoup;

import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
public class UnsupportedMimeTypeException extends IOException {
    private String mimeType;
    private String url;

    public UnsupportedMimeTypeException(String r1, String r2, String r3) {
        super(r1);
        this.mimeType = r2;
        this.url = r3;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public String getUrl() {
        return this.url;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + ". Mimetype=" + this.mimeType + ", URL=" + this.url;
    }
}
