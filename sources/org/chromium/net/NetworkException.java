package org.chromium.net;

/* JADX INFO: loaded from: classes10.dex */
public abstract class NetworkException extends CronetException {
    protected NetworkException(String r1, Throwable r2) {
        super(r1, r2);
    }

    public abstract int getCronetInternalErrorCode();

    public abstract int getErrorCode();

    public abstract boolean immediatelyRetryable();
}
