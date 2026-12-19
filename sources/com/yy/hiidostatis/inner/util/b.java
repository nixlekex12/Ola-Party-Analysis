package com.yy.hiidostatis.inner.util;

import android.os.Handler;

/* JADX INFO: loaded from: classes5.dex */
public class b implements Runnable {
    private static final InterfaceC1017b h = null;
    private int a;
    private InterfaceC1017b b;
    private final long c;
    private boolean d;
    private final int f;
    private final Handler g;

    static class a implements InterfaceC1017b {
        a() {
        }

        @Override // com.yy.hiidostatis.inner.util.b.InterfaceC1017b
        public void a(int r1) {
        }
    }

    /* JADX INFO: renamed from: com.yy.hiidostatis.inner.util.b$b, reason: collision with other inner class name */
    public interface InterfaceC1017b {
        void a(int r1);
    }

    static {
        h = new a();
    }

    public b(Handler r3, int r4, long r5, boolean r7) {
        this.b = h;
        this.g = r3;
        this.a = r4;
        this.c = r5;
        if (r7 == false) goto L5;
        int r8 = 1;
    L6:
        this.f = r8;
        com.yy.hiidostatis.inner.util.log.c.x(this, "create counter, from %d, interval %d, step %d", new Object[]{Integer.valueOf(r4), Long.valueOf(r5), Integer.valueOf(r8)});
        return;
    L5:
        r8 = -1;
        goto L6
    }

    public long a() {
        return this.c;
    }

    public void b(InterfaceC1017b r1) {
        if (r1 != null) goto L4;
        r1 = h;
    L4:
        this.b = r1;
    }

    public b c(long r3) {
        this.g.removeCallbacks(this);
        this.d = true;
        this.g.postDelayed(this, r3);
        com.yy.hiidostatis.inner.util.log.c.x(this, "counter start,hashCode =[%d],mRunning = %b", new Object[]{Integer.valueOf(hashCode()), Boolean.valueOf(this.d)});
        return this;
    }

    public b d() {
        this.g.removeCallbacks(this);
        this.d = false;
        com.yy.hiidostatis.inner.util.log.c.x(this, "counter stop ,hashCode =[%d],mRunning = %b", new Object[]{Integer.valueOf(hashCode()), Boolean.valueOf(this.d)});
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.yy.hiidostatis.inner.util.log.c.x(this, "counter run ,hashCode =[%d],mRunning = %b", new Object[]{Integer.valueOf(hashCode()), Boolean.valueOf(this.d)});
        if (this.d == false) goto L6;
        this.b.a(this.a);
        this.a += this.f;
        this.g.postDelayed(this, this.c);
        return;
    }
}
