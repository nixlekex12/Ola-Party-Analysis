package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class v implements m {
    private final Set<com.bumptech.glide.request.target.k<?>> a;

    public v() {
        this.a = Collections.newSetFromMap(new WeakHashMap());
    }

    public void c() {
        this.a.clear();
    }

    @NonNull
    public List<com.bumptech.glide.request.target.k<?>> f() {
        return com.bumptech.glide.util.m.m(this.a);
    }

    public void j(@NonNull com.bumptech.glide.request.target.k<?> r2) {
        this.a.add(r2);
    }

    public void l(@NonNull com.bumptech.glide.request.target.k<?> r2) {
        this.a.remove(r2);
    }

    @Override // com.bumptech.glide.manager.m
    public void onDestroy() {
        Iterator r0 = com.bumptech.glide.util.m.m(this.a).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.bumptech.glide.request.target.k) r0.next()).onDestroy();
        goto L4
    }

    @Override // com.bumptech.glide.manager.m
    public void onStart() {
        Iterator r0 = com.bumptech.glide.util.m.m(this.a).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.bumptech.glide.request.target.k) r0.next()).onStart();
        goto L4
    }

    @Override // com.bumptech.glide.manager.m
    public void onStop() {
        Iterator r0 = com.bumptech.glide.util.m.m(this.a).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.bumptech.glide.request.target.k) r0.next()).onStop();
        goto L4
    }
}
