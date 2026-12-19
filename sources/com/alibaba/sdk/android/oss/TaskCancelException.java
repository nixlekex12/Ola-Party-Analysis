package com.alibaba.sdk.android.oss;

/* JADX INFO: loaded from: classes.dex */
public class TaskCancelException extends Exception {
    public TaskCancelException() {
    }

    public TaskCancelException(String r3) {
        super("[ErrorMessage]: " + r3);
    }

    public TaskCancelException(Throwable r1) {
        super(r1);
    }
}
