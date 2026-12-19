package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.manager.l;
import com.bumptech.glide.manager.m;
import com.bumptech.glide.manager.r;
import com.bumptech.glide.manager.s;
import com.bumptech.glide.manager.v;
import com.bumptech.glide.request.target.k;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class i implements ComponentCallbacks2, m {
    private static final com.bumptech.glide.request.i m = null;
    private static final com.bumptech.glide.request.i n = null;
    private static final com.bumptech.glide.request.i o = null;
    protected final com.bumptech.glide.c a;
    protected final Context b;
    final l c;

    @GuardedBy
    private final s d;

    @GuardedBy
    private final r f;

    @GuardedBy
    private final v g;
    private final Runnable h;
    private final com.bumptech.glide.manager.c i;
    private final CopyOnWriteArrayList<com.bumptech.glide.request.h<Object>> j;

    @GuardedBy
    private com.bumptech.glide.request.i k;
    private boolean l;

    class a implements Runnable {
        final /* synthetic */ i a;

        a(i r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            i r0 = this.a;
            r0.c.b(r0);
        }
    }

    private static class b extends com.bumptech.glide.request.target.d<View, Object> {
        b(@NonNull View r1) {
            super(r1);
        }

        @Override // com.bumptech.glide.request.target.k
        public void e(@NonNull Object r1, @Nullable com.bumptech.glide.request.transition.f<? super Object> r2) {
        }

        @Override // com.bumptech.glide.request.target.k
        public void i(@Nullable Drawable r1) {
        }

        @Override // com.bumptech.glide.request.target.d
        protected void l(@Nullable Drawable r1) {
        }
    }

    private class c implements com.bumptech.glide.manager.c.a {

        @GuardedBy
        private final s a;
        final /* synthetic */ i b;

        c(@NonNull i r1, s r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.bumptech.glide.manager.c.a
        public void a(boolean r2) {
            if (r2 == false) goto L11;
            i r3 = this.b;
            monitor-enter(r3);
            this.a.e();     // Catch: Throwable -> L8
            monitor-exit(r3);     // Catch: Throwable -> L8
            return;
        L8:
            th = move-exception;
            throw th;
        }
    }

    static {
        m = com.bumptech.glide.request.i.r0(Bitmap.class).S();
        n = com.bumptech.glide.request.i.r0(com.bumptech.glide.load.resource.gif.c.class).S();
        o = com.bumptech.glide.request.i.s0(com.bumptech.glide.load.engine.h.c).c0(Priority.LOW).k0(true);
    }

    public i(@NonNull com.bumptech.glide.c r8, @NonNull l r9, @NonNull r r10, @NonNull Context r11) {
        this(r8, r9, r10, new s(), r8.h(), r11);
    }

    i(com.bumptech.glide.c r2, l r3, r r4, s r5, com.bumptech.glide.manager.d r6, Context r7) {
        this.g = new v();
        a r0 = new a(this);
        this.h = r0;
        this.a = r2;
        this.c = r3;
        this.f = r4;
        this.d = r5;
        this.b = r7;
        com.bumptech.glide.manager.c r8 = r6.a(r7.getApplicationContext(), new c(this, r5));
        this.i = r8;
        if (com.bumptech.glide.util.m.v() == false) goto L5;
        com.bumptech.glide.util.m.z(r0);
    L6:
        r3.b(r8);
        this.j = new CopyOnWriteArrayList(r2.j().c());
        D(r2.j().d());
        r2.r(this);
        return;
    L5:
        r3.b(this);
        goto L6
    }

    private void G(@NonNull k<?> r3) {
        boolean r0 = F(r3);
        com.bumptech.glide.request.e r1 = r3.a();
        if (r0 == false) goto L5;
        return;
    L5:
        if (this.a.s(r3) == true) goto L10;
        if (r1 == null) goto L11;
        r3.h(null);
        r1.clear();
        return;
    L11:
        return;
    }

    public synchronized void A() {
        monitor-enter(this);
        z();     // Catch: Throwable -> L10
        Iterator<i> r0 = this.f.a().iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L8;
        r0.next().z();     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized void B() {
        monitor-enter(this);
        this.d.f();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void C() {
        monitor-enter(this);
        com.bumptech.glide.util.m.b();     // Catch: Throwable -> L10
        B();     // Catch: Throwable -> L10
        Iterator<i> r0 = this.f.a().iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L8;
        r0.next().B();     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    protected synchronized void D(@NonNull com.bumptech.glide.request.i r1) {
        monitor-enter(this);
        this.k = r1.f().c();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized void E(@NonNull k<?> r2, @NonNull com.bumptech.glide.request.e r3) {
        monitor-enter(this);
        this.g.j(r2);     // Catch: Throwable -> L6
        this.d.g(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized boolean F(@NonNull k<?> r4) {
        monitor-enter(this);
        com.bumptech.glide.request.e r0 = r4.a();     // Catch: Throwable -> L16
        if (r0 != null) goto L9;
        monitor-exit(this);
        return true;
    L9:
        if (this.d.a(r0) == false) goto L14;
        this.g.l(r4);     // Catch: Throwable -> L16
        r4.h(null);     // Catch: Throwable -> L16
        monitor-exit(this);
        return true;
    L14:
        monitor-exit(this);
        return false;
    L16:
        th = move-exception;
        throw th;
    }

    @NonNull
    @CheckResult
    public <ResourceType> h<ResourceType> c(@NonNull Class<ResourceType> r4) {
        return new h(this.a, this, r4, this.b);
    }

    @NonNull
    @CheckResult
    public h<Bitmap> f() {
        return c(Bitmap.class).s0(m);
    }

    @NonNull
    @CheckResult
    public h<Drawable> j() {
        return c(Drawable.class);
    }

    @NonNull
    @CheckResult
    public h<File> l() {
        return c(File.class).s0(com.bumptech.glide.request.i.u0(true));
    }

    @NonNull
    @CheckResult
    public h<com.bumptech.glide.load.resource.gif.c> m() {
        return c(com.bumptech.glide.load.resource.gif.c.class).s0(n);
    }

    public void n(@NonNull View r2) {
        o(new b(r2));
    }

    public void o(@Nullable k<?> r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        G(r1);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration r1) {
    }

    @Override // com.bumptech.glide.manager.m
    public synchronized void onDestroy() {
        monitor-enter(this);
        this.g.onDestroy();     // Catch: Throwable -> L10
        Iterator<k<?>> r0 = this.g.f().iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        o(r0.next());     // Catch: Throwable -> L10
        goto L5
    L7:
        this.g.c();     // Catch: Throwable -> L10
        this.d.b();     // Catch: Throwable -> L10
        this.c.a(this);     // Catch: Throwable -> L10
        this.c.a(this.i);     // Catch: Throwable -> L10
        com.bumptech.glide.util.m.A(this.h);     // Catch: Throwable -> L10
        this.a.v(this);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // com.bumptech.glide.manager.m
    public synchronized void onStart() {
        monitor-enter(this);
        B();     // Catch: Throwable -> L6
        this.g.onStart();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.manager.m
    public synchronized void onStop() {
        monitor-enter(this);
        z();     // Catch: Throwable -> L6
        this.g.onStop();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int r2) {
        if (r2 == 60) goto L5;
        return;
    L5:
        if (this.l == false) goto L9;
        y();
        return;
    }

    @NonNull
    @CheckResult
    public h<File> p() {
        return c(File.class).s0(o);
    }

    List<com.bumptech.glide.request.h<Object>> q() {
        return this.j;
    }

    synchronized com.bumptech.glide.request.i r() {
        monitor-enter(this);
        com.bumptech.glide.request.i r0 = this.k;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @NonNull
    <T> j<?, T> s(Class<T> r2) {
        return this.a.j().e(r2);
    }

    @NonNull
    @CheckResult
    public h<Drawable> t(@Nullable Uri r2) {
        return j().G0(r2);
    }

    public synchronized String toString() {
        monitor-enter(this);
        String r0 = super.toString() + "{tracker=" + this.d + ", treeNode=" + this.f + "}";     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @NonNull
    @CheckResult
    public h<Drawable> u(@Nullable @DrawableRes @RawRes Integer r2) {
        return j().H0(r2);
    }

    @NonNull
    @CheckResult
    public h<Drawable> v(@Nullable Object r2) {
        return j().I0(r2);
    }

    @NonNull
    @CheckResult
    public h<Drawable> w(@Nullable String r2) {
        return j().J0(r2);
    }

    public synchronized void x() {
        monitor-enter(this);
        this.d.c();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void y() {
        monitor-enter(this);
        x();     // Catch: Throwable -> L10
        Iterator<i> r0 = this.f.a().iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L8;
        r0.next().x();     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized void z() {
        monitor-enter(this);
        this.d.d();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
