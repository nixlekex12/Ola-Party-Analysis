package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class ir {
    private static final Set f = null;
    private final boolean a;
    private final com.applovin.impl.sdk.k b;
    private Runnable c;
    private final Object d;
    private final Timer e;

    class a extends TimerTask {
        final /* synthetic */ ir a;

        /* JADX INFO: renamed from: com.applovin.impl.ir$a$a, reason: collision with other inner class name */
        class C0123a implements AppLovinBroadcastManager.Receiver {
            final /* synthetic */ a a;

            C0123a(a r1) {
                this.a = r1;
            }

            @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
            public void onReceive(Intent r1, Map r2) {
                AppLovinBroadcastManager.unregisterReceiver(this);
                ir.c(this.a.a);
            }
        }

        a(ir r1) {
            this.a = r1;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (ir.a(this.a).f0().isApplicationPaused() == true) goto L5;
        L7:
            ir.c(this.a);
            return;
        L5:
            if (ir.b(this.a) == true) goto L7;
            AppLovinBroadcastManager.registerReceiver(new C0123a(this), new IntentFilter("com.applovin.application_resumed"));
        }
    }

    static {
        f = new HashSet();
    }

    private ir(long r5, boolean r7, com.applovin.impl.sdk.k r8, Runnable r9) {
        this.d = new Object();
        com.yy.base.taskexecutor.hook.h r0 = new com.yy.base.taskexecutor.hook.h("\u200bcom.applovin.impl.ir", "com.applovin.impl.ir#<init>");
        this.e = r0;
        if (r5 < 0) goto L13;
        if (r8 == null) goto L11;
        if (r9 == null) goto L9;
        this.a = r7;
        this.b = r8;
        this.c = r9;
        f.add(this);
        r0.schedule(b(), r5);
        return;
    L9:
        throw new IllegalArgumentException("Cannot create wall clock timer. Runnable is null.");
    L11:
        throw new IllegalArgumentException("Cannot create wall clock timer. Sdk is null");
    L13:
        throw new IllegalArgumentException("Cannot create wall clock timer. Invalid timer length: " + r5);
    }

    public static ir a(long r7, boolean r9, com.applovin.impl.sdk.k r10, Runnable r11) {
        return new ir(r7, r9, r10, r11);
    }

    static /* synthetic */ com.applovin.impl.sdk.k a(ir r0) {
        return r0.b;
    }

    private TimerTask b() {
        return new a(this);
    }

    static /* synthetic */ boolean b(ir r0) {
        return r0.a;
    }

    private void c() {
        Runnable r0 = this.c;
        if (r0 == null) goto L6;
        r0.run();
        a();
        return;
    }

    static /* synthetic */ void c(ir r0) {
        r0.c();
    }

    public void a() {
        Object r0 = this.d;
        monitor-enter(r0);
        this.e.cancel();     // Catch: Throwable -> L7
        this.c = null;     // Catch: Throwable -> L7
        f.remove(this);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
