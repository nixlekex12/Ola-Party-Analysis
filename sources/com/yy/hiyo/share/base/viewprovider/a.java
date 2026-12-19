package com.yy.hiyo.share.base.viewprovider;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.share.base.i;
import com.yy.hiyo.share.base.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a implements i {
    private Context a;
    private View b;
    private int c;
    private List<l> d;
    private List<Object> e;
    private Runnable f;

    /* JADX INFO: renamed from: com.yy.hiyo.share.base.viewprovider.a$a, reason: collision with other inner class name */
    class RunnableC2315a implements Runnable {
        final /* synthetic */ a a;

        RunnableC2315a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.c(this.a, 1);
            Object r0 = new Object();
            this.a.u(r0);
            a.d(this.a);
            this.a.s(r0);
        }
    }

    class b implements Runnable {
        final /* synthetic */ Object a;
        final /* synthetic */ a b;

        b(a r1, Object r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.e(this.b).add(this.a);
        }
    }

    class c implements Runnable {
        final /* synthetic */ Object a;
        final /* synthetic */ a b;

        c(a r1, Object r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.e(this.b).remove(this.a) == true) goto L6;
            return;
        L6:
            if (a.e(this.b).isEmpty() == false) goto L9;
            a.f(this.b);
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ a a;

        d(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.g(this.a);
            a.h(this.a, null);
        }
    }

    class e implements Runnable {
        final /* synthetic */ a a;

        e(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.c(this.a, 0);
            a.i(this.a).clear();
            a.e(this.a).clear();
            a.j(this.a);
        }
    }

    class f implements Runnable {
        final /* synthetic */ a a;

        f(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.c(this.a, 2);
            Iterator r0 = a.i(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((l) r0.next()).a(a.k(this.a));
            goto L4
        L6:
            a.i(this.a).clear();
        }
    }

    class g implements Runnable {
        final /* synthetic */ l a;
        final /* synthetic */ a b;

        g(a r1, l r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.b(this.b) != 2) goto L8;
            l r0 = this.a;
            if (r0 == null) goto L17;
            r0.a(a.k(this.b));
            return;
        L17:
            return;
        L8:
            if (a.b(this.b) != 1) goto L13;
            if (this.a == null) goto L19;
            a.i(this.b).add(this.a);
            return;
        L19:
            return;
        L13:
            if (this.a == null) goto L15;
            a.i(this.b).add(this.a);
        L15:
            a.l(this.b);
        }
    }

    public a(@NotNull Context r2) {
        this.d = new ArrayList();
        this.e = new LinkedList();
        this.a = r2;
        this.b = n();
    }

    static /* synthetic */ int b(a r0) {
        return r0.c;
    }

    static /* synthetic */ int c(a r0, int r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ void d(a r0) {
        r0.v();
    }

    static /* synthetic */ List e(a r0) {
        return r0.e;
    }

    static /* synthetic */ void f(a r0) {
        r0.x();
    }

    static /* synthetic */ void g(a r0) {
        r0.t();
    }

    static /* synthetic */ Runnable h(a r0, Runnable r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ List i(a r0) {
        return r0.d;
    }

    static /* synthetic */ void j(a r0) {
        r0.m();
    }

    static /* synthetic */ View k(a r0) {
        return r0.b;
    }

    static /* synthetic */ void l(a r0) {
        r0.y();
    }

    private void m() {
        Runnable r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        u.Y(r0);
        this.f = null;
    }

    private void t() {
        com.yy.hiyo.share.base.common.a.a(new f(this));
    }

    private void v() {
        this.b.setLayoutParams(new ViewGroup.LayoutParams(q(), p()));
        r();
        this.b.measure(View.MeasureSpec.makeMeasureSpec(q(), 1073741824), View.MeasureSpec.makeMeasureSpec(p(), 1073741824));
        View r0 = this.b;
        r0.layout(0, 0, r0.getMeasuredWidth(), this.b.getMeasuredHeight());
    }

    private void x() {
        Runnable r0 = this.f;
        if (r0 == null) goto L5;
        u.Y(r0);
    L5:
        d r1 = new d(this);
        this.f = r1;
        u.X(r1, 300);
    }

    private void y() {
        com.yy.hiyo.share.base.common.a.a(new RunnableC2315a(this));
    }

    @Override // com.yy.hiyo.share.base.i
    public void a(l r2) {
        com.yy.hiyo.share.base.common.a.a(new g(this, r2));
    }

    protected abstract View n();

    public Context o() {
        return this.a;
    }

    protected abstract int p();

    protected abstract int q();

    protected abstract void r();

    protected final void s(Object r2) {
        com.yy.hiyo.share.base.common.a.a(new c(this, r2));
    }

    protected final void u(Object r2) {
        com.yy.hiyo.share.base.common.a.a(new b(this, r2));
    }

    public void w() {
        com.yy.hiyo.share.base.common.a.a(new e(this));
    }
}
