package com.yy.mobile.http;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    protected static final Comparator<byte[]> e = null;
    private List<byte[]> a;
    private List<byte[]> b;
    private int c;
    private final int d;

    class a implements Comparator<byte[]> {
        a() {
        }

        public int a(byte[] r1, byte[] r2) {
            return r1.length - r2.length;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(byte[] r1, byte[] r2) {
            return a(r1, r2);
        }
    }

    static {
        e = new a();
    }

    public b(int r3) {
        this.a = new LinkedList();
        this.b = new ArrayList(64);
        this.c = 0;
        this.d = r3;
    }

    private synchronized void c() {
        monitor-enter(this);
    L12:
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.c <= this.d) goto L7;
        byte[] r0 = this.a.remove(0);     // Catch: Throwable -> L9
        this.b.remove(r0);     // Catch: Throwable -> L9
        this.c -= r0.length;     // Catch: Throwable -> L9
        goto L12
    L7:
        monitor-exit(this);
    }

    public synchronized byte[] a(int r4) {
        monitor-enter(this);
        int r0 = 0;
    L18:
    L15:
        th = move-exception;
        throw th;
    L5:
        if (r0 >= this.b.size()) goto L12;
        byte[] r1 = this.b.get(r0);     // Catch: Throwable -> L15
        if (r1.length >= r4) goto L8;
        r0 = r0 + 1;
        goto L18
    L8:
        this.c -= r1.length;     // Catch: Throwable -> L15
        this.b.remove(r0);     // Catch: Throwable -> L15
        this.a.remove(r1);     // Catch: Throwable -> L15
        monitor-exit(this);
        return r1;
    L12:
        byte[] r5 = new byte[r4];     // Catch: Throwable -> L15
        monitor-exit(this);
        return r5;
    }

    public synchronized void b(byte[] r3) {
        monitor-enter(this);
        if (r3 != null) goto L18;
    L16:
        monitor-exit(this);
        return;
    L18:
    L13:
        th = move-exception;
        throw th;
    L5:
        if (r3.length > this.d) goto L16;
        this.a.add(r3);     // Catch: Throwable -> L13
        int r0 = Collections.binarySearch(this.b, r3, e);     // Catch: Throwable -> L13
        if (r0 >= 0) goto L10;
        r0 = (-r0) - 1;     // Catch: Throwable -> L13
    L10:
        this.b.add(r0, r3);     // Catch: Throwable -> L13
        this.c += r3.length;     // Catch: Throwable -> L13
        c();     // Catch: Throwable -> L13
        monitor-exit(this);
    }
}
