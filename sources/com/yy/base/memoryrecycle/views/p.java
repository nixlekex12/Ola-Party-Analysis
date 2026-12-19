package com.yy.base.memoryrecycle.views;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import androidx.annotation.RequiresApi;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class p {
    private static g.a e;
    private ArrayList<WeakReference<g.a>> a;
    private boolean b;
    private boolean c;
    private ArrayList<a> d;

    private static class a {
        String a;
        Rect b;
        int c;
        int d;
        int e;
        int f;
        Drawable g;

        private a() {
        }

        /* synthetic */ a(o r1) {
            this();
        }
    }

    public p(String r2) {
        this.d = new ArrayList(6);
    }

    private boolean b() {
        return false;
    }

    private a e(String r4) {
        Iterator<a> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        a r1 = r0.next();
        if (TextUtils.equals(r4, r1.a) == false) goto L4;
        return r1;
    L8:
        return null;
    }

    private void r(String r2) {
        a r3 = e(r2);
        if (r3 == null) goto L6;
        this.d.remove(r3);
        return;
    }

    private void u(g r7) {
        View r8 = r7.getTheRealView();
        if (this.d.size() <= 0) goto L31;
        ArrayList r0 = new ArrayList(this.d);
        this.d.clear();
        Iterator r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L37;
        a r2 = (a) r1.next();
        if (TextUtils.equals(r2.a, "requestLayout") == false) goto L11;
        r8.requestLayout();
    L29:
        if (com.yy.base.a.b == false) goto L6;
        com.yy.base.a.l("YYRecycleView", "restoreAction:%s", new Object[]{r2.a});
        goto L6
    L11:
        if (TextUtils.equals(r2.a, "forceLayout") == false) goto L14;
        r8.forceLayout();
        goto L29
    L14:
        if (TextUtils.equals(r2.a, "invalidateDirty") == false) goto L17;
        r8.invalidate(r2.b);
        goto L29
    L17:
        if (TextUtils.equals(r2.a, "invalidate") == false) goto L20;
        r8.invalidate();
        goto L29
    L20:
        if (TextUtils.equals(r2.a, "invalidateRect") == false) goto L23;
        r8.invalidate(r2.c, r2.d, r2.e, r2.f);
        goto L29
    L23:
        if (TextUtils.equals(r2.a, "invalidateOutline") == false) goto L26;
        r8.invalidateOutline();
        goto L29
    L26:
        if (TextUtils.equals(r2.a, "invalidateDrawable") == false) goto L29;
        r8.invalidateDrawable(r2.g);
        goto L29
    L37:
        return;
    }

    public static void v(g.a r1) {
        if (e != null) goto L5;
    L9:
        e = r1;
        return;
    L5:
        if (com.yy.base.a.b == false) goto L9;
        throw new RuntimeException("不要重置别人的监听");
    }

    public synchronized void a(g.a r3) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.a != null) goto L7;
        this.a = new ArrayList(3);     // Catch: Throwable -> L13
    L7:
        if (c(r3) == false) goto L10;
        monitor-exit(this);
        return;
    L10:
        this.a.add(new WeakReference(r3));     // Catch: Throwable -> L13
        monitor-exit(this);
    }

    synchronized boolean c(g.a r3) {
        monitor-enter(this);
        ArrayList<WeakReference<g.a>> r0 = this.a;     // Catch: Throwable -> L18
        if (r0 != null) goto L6;
    L17:
        boolean r4 = false;
    L15:
        monitor-exit(this);
        return r4;
    L6:
        if (r0.size() <= 0) goto L17;
        Iterator<WeakReference<g.a>> r1 = this.a.iterator();     // Catch: Throwable -> L18
    L9:
        if (r1.hasNext() == false) goto L17;
        WeakReference<g.a> r2 = r1.next();     // Catch: Throwable -> L18
        if (r2 == null) goto L9;
        if (r2.get() != r3) goto L9;
        r4 = true;
    L18:
        th = move-exception;
        throw th;
    }

    public int d(g r3) {
        if (b() == true) goto L5;
        return -1;
    L5:
        if (this.b == false) goto L7;
    L8:
        r("forceLayout");
        a r0 = new a(null);
        r0.a = "forceLayout";
        this.d.add(r0);
        return 1;
    L7:
        if (this.c == true) goto L8;
        return -1;
    }

    public int f(g r3) {
        if (b() == true) goto L5;
        return -1;
    L5:
        if (this.b == false) goto L7;
    L8:
        r("invalidate");
        a r0 = new a(null);
        r0.a = "invalidate";
        this.d.add(r0);
        return 1;
    L7:
        if (this.c == true) goto L8;
        return -1;
    }

    public int g(g r3, int r4, int r5, int r6, int r7) {
        if (b() == true) goto L5;
        return -1;
    L5:
        if (this.b == false) goto L7;
    L8:
        r("invalidateRect");
        a r0 = new a(null);
        r0.a = "invalidateRect";
        r0.c = r4;
        r0.d = r5;
        r0.e = r6;
        r0.f = r7;
        this.d.add(r0);
        return 1;
    L7:
        if (this.c == true) goto L8;
        return -1;
    }

    public int h(g r3, Rect r4) {
        if (b() == true) goto L5;
        return -1;
    L5:
        if (this.b == false) goto L7;
    L8:
        r("invalidateDirty");
        a r0 = new a(null);
        r0.a = "invalidateDirty";
        r0.b = r4;
        this.d.add(r0);
        return 1;
    L7:
        if (this.c == true) goto L8;
        return -1;
    }

    public int i(g r3, Drawable r4) {
        if (b() == true) goto L5;
        return -1;
    L5:
        if (this.b == false) goto L7;
    L8:
        r("invalidateDrawable");
        a r0 = new a(null);
        r0.a = "invalidateDrawable";
        r0.g = r4;
        this.d.add(r0);
        return 1;
    L7:
        if (this.c == true) goto L8;
        return -1;
    }

    @RequiresApi
    public int j(g r3) {
        if (b() == true) goto L5;
        return -1;
    L5:
        if (this.b == false) goto L7;
    L8:
        r("invalidateOutline");
        a r0 = new a(null);
        r0.a = "invalidateOutline";
        this.d.add(r0);
        return 1;
    L7:
        if (this.c == true) goto L8;
        return -1;
    }

    public boolean k() {
        return this.c;
    }

    public synchronized void l(g r2) {
        monitor-enter(this);
        if (r2 != null) goto L15;
        monitor-exit(this);
        return;
    L15:
        this.b = false;     // Catch: Throwable -> L12
        if (this.c == true) goto L10;
        o(r2);     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public synchronized void m(g r2) {
        monitor-enter(this);
        if (r2 != null) goto L15;
        monitor-exit(this);
        return;
    L15:
        this.b = true;     // Catch: Throwable -> L12
        if (this.c == true) goto L10;
        n(r2);     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public void n(g r3) {
        ArrayList<WeakReference<g.a>> r0 = this.a;
        if (r0 != null) goto L5;
    L14:
        g.a r1 = e;
        if (r1 == null) goto L25;
        r1.onViewInvisible(r3);
        return;
    L25:
        return;
    L5:
        if (r0.size() <= 0) goto L14;
        Iterator<WeakReference<g.a>> r2 = this.a.iterator();
    L8:
        if (r2.hasNext() == false) goto L14;
        WeakReference<g.a> r4 = r2.next();
        if (r4 == null) goto L8;
        g.a r5 = r4.get();
        if (r5 == null) goto L8;
        r5.onViewInvisible(r3);
        goto L8
    }

    public void o(g r3) {
        u(r3);
        ArrayList<WeakReference<g.a>> r0 = this.a;
        if (r0 != null) goto L5;
    L14:
        g.a r1 = e;
        if (r1 == null) goto L25;
        r1.onViewVisible(r3);
        return;
    L25:
        return;
    L5:
        if (r0.size() <= 0) goto L14;
        Iterator<WeakReference<g.a>> r2 = this.a.iterator();
    L8:
        if (r2.hasNext() == false) goto L14;
        WeakReference<g.a> r4 = r2.next();
        if (r4 == null) goto L8;
        g.a r5 = r4.get();
        if (r5 == null) goto L8;
        r5.onViewVisible(r3);
        goto L8
    }

    public synchronized void p(g r2) {
        monitor-enter(this);
        if (r2 != null) goto L15;
        monitor-exit(this);
        return;
    L15:
        this.c = true;     // Catch: Throwable -> L12
        if (this.b == true) goto L10;
        n(r2);     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public synchronized void q(g r2) {
        monitor-enter(this);
        if (r2 != null) goto L15;
        monitor-exit(this);
        return;
    L15:
        this.c = false;     // Catch: Throwable -> L12
        if (this.b == true) goto L10;
        o(r2);     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public synchronized void s(g.a r4) {
        monitor-enter(this);
        ArrayList<WeakReference<g.a>> r0 = this.a;     // Catch: Throwable -> L19
        if (r0 != null) goto L6;
    L17:
        monitor-exit(this);
        return;
    L6:
        if (r0.size() <= 0) goto L17;
        Iterator<WeakReference<g.a>> r1 = this.a.iterator();     // Catch: Throwable -> L19
    L9:
        if (r1.hasNext() == false) goto L17;
        WeakReference<g.a> r2 = r1.next();     // Catch: Throwable -> L19
        if (r2 == null) goto L9;
        if (r2.get() != r4) goto L9;
        this.a.remove(r2);     // Catch: Throwable -> L19
        monitor-exit(this);
        return;
    L19:
        th = move-exception;
        throw th;
    }

    public int t(g r3) {
        if (b() == true) goto L5;
        return -1;
    L5:
        if (this.b == false) goto L7;
    L8:
        r("requestLayout");
        a r0 = new a(null);
        r0.a = "requestLayout";
        this.d.add(r0);
        return 1;
    L7:
        if (this.c == true) goto L8;
        return -1;
    }

    public void w(g r1, int r2) {
    }

    public void x(g r3, Animation r4) {
        ArrayList<WeakReference<g.a>> r0 = this.a;
        if (r0 != null) goto L5;
    L14:
        g.a r1 = e;
        if (r1 == null) goto L25;
        r1.onStartAnimation(r3, r4);
        return;
    L25:
        return;
    L5:
        if (r0.size() <= 0) goto L14;
        Iterator<WeakReference<g.a>> r2 = this.a.iterator();
    L8:
        if (r2.hasNext() == false) goto L14;
        WeakReference<g.a> r5 = r2.next();
        if (r5 == null) goto L8;
        g.a r6 = r5.get();
        if (r6 == null) goto L8;
        r6.onStartAnimation(r3, r4);
        goto L8
    }
}
