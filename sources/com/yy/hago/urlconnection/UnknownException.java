package com.yy.hago.urlconnection;

import androidx.annotation.Keep;
import org.chromium.net.CronetException;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class UnknownException extends CronetException {
    public UnknownException(String r2) {
        this(r2, null);
    }

    public UnknownException(String r1, Throwable r2) {
        super(r1, r2);
    }
}
