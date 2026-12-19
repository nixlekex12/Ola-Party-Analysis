package com.yy.hago.urlconnection;

import org.chromium.net.CronetException;

/* JADX INFO: loaded from: classes5.dex */
public class TimeoutException extends CronetException {
    public TimeoutException(String r2) {
        this(r2, null);
    }

    public TimeoutException(String r1, Throwable r2) {
        super(r1, r2);
    }
}
