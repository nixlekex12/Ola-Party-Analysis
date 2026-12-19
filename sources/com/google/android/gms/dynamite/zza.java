package com.google.android.gms.dynamite;

import android.os.Process;
import com.yy.base.taskexecutor.hook.f;

/* JADX INFO: loaded from: classes2.dex */
final class zza extends Thread {
    zza(ThreadGroup r2, String r3) {
        super(r2, f.f("GmsDynamite", "\u200bcom.google.android.gms.dynamite.zza"));
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(19);
        monitor-enter(this);
    L12:
        wait();     // Catch: Throwable -> L6 InterruptedException -> L8
    L8:
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
