package com.yy.hiyo.mvp.base.callback;

import androidx.annotation.Nullable;
import androidx.lifecycle.u;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* JADX INFO: loaded from: classes8.dex */
public class c<T> implements com.yy.base.callback.a<T>, u<Boolean> {
    private com.yy.base.callback.a<T> a;

    @Nullable
    private WeakReference<a> b;

    private c(final a r1, com.yy.base.callback.a<T> r2) {
        this.a = r2;
        this.b = new WeakReference(r1);
        com.yy.hiyo.mvp.base.a.d(new b(this, r1));
    }

    public static /* synthetic */ Unit a(c r0, a r1) {
        return r0.c(r1);
    }

    private boolean b() {
        WeakReference<a> r0 = this.b;
        if (r0 == null) goto L5;
        a r1 = r0.get();
    L7:
        if (this.a == null) goto L15;
        if (r1 == null) goto L15;
        if (r1.isDestroyData() == null) goto L15;
        if (Boolean.TRUE.equals(r1.isDestroyData().f()) == true) goto L15;
        return false;
    L15:
        return true;
    L5:
        r1 = null;
        goto L7
    }

    private /* synthetic */ Unit c(a r1) {
        r1.isDestroyData().k(this);
        return null;
    }

    public static <T> c<T> d(a r1, com.yy.base.callback.a<T> r2) {
        return new c(r1, r2);
    }

    private void f() {
        WeakReference<a> r0 = this.b;
        if (r0 == null) goto L5;
        a r1 = r0.get();
    L6:
        if (r1 != null) goto L8;
    L10:
        WeakReference<a> r2 = this.b;
        if (r2 == null) goto L13;
        r2.clear();
        this.b = null;
    L13:
        this.a = null;
        return;
    L8:
        if (r1.isDestroyData() == null) goto L10;
        r1.isDestroyData().o(this);
        goto L10
    L5:
        r1 = null;
        goto L6
    }

    public void e(@Nullable Boolean r1) {
        if (b() == false) goto L6;
        f();
        return;
    }

    @Override // androidx.lifecycle.u
    public /* bridge */ /* synthetic */ void onChanged(@Nullable Boolean r1) {
        e(r1);
    }

    @Override // com.yy.base.callback.a
    public void onResponse(T r3) {
        if (b() == true) goto L8;
        com.yy.base.callback.a<T> r0 = this.a;
        if (r0 == null) goto L7;
        r0.onResponse(r3);
    L7:
        f();
        return;
    L8:
        Object[] r4 = new Object[2];
        r4[0] = this.a;
        WeakReference<a> r1 = this.b;
        if (r1 == null) goto L11;
        a r2 = r1.get();
    L12:
        r4[1] = r2;
        com.yy.base.logger.m.w("WeakCallback", "onResponse context isDestroy, callback %s, IDestroyable %s", r4);
        goto L7
    L11:
        r2 = null;
        goto L12
    }
}
