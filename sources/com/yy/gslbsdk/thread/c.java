package com.yy.gslbsdk.thread;

import com.yy.base.taskexecutor.hook.h;
import com.yy.gslbsdk.util.e;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private final Map<String, d> a;
    private Timer b;

    static /* synthetic */ class a {
    }

    private static final class b {
        private static final c a = null;

        static {
            a = new c(null);
        }

        static /* synthetic */ c a() {
            return a;
        }
    }

    private c() {
        this.a = new HashMap();
        this.b = null;
    }

    /* synthetic */ c(a r1) {
        this();
    }

    public static c b() {
        return b.a();
    }

    public int a(d r8, long r9, long r11) {
        if (r8 != null) goto L4;
        return 5;
    L4:
        if (r11 > 0) goto L26;
        return 5;
    L26:
        monitor-enter(this);     // Catch: Throwable -> L20
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L20
    L8:
        if (this.a.containsKey(r8.a()) == false) goto L12;
        monitor-exit(this);     // Catch: Throwable -> L17
        return 0;
    L12:
        if (this.b != null) goto L14;
        this.b = new h("Timer-gslb", "\u200bcom.yy.gslbsdk.thread.TimerMgr", "com.yy.gslbsdk.thread.TimerMgr#addWorker");     // Catch: Throwable -> L17
    L14:
        this.b.schedule(r8.b(), r9, r11);     // Catch: Throwable -> L17
        this.a.put(r8.a(), r8);     // Catch: Throwable -> L17
        e.a("TimerMgr", "begin timer schedule for: " + r8.a());     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
    L22:
        return 0;
    L20:
        th = move-exception;
        e.c("TimerMgr", th);
        goto L22
    }

    public int c() {
        monitor-enter(this);
        Timer r0 = this.b;     // Catch: Throwable -> L10
        if (r0 == null) goto L6;
        r0.cancel();     // Catch: Throwable -> L10
        this.b = null;     // Catch: Throwable -> L10
    L6:
        this.a.clear();     // Catch: Throwable -> L10
        e.a("TimerMgr", "cancel timer schedule for all");     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        return 0;
    L10:
        th = move-exception;
        throw th;
    }
}
