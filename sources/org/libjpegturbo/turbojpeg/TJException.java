package org.libjpegturbo.turbojpeg;

import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
public class TJException extends IOException {
    private static final long serialVersionUID = 1;
    private int errorCode;

    public TJException() {
        this.errorCode = 1;
    }

    public TJException(String r1) {
        super(r1);
        this.errorCode = 1;
    }

    public TJException(String r1, int r2) {
        super(r1);
        this.errorCode = 1;
        this.errorCode = r2;
    }

    public TJException(String r1, Throwable r2) {
        super(r1, r2);
        this.errorCode = 1;
    }

    public TJException(Throwable r1) {
        super(r1);
        this.errorCode = 1;
    }

    public int getErrorCode() {
        return this.errorCode;
    }
}
