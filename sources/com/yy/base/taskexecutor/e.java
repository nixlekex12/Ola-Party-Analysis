package com.yy.base.taskexecutor;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes5.dex */
public class e extends Handler {
    private String a;

    public e(String r1, Looper r2) {
        super(r2);
        a(r1);
    }

    public void a(String r1) {
        this.a = r1;
    }

    @Override // android.os.Handler
    public String toString() {
        return "HandlerEx (" + this.a + ") {}";
    }
}
