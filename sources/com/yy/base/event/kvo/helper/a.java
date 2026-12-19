package com.yy.base.event.kvo.helper;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.event.kvo.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private final Object a;
    private final HashMap<String, e> b;

    public a(Object r2) {
        this.b = new HashMap();
        this.a = r2;
    }

    public synchronized void a() {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.b.size() > 0) goto L7;
        monitor-exit(this);
        return;
    L7:
        Iterator<Map.Entry<String, e>> r0 = this.b.entrySet().iterator();     // Catch: Throwable -> L16
    L9:
        if (r0.hasNext() == false) goto L13;
        e r1 = r0.next().getValue();     // Catch: Throwable -> L16
        if (r1 == null) goto L9;
        com.yy.base.event.kvo.a.e(r1, this.a);     // Catch: Throwable -> L16
        goto L9
    L13:
        this.b.clear();     // Catch: Throwable -> L16
        monitor-exit(this);
    }

    public synchronized void b(String r2) {
        monitor-enter(this);
        e r3 = this.b.remove(r2);     // Catch: Throwable -> L8
        if (r3 == null) goto L6;
        com.yy.base.event.kvo.a.e(r3, this.a);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void c(@Nullable e r3, int r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        monitor-enter(this);
        com.yy.base.event.kvo.a.f(r3, this.a, r4);     // Catch: Throwable -> L8
        this.b.remove(r3.getClass().getName() + "_" + r4);     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public boolean d(@Nullable e r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        return e(r2.getClass().getName(), r2);
    }

    public boolean e(@NonNull String r3, @Nullable e r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        monitor-enter(this);
        e r1 = this.b.get(r3);     // Catch: Throwable -> L15
        if (r1 != r4) goto L10;
        monitor-exit(this);     // Catch: Throwable -> L15
        return false;
    L10:
        if (r1 == null) goto L12;
        com.yy.base.event.kvo.a.e(r1, this.a);     // Catch: Throwable -> L15
    L12:
        com.yy.base.event.kvo.a.c(r4, this.a);     // Catch: Throwable -> L15
        this.b.put(r3, r4);     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        return true;
    L15:
        th = move-exception;
        throw th;
    }

    public boolean f(@Nullable e r3, int r4) {
        if (r3 != null) goto L6;
        return false;
    L6:
        return g(r3.getClass().getName() + "_" + r4, r3, r4);
    }

    public boolean g(@NonNull String r3, @Nullable e r4, int r5) {
        if (r4 != null) goto L5;
        return false;
    L5:
        monitor-enter(this);
        e r1 = this.b.get(r3);     // Catch: Throwable -> L15
        if (r1 != r4) goto L10;
        monitor-exit(this);     // Catch: Throwable -> L15
        return false;
    L10:
        if (r1 == null) goto L12;
        com.yy.base.event.kvo.a.f(r1, this.a, r5);     // Catch: Throwable -> L15
    L12:
        com.yy.base.event.kvo.a.d(r4, this.a, r5);     // Catch: Throwable -> L15
        this.b.put(r3, r4);     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        return true;
    L15:
        th = move-exception;
        throw th;
    }
}
