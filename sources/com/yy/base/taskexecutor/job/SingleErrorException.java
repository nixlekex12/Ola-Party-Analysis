package com.yy.base.taskexecutor.job;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class SingleErrorException extends RuntimeException {
    private final long errorCode;

    public SingleErrorException(long r1, String r3) {
        super(r3);
        this.errorCode = r1;
    }

    public long getErrorCode() {
        return this.errorCode;
    }

    @Override // java.lang.Throwable
    @NonNull
    public String toString() {
        return "SingleErrorException{errorCode=" + this.errorCode + ", msg=" + getLocalizedMessage() + '}';
    }
}
