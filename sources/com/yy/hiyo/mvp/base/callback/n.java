package com.yy.hiyo.mvp.base.callback;

import androidx.annotation.Nullable;
import androidx.lifecycle.u;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* JADX INFO: loaded from: classes8.dex */
public class n implements Runnable, u<Boolean> {
    private Runnable a;
    private WeakReference<a> b;

    private n(final a r1, Runnable r2) {
        this.a = r2;
        this.b = new WeakReference(r1);
        com.yy.hiyo.mvp.base.a.d(new m(this, r1));
    }

    public static /* synthetic */ void a(n r0) {
        r0.e();
    }

    public static /* synthetic */ Unit b(n r0, a r1) {
        return r0.d(r1);
    }

    private boolean c() {
        a r0 = this.b.get();
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (Boolean.TRUE.equals(r0.isDestroyData().f()) == true) goto L8;
        return false;
    }

    private /* synthetic */ Unit d(a r1) {
        r1.isDestroyData().k(this);
        return null;
    }

    private /* synthetic */ void e() {
        a r0 = this.b.get();
        if (r0 == null) goto L5;
        r0.isDestroyData().o(this);
    L5:
        this.b.clear();
        this.a = null;
    }

    public static Runnable f(a r1, Runnable r2) {
        return new n(r1, r2);
    }

    private void h() {
        com.yy.base.taskexecutor.u.W(new l(this));
    }

    public void g(@Nullable Boolean r2) {
        if (Boolean.TRUE.equals(r2) == false) goto L6;
        h();
        return;
    }

    @Override // androidx.lifecycle.u
    public /* bridge */ /* synthetic */ void onChanged(@Nullable Boolean r1) {
        g(r1);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a != null) goto L5;
    L7:
        h();
        return;
    L5:
        if (c() == true) goto L7;
        this.a.run();
        goto L7
    }
}
