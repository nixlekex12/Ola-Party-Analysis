package com.huawei.hms.availableupdate;

import android.app.Activity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static final b c = null;
    public static final Object d = null;
    public final AtomicBoolean a;
    public List<Activity> b;

    static {
        c = new b();
        d = new Object();
    }

    public b() {
        this.a = new AtomicBoolean(false);
        this.b = new ArrayList(1);
    }

    public AtomicBoolean a() {
        return this.a;
    }

    public void a(Activity r5) {
        Object r0 = d;
        monitor-enter(r0);
        Iterator<Activity> r1 = this.b.iterator();     // Catch: Throwable -> L16
    L6:
        if (r1.hasNext() == false) goto L13;
        Activity r2 = r1.next();     // Catch: Throwable -> L16
        if (r2 == null) goto L6;
        if (r2 == r5) goto L6;
        if (r2.isFinishing() == true) goto L6;
        r2.finish();     // Catch: Throwable -> L16
        goto L6
    L13:
        this.b.add(r5);     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public void a(boolean r2) {
        this.a.set(r2);
    }

    public void b(Activity r3) {
        Object r0 = d;
        monitor-enter(r0);
        this.b.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
