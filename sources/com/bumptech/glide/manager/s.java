package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class s {
    private final Set<com.bumptech.glide.request.e> a;
    private final Set<com.bumptech.glide.request.e> b;
    private boolean c;

    public s() {
        this.a = Collections.newSetFromMap(new WeakHashMap());
        this.b = new HashSet();
    }

    public boolean a(@Nullable com.bumptech.glide.request.e r4) {
        boolean r0 = true;
        if (r4 != null) goto L5;
        return true;
    L5:
        boolean r1 = this.a.remove(r4);
        if (this.b.remove(r4) == true) goto L10;
        if (r1 == true) goto L10;
        r0 = false;
    L10:
        if (r0 == false) goto L12;
        r4.clear();
    L12:
        return r0;
    }

    public void b() {
        Iterator r0 = com.bumptech.glide.util.m.m(this.a).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        a((com.bumptech.glide.request.e) r0.next());
        goto L4
    L6:
        this.b.clear();
    }

    public void c() {
        this.c = true;
        Iterator r0 = com.bumptech.glide.util.m.m(this.a).iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        com.bumptech.glide.request.e r1 = (com.bumptech.glide.request.e) r0.next();
        if (r1.isRunning() == true) goto L9;
        if (r1.b() == false) goto L4;
    L9:
        r1.clear();
        this.b.add(r1);
        goto L4
    }

    public void d() {
        this.c = true;
        Iterator r0 = com.bumptech.glide.util.m.m(this.a).iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        com.bumptech.glide.request.e r1 = (com.bumptech.glide.request.e) r0.next();
        if (r1.isRunning() == false) goto L4;
        r1.pause();
        this.b.add(r1);
        goto L4
    }

    public void e() {
        Iterator r0 = com.bumptech.glide.util.m.m(this.a).iterator();
    L4:
        if (r0.hasNext() == false) goto L13;
        com.bumptech.glide.request.e r1 = (com.bumptech.glide.request.e) r0.next();
        if (r1.b() == true) goto L4;
        if (r1.g() == true) goto L4;
        r1.clear();
        if (this.c == false) goto L11;
        this.b.add(r1);
        goto L4
    L11:
        r1.e();
        goto L4
    }

    public void f() {
        this.c = false;
        Iterator r0 = com.bumptech.glide.util.m.m(this.a).iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        com.bumptech.glide.request.e r1 = (com.bumptech.glide.request.e) r0.next();
        if (r1.b() == true) goto L4;
        if (r1.isRunning() == true) goto L4;
        r1.e();
        goto L4
    L10:
        this.b.clear();
    }

    public void g(@NonNull com.bumptech.glide.request.e r3) {
        this.a.add(r3);
        if (this.c == true) goto L5;
        r3.e();
        return;
    L5:
        r3.clear();
        com.bumptech.glide.util.m.u("RequestTracker", 2);
        this.b.add(r3);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.a.size() + ", isPaused=" + this.c + "}";
    }
}
