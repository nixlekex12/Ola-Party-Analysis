package com.huawei.hms.availableupdate;

import android.app.Activity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    public static final c b = null;
    public static final Object c = null;
    public final List<Activity> a;

    static {
        b = new c();
        c = new Object();
    }

    public c() {
        this.a = new ArrayList(1);
    }

    public void a(Activity r5) {
        Object r0 = c;
        monitor-enter(r0);
        Iterator<Activity> r1 = this.a.iterator();     // Catch: Throwable -> L16
    L6:
        if (r1.hasNext() == false) goto L13;
        Activity r2 = r1.next();     // Catch: Throwable -> L16
        if (r2 == null) goto L6;
        if (r2 == r5) goto L6;
        if (r2.isFinishing() == true) goto L6;
        r2.finish();     // Catch: Throwable -> L16
        goto L6
    L13:
        this.a.add(r5);     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public void b(Activity r3) {
        Object r0 = c;
        monitor-enter(r0);
        this.a.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
