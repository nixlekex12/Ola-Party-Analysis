package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.request.target.l;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e extends ContextWrapper {

    @VisibleForTesting
    static final j<?, ?> k = null;
    private final com.bumptech.glide.load.engine.bitmap_recycle.b a;
    private final com.bumptech.glide.util.f.b<Registry> b;
    private final com.bumptech.glide.request.target.g c;
    private final c.a d;
    private final List<com.bumptech.glide.request.h<Object>> e;
    private final Map<Class<?>, j<?, ?>> f;
    private final com.bumptech.glide.load.engine.i g;
    private final f h;
    private final int i;

    @Nullable
    @GuardedBy
    private com.bumptech.glide.request.i j;

    static {
        k = new b();
    }

    public e(@NonNull Context r1, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b r2, @NonNull com.bumptech.glide.util.f.b<Registry> r3, @NonNull com.bumptech.glide.request.target.g r4, @NonNull c.a r5, @NonNull Map<Class<?>, j<?, ?>> r6, @NonNull List<com.bumptech.glide.request.h<Object>> r7, @NonNull com.bumptech.glide.load.engine.i r8, @NonNull f r9, int r10) {
        super(r1.getApplicationContext());
        this.a = r2;
        this.c = r4;
        this.d = r5;
        this.e = r7;
        this.f = r6;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.b = com.bumptech.glide.util.f.a(r3);
    }

    @NonNull
    public <X> l<ImageView, X> a(@NonNull ImageView r2, @NonNull Class<X> r3) {
        return this.c.a(r2, r3);
    }

    @NonNull
    public com.bumptech.glide.load.engine.bitmap_recycle.b b() {
        return this.a;
    }

    public List<com.bumptech.glide.request.h<Object>> c() {
        return this.e;
    }

    public synchronized com.bumptech.glide.request.i d() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.j != null) goto L6;
        this.j = this.d.build().S();     // Catch: Throwable -> L9
    L6:
        com.bumptech.glide.request.i r0 = this.j;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @NonNull
    public <T> j<?, T> e(@NonNull Class<T> r5) {
        j<?, T> r0 = (j) this.f.get(r5);
        if (r0 != null) goto L10;
        Iterator<Map.Entry<Class<?>, j<?, ?>>> r1 = this.f.entrySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        Map.Entry<Class<?>, j<?, ?>> r2 = r1.next();
        if (r2.getKey().isAssignableFrom(r5) == false) goto L6;
        r0 = (j) r2.getValue();
    L10:
        if (r0 == null) goto L12;
        return r0;
    L12:
        return (j<?, T>) k;
    }

    @NonNull
    public com.bumptech.glide.load.engine.i f() {
        return this.g;
    }

    public f g() {
        return this.h;
    }

    public int h() {
        return this.i;
    }

    @NonNull
    public Registry i() {
        return this.b.get();
    }
}
