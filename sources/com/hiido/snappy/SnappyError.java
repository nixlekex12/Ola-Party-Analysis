package com.hiido.snappy;

/* JADX INFO: loaded from: classes3.dex */
public class SnappyError extends Error {
    private static final long serialVersionUID = 1;
    private final SnappyErrorCode errorCode;

    public SnappyError(SnappyErrorCode r1) {
        this.errorCode = r1;
    }

    public SnappyError(SnappyErrorCode r1, Error r2) {
        super(r2);
        this.errorCode = r1;
    }

    public SnappyError(SnappyErrorCode r1, String r2) {
        super(r2);
        this.errorCode = r1;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return String.format("[%s] %s", new Object[]{this.errorCode.name(), super.getMessage()});
    }
}
