package com.huawei.hms.support.api.push;

/* JADX INFO: loaded from: classes4.dex */
public class PushException extends RuntimeException {
    public static final String EXCEPTION_SEND_FAILED = "send message failed";

    public PushException() {
    }

    public PushException(String r1) {
        super(r1);
    }

    public PushException(String r1, Throwable r2) {
        super(r1, r2);
    }

    public PushException(Throwable r1) {
        super(r1);
    }
}
