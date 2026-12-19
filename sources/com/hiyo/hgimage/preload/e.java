package com.hiyo.hgimage.preload;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.request.h;
import com.bumptech.glide.request.target.k;
import com.hiyo.hgimage.api.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class e<T> implements h<T> {

    @Nullable
    private final g<T> a;

    @Nullable
    private c<T> b;

    public e(@Nullable g<T> r1) {
        this.a = r1;
    }

    public final void a(@Nullable c<T> r1) {
        this.b = r1;
    }

    @Override // com.bumptech.glide.request.h
    public /* synthetic */ boolean c(Object r1, Object r2, k r3, DataSource r4, boolean r5, s r6) {
        return com.bumptech.glide.request.g.b(this, r1, r2, r3, r4, r5, r6);
    }

    @Override // com.bumptech.glide.request.h
    public boolean f(@Nullable GlideException r1, @Nullable Object r2, @Nullable k<T> r3, boolean r4) {
        g<T> r5 = this.a;
        if (r5 == null) goto L5;
        Intrinsics.f(r1, "null cannot be cast to non-null type java.lang.Exception{ kotlin.TypeAliasesKt.Exception }");
        r5.onLoadFailed(r1);
    L5:
        c<T> r6 = this.b;
        if (r6 == null) goto L10;
        r6.a();
        return false;
    L10:
        return false;
    }

    @Override // com.bumptech.glide.request.h
    public boolean j(T r2, @Nullable Object r3, @Nullable k<T> r4, @Nullable DataSource r5, boolean r6) {
        g<T> r0 = this.a;
        if (r0 == null) goto L5;
        r0.onResourceReady(r2, r6, r5);
    L5:
        c<T> r1 = this.b;
        if (r1 == null) goto L9;
        r1.b(r2);
    L9:
        return com.bumptech.glide.request.g.a(this, r2, r3, r4, r5, r6);
    }
}
