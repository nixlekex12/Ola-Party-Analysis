package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
class a implements l {
    private final Set<m> a;
    private boolean b;
    private boolean c;

    a() {
        this.a = Collections.newSetFromMap(new WeakHashMap());
    }

    @Override // com.bumptech.glide.manager.l
    public void a(@NonNull m r2) {
        this.a.remove(r2);
    }

    @Override // com.bumptech.glide.manager.l
    public void b(@NonNull m r2) {
        this.a.add(r2);
        if (this.c == false) goto L6;
        r2.onDestroy();
        return;
    L6:
        if (this.b == false) goto L8;
        r2.onStart();
        return;
    L8:
        r2.onStop();
    }

    void c() {
        this.c = true;
        Iterator r0 = com.bumptech.glide.util.m.m(this.a).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((m) r0.next()).onDestroy();
        goto L4
    }

    void d() {
        this.b = true;
        Iterator r0 = com.bumptech.glide.util.m.m(this.a).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((m) r0.next()).onStart();
        goto L4
    }

    void e() {
        this.b = false;
        Iterator r0 = com.bumptech.glide.util.m.m(this.a).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((m) r0.next()).onStop();
        goto L4
    }
}
