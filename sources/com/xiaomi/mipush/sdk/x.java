package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class x {
    private static volatile x a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f72a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<r> f73a;

    static {
    }

    private x(Context r2) {
        this.f73a = new ArrayList();
        Context r0 = r2.getApplicationContext();
        this.f72a = r0;
        if (r0 != null) goto L6;
        this.f72a = r2;
        return;
    }

    public static x a(Context r2) {
        if (a != null) goto L15;
        monitor-enter(x.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = new x(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(x.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    public int a(String r5) {
        List<r> r0 = this.f73a;
        monitor-enter(r0);
        r r1 = new r();     // Catch: Throwable -> L17
        r1.f70a = r5;     // Catch: Throwable -> L17
        if (this.f73a.contains(r1) == false) goto L15;
        Iterator<r> r6 = this.f73a.iterator();     // Catch: Throwable -> L17
    L8:
        if (r6.hasNext() == false) goto L15;
        r r2 = r6.next();     // Catch: Throwable -> L17
        if (r2.equals(r1) == false) goto L8;
        int r7 = r2.a;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r7;
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L17
        return 0;
    L17:
        th = move-exception;
        throw th;
    }

    public synchronized String a(am r4) {
        monitor-enter(this);
        String r5 = this.f72a.getSharedPreferences("mipush_extra", 0).getString(r4.name(), "");     // Catch: Throwable -> L6
        monitor-exit(this);
        return r5;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void a(am r4, String r5) {
        monitor-enter(this);
        SharedPreferences r0 = this.f72a.getSharedPreferences("mipush_extra", 0);     // Catch: Throwable -> L6
        String r6 = r4.name();     // Catch: Throwable -> L6
        r0.edit().putString(r6, r5).commit();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m244a(String r4) {
        List<r> r0 = this.f73a;
        monitor-enter(r0);
        r r1 = new r();     // Catch: Throwable -> L10
        r1.a = 0;     // Catch: Throwable -> L10
        r1.f70a = r4;     // Catch: Throwable -> L10
        if (this.f73a.contains(r1) == false) goto L7;
        this.f73a.remove(r1);     // Catch: Throwable -> L10
    L7:
        this.f73a.add(r1);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m245a(String r3) {
        List<r> r0 = this.f73a;
        monitor-enter(r0);
        r r1 = new r();     // Catch: Throwable -> L12
        r1.f70a = r3;     // Catch: Throwable -> L12
        if (this.f73a.contains(r1) == false) goto L10;
        monitor-exit(r0);     // Catch: Throwable -> L12
        return true;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return false;
    L12:
        th = move-exception;
        throw th;
    }

    public void b(String r5) {
        List<r> r0 = this.f73a;
        monitor-enter(r0);
        r r1 = new r();     // Catch: Throwable -> L15
        r1.f70a = r5;     // Catch: Throwable -> L15
        if (this.f73a.contains(r1) == false) goto L12;
        Iterator<r> r6 = this.f73a.iterator();     // Catch: Throwable -> L15
    L8:
        if (r6.hasNext() == false) goto L12;
        r r2 = r6.next();     // Catch: Throwable -> L15
        if (r1.equals(r2) == false) goto L8;
        r1 = r2;
    L12:
        r1.a++;     // Catch: Throwable -> L15
        this.f73a.remove(r1);     // Catch: Throwable -> L15
        this.f73a.add(r1);     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }

    public void c(String r3) {
        List<r> r0 = this.f73a;
        monitor-enter(r0);
        r r1 = new r();     // Catch: Throwable -> L9
        r1.f70a = r3;     // Catch: Throwable -> L9
        if (this.f73a.contains(r1) == false) goto L7;
        this.f73a.remove(r1);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
