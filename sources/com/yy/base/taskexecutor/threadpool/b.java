package com.yy.base.taskexecutor.threadpool;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends Thread {

    @Nullable
    private Runnable a;

    @Nullable
    private String b;

    @Nullable
    private String c;
    private int d;

    public b(@Nullable ThreadGroup r7, @Nullable Runnable r8, @Nullable String r9, long r10, @Nullable String r12) {
        super(r7, r8, com.yy.base.taskexecutor.hook.f.e(r9), r10);
        this.a = r8;
        this.b = r12;
        this.c = r12;
        this.d++;
    }

    @Override // java.lang.Thread
    public void start() {
        super.start();
    }
}
