package com.yy.base.thread;

import android.os.Handler;
import android.os.Looper;
import com.yy.base.taskexecutor.hook.f;

/* JADX INFO: loaded from: classes5.dex */
public class a implements b {
    private Handler a;

    public a(Looper r2) {
        this.a = new Handler(r2);
    }

    public a(String r4, int r5) {
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b(r4, r5, "\u200bcom.yy.base.thread.HandlerThreadAsyncAdapter", "com.yy.base.thread.HandlerThreadAsyncAdapter#<init>");
        f.h(r0, "\u200bcom.yy.base.thread.HandlerThreadAsyncAdapter").start();
        this.a = new Handler(r0.getLooper());
    }

    @Override // com.yy.base.thread.b
    public boolean a(Runnable r2) {
        return this.a.post(r2);
    }

    @Override // com.yy.base.thread.b
    public void b(Runnable r2, Object r3) {
        this.a.removeCallbacks(r2, r3);
    }

    @Override // com.yy.base.thread.b
    public boolean c(Runnable r2, long r3) {
        return this.a.postDelayed(r2, r3);
    }

    @Override // com.yy.base.thread.b
    public boolean d() {
        if (this.a.getLooper() != Looper.myLooper()) goto L5;
        return true;
    L5:
        return false;
    }
}
