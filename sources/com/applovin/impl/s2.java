package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class s2 {
    private long a;
    private long b;
    private boolean c;
    private long d;
    private long e;
    private int f;
    private Throwable g;

    public s2() {
    }

    public void a() {
        this.e++;
    }

    public void a(int r1) {
        this.f = r1;
    }

    public void a(long r3) {
        this.b += r3;
    }

    public void a(Throwable r1) {
        this.g = r1;
    }

    public void b() {
        this.d++;
    }

    public void c() {
        this.c = true;
    }

    public String toString() {
        return "CacheStatsTracker{totalDownloadedBytes=" + this.a + ", totalCachedBytes=" + this.b + ", isHTMLCachingCancelled=" + this.c + ", htmlResourceCacheSuccessCount=" + this.d + ", htmlResourceCacheFailureCount=" + this.e + '}';
    }
}
