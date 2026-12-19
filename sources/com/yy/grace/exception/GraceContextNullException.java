package com.yy.grace.exception;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class GraceContextNullException extends Exception {
    private final String errorUrl;

    public GraceContextNullException(String r1) {
        this.errorUrl = r1;
    }

    @Override // java.lang.Throwable
    @NonNull
    public String toString() {
        return "GraceContextNullException:the url is " + this.errorUrl;
    }
}
