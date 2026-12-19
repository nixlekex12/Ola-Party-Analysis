package org.chromium.net;

/* JADX INFO: loaded from: classes10.dex */
public abstract class QuicException extends NetworkException {
    protected QuicException(String r1, Throwable r2) {
        super(r1, r2);
    }

    public abstract int getQuicDetailedErrorCode();
}
