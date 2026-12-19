package com.applovin.impl.sdk;

import android.os.Process;
import com.applovin.impl.oj;
import com.applovin.impl.sdk.utils.CollectionUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinExceptionHandler implements Thread.UncaughtExceptionHandler {
    private static final AppLovinExceptionHandler d = null;
    private final Set a;
    private final AtomicBoolean b;
    private Thread.UncaughtExceptionHandler c;

    static {
        d = new AppLovinExceptionHandler();
    }

    public AppLovinExceptionHandler() {
        this.a = new HashSet(2);
        this.b = new AtomicBoolean();
    }

    public static AppLovinExceptionHandler shared() {
        return d;
    }

    public void addSdk(k r2) {
        if (this.a.contains(r2) == false) goto L5;
        return;
    L5:
        this.a.add(r2);
    }

    public void enable() {
        if (this.b.compareAndSet(false, true) == false) goto L6;
        this.c = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
        return;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread r7, Throwable r8) {
        Iterator r0 = this.a.iterator();
        long r1 = 500;
    L4:
        if (r0.hasNext() == false) goto L17;
        k r2 = (k) r0.next();
        r2.L();
        if (t.a() == false) goto L8;
        r2.L().a("AppLovinExceptionHandler", "Detected unhandled exception");
    L8:
        r2.B().a(o.b.h, CollectionUtils.map("top_main_method", r8.toString()));
        r2.C().trackEventSynchronously("paused");
        r1 = ((Long) r2.a(oj.w3)).longValue();
        goto L4
    L17:
        Thread.sleep(r1);     // Catch: InterruptedException -> L11
    L12:
        Thread.UncaughtExceptionHandler r3 = this.c;
        if (r3 == null) goto L15;
        r3.uncaughtException(r7, r8);
        return;
    L15:
        Process.killProcess(Process.myPid());
        System.exit(1);
    }
}
