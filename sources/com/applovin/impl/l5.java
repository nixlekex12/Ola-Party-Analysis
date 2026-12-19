package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class l5 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public long j;
    public int k;

    public l5() {
    }

    private void a(long r3, int r5) {
        this.j += r3;
        this.k += r5;
    }

    public synchronized void a() {
        monitor-enter(this);
        monitor-exit(this);
    }

    public void a(long r2) {
        a(r2, 1);
    }
}
