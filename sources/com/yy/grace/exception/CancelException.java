package com.yy.grace.exception;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class CancelException extends IOException {
    public CancelException() {
        this("Canceled!");
    }

    public CancelException(String r1) {
        super(r1);
    }
}
