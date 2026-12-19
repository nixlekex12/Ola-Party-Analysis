package io.objectbox.exception;

/* JADX INFO: loaded from: classes10.dex */
public class DbException extends RuntimeException {
    private final int errorCode;

    public DbException(String r1) {
        super(r1);
    }

    public DbException(String r1, int r2) {
        super(r1);
        this.errorCode = r2;
    }

    public DbException(String r1, Throwable r2) {
        super(r1, r2);
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    @Override // java.lang.Throwable
    public String toString() {
        if (this.errorCode != 0) goto L6;
        return super.toString();
    L6:
        return super.toString() + " (error code " + this.errorCode + ")";
    }
}
