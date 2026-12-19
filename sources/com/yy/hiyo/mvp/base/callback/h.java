package com.yy.hiyo.mvp.base.callback;

import androidx.annotation.Nullable;
import androidx.lifecycle.u;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.a0;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements a0, u<Boolean> {

    @Nullable
    private a0 a;

    @Nullable
    private WeakReference<a> b;

    public h() {
    }

    public static /* synthetic */ void c(h r0) {
        r0.i();
    }

    public static /* synthetic */ Unit d(a r0, h r1) {
        return h(r0, r1);
    }

    public static /* synthetic */ void e(h r0, int r1, List r2) {
        r0.k(r1, r2);
    }

    public static /* synthetic */ void f(h r0, int r1, String r2, String r3) {
        r0.j(r1, r2, r3);
    }

    private boolean g() {
        WeakReference<a> r0 = this.b;
        if (r0 == null) goto L5;
        a r1 = r0.get();
    L7:
        if (this.a == null) goto L13;
        if (r1 == null) goto L13;
        if (Boolean.TRUE.equals(r1.isDestroyData().f()) == true) goto L13;
        return false;
    L13:
        return true;
    L5:
        r1 = null;
        goto L7
    }

    private static /* synthetic */ Unit h(a r0, h r1) {
        r0.isDestroyData().k(r1);
        return null;
    }

    private /* synthetic */ void i() {
        WeakReference<a> r0 = this.b;
        if (r0 == null) goto L8;
        a r1 = r0.get();
        com.yy.base.logger.m.o();
        if (r1 == null) goto L7;
        r1.isDestroyData().o(this);
    L7:
        this.b.clear();
        this.b = null;
    L8:
        this.a = null;
    }

    private /* synthetic */ void j(int r2, String r3, String r4) {
        com.yy.base.logger.m.o();
        if (g() == true) goto L7;
        a0 r0 = this.a;
        if (r0 == null) goto L7;
        r0.a(r2, r3, r4);
    L7:
        n();
    }

    private /* synthetic */ void k(int r2, List r3) {
        com.yy.base.logger.m.o();
        if (g() == true) goto L7;
        a0 r0 = this.a;
        if (r0 == null) goto L7;
        r0.b(r2, r3);
    L7:
        n();
    }

    public static h l(final a r1, a0 r2) {
        com.yy.base.logger.m.o();
        final h r0 = new h();
        r0.a = r2;
        r0.b = new WeakReference(r1);
        com.yy.hiyo.mvp.base.a.d(new d(r1, r0));
        return r0;
    }

    private void n() {
        Runnable r0 = new e(this);
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        r0.run();
        return;
    L5:
        com.yy.base.taskexecutor.u.W(r0);
    }

    @Override // com.yy.appbase.service.callback.a0
    public void a(final int r2, final String r3, final String r4) {
        com.yy.base.taskexecutor.u.W(new g(this, r2, r3, r4));
    }

    @Override // com.yy.appbase.service.callback.a0
    public void b(final int r2, final List<UserInfoKS> r3) {
        com.yy.base.taskexecutor.u.W(new f(this, r2, r3));
    }

    @Override // com.yy.appbase.service.callback.a0
    public int id() {
        a0 r0 = this.a;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.id();
    }

    public void m(@Nullable Boolean r2) {
        if (Boolean.TRUE.equals(r2) == false) goto L6;
        com.yy.base.logger.m.o();
        n();
        return;
    }

    @Override // androidx.lifecycle.u
    public /* bridge */ /* synthetic */ void onChanged(@Nullable Boolean r1) {
        m(r1);
    }
}
