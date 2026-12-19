package com.apm.insight.e;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.i;
import com.apm.insight.l.q;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static volatile a a;
    private com.apm.insight.e.b.b b;
    private SQLiteDatabase c;

    private a() {
    }

    public static a a() {
        if (a != null) goto L15;
        monitor-enter(a.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = new a();     // Catch: Throwable -> L11
    L9:
        monitor-exit(a.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    private void b() {
        if (this.b != null) goto L6;
        a(i.g());
        return;
    }

    public synchronized void a(Context r2) {
        monitor-enter(this);
        this.c = new b(r2).getWritableDatabase();     // Catch: Throwable -> L5
    L7:
        this.b = new com.apm.insight.e.b.b();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    L5:
        th = move-exception;
        q.b(th);     // Catch: Throwable -> L10
        goto L7
    }

    public synchronized void a(com.apm.insight.e.a.a r3) {
        monitor-enter(this);
        b();     // Catch: Throwable -> L8
        com.apm.insight.e.b.b r0 = this.b;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.a2(this.c, r3);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized boolean a(String r3) {
        monitor-enter(this);
        b();     // Catch: Throwable -> L11
        com.apm.insight.e.b.b r0 = this.b;     // Catch: Throwable -> L11
        if (r0 == null) goto L9;
        boolean r4 = r0.a(this.c, r3);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r4;
    L9:
        monitor-exit(this);
        return false;
    L11:
        th = move-exception;
        throw th;
    }
}
