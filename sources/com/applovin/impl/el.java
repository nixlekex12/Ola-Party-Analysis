package com.applovin.impl;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class el {
    private final WeakHashMap a;
    private final Object b;
    private final Handler c;
    private boolean d;
    private final WeakReference e;
    private final ViewTreeObserver.OnPreDrawListener f;
    private a g;

    public interface a {
        void a(int r1, int r2);
    }

    public el(View r2) {
        this.a = new WeakHashMap();
        this.b = new Object();
        this.c = new Handler();
        this.d = false;
        this.e = new WeakReference(r2);
        ViewTreeObserver r3 = r2.getViewTreeObserver();
        if (r3.isAlive() == false) goto L5;
        ViewTreeObserver.OnPreDrawListener r0 = new lw(this);
        this.f = r0;
        r3.addOnPreDrawListener(r0);
        return;
    L5:
        this.f = null;
    }

    private boolean a(View r2) {
        if (r2 != null) goto L4;
    L8:
        return false;
    L4:
        if (r2.getVisibility() != 0) goto L8;
        if (r2.getParent() == null) goto L8;
        return true;
    }

    public static /* synthetic */ boolean a(el r0) {
        return r0.b();
    }

    public static /* synthetic */ void b(el r0) {
        r0.c();
    }

    private /* synthetic */ boolean b() {
        d();
        return true;
    }

    private /* synthetic */ void c() {
        Object r0 = this.b;
        monitor-enter(r0);
        this.d = false;     // Catch: Throwable -> L20
        Iterator r1 = this.a.entrySet().iterator();     // Catch: Throwable -> L20
        int r3 = -1;
        int r4 = -1;
    L7:
        if (r1.hasNext() == false) goto L15;
        Map.Entry r5 = (Map.Entry) r1.next();     // Catch: Throwable -> L20
        if (a((View) r5.getKey()) == false) goto L7;
        Integer r6 = (Integer) r5.getValue();     // Catch: Throwable -> L20
        if (r3 != (-1)) goto L14;
        if (r4 != (-1)) goto L14;
        r3 = r6.intValue();     // Catch: Throwable -> L20
        r4 = r6.intValue();     // Catch: Throwable -> L20
    L14:
        r3 = Math.min(r3, ((Integer) r5.getValue()).intValue());     // Catch: Throwable -> L20
        r4 = Math.max(r4, ((Integer) r5.getValue()).intValue());     // Catch: Throwable -> L20
        goto L7
    L15:
        a r2 = this.g;     // Catch: Throwable -> L20
        if (r2 == null) goto L18;
        r2.a(r3, r4);     // Catch: Throwable -> L20
    L18:
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L20:
        th = move-exception;
        throw th;
    }

    private void d() {
        if (this.d == false) goto L5;
        return;
    L5:
        this.d = true;
        this.c.postDelayed(new mw(this), 100);
    }

    public void a() {
        this.g = null;
        View r0 = (View) this.e.get();
        if (r0 == null) goto L11;
        ViewTreeObserver r1 = r0.getViewTreeObserver();
        if (r1.isAlive() == false) goto L9;
        ViewTreeObserver.OnPreDrawListener r2 = this.f;
        if (r2 == null) goto L9;
        r1.removeOnPreDrawListener(r2);
    L9:
        this.e.clear();
        return;
    }

    public void a(View r3, int r4) {
        Object r0 = this.b;
        monitor-enter(r0);
        this.a.put(r3, Integer.valueOf(r4));     // Catch: Throwable -> L7
        d();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void a(a r1) {
        this.g = r1;
    }

    public void b(View r3) {
        Object r0 = this.b;
        monitor-enter(r0);
        this.a.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
