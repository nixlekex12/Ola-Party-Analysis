package org.apache.commons.lang3.concurrent;

/* JADX INFO: loaded from: classes10.dex */
public class ConcurrentRuntimeException extends RuntimeException {
    private static final long serialVersionUID = -6582182735562919670L;

    protected ConcurrentRuntimeException() {
    }

    public ConcurrentRuntimeException(String r1, Throwable r2) {
        super(r1, a.a(r2));
    }

    public ConcurrentRuntimeException(Throwable r1) {
        super(a.a(r1));
    }
}
