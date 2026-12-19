package org.apache.commons.lang3.concurrent;

/* JADX INFO: loaded from: classes10.dex */
public class ConcurrentException extends Exception {
    private static final long serialVersionUID = 6622707671812226130L;

    protected ConcurrentException() {
    }

    public ConcurrentException(String r1, Throwable r2) {
        super(r1, a.a(r2));
    }

    public ConcurrentException(Throwable r1) {
        super(a.a(r1));
    }
}
