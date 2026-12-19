package com.yy.base.ani;

import android.animation.Animator;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d {
    protected WeakReference<Animator> a;
    protected WeakReference<com.yy.base.memoryrecycle.views.g> b;
    protected String c;
    protected long d;
    protected String e;
    protected String f;
    protected long g;

    public d(Animator r2) {
        this.a = new WeakReference(r2);
    }

    public abstract void a(int r1);

    public long b() {
        return this.d;
    }

    public Animator c() {
        WeakReference<Animator> r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    public long d() {
        return this.g;
    }

    public String e() {
        String r0 = this.c;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @Nullable
    public com.yy.base.memoryrecycle.views.g f() {
        WeakReference<com.yy.base.memoryrecycle.views.g> r0 = this.b;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    public String g() {
        return this.f;
    }

    public String h() {
        String r0 = this.e;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public void i() {
    }

    public void j() {
    }

    public void k() {
    }

    public void l() {
        this.g = SystemClock.elapsedRealtime();
    }

    public void m(String r1) {
        this.c = r1;
    }

    public abstract void n(com.yy.base.memoryrecycle.views.g r1);

    public void o(long r1) {
        this.d = r1;
    }

    public void p(String r1) {
        this.f = r1;
    }

    public void q(String r1) {
        this.e = r1;
    }

    public String toString() {
        return "ViewBindAnimator{target=" + f() + ", tag='" + e() + "', windowName='" + h() + "', targetId='" + g() + "'}";
    }
}
