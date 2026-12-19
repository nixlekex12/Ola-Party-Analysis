package com.bumptech.glide.load.engine.cache;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.t;
import com.hiyo.hgimage.glide.RuntimeContextKt;

/* JADX INFO: loaded from: classes.dex */
public class h extends com.bumptech.glide.util.h<com.bumptech.glide.load.c, t<?>> implements i {
    private i.a e;

    public h(long r1) {
        super(r1);
    }

    public static /* synthetic */ void p(h r0, int r1) {
        r0.r(r1);
    }

    private /* synthetic */ void r(int r5) {
        if (r5 < 40) goto L6;
        a();
        return;
    L6:
        if (r5 < 20) goto L8;
    L9:
        o(j() / 2);
        return;
    L8:
        if (r5 == 15) goto L9;
    }

    @Override // com.bumptech.glide.load.engine.cache.i
    @Nullable
    public /* bridge */ /* synthetic */ t b(@NonNull com.bumptech.glide.load.c r1, @Nullable t r2) {
        return (t) super.m(r1, r2);
    }

    @Override // com.bumptech.glide.load.engine.cache.i
    @SuppressLint({"InlinedApi"})
    public void c(final int r4) {
        Runnable r0 = new g(this, r4);
        com.hiyo.hgimage.glide.k r5 = RuntimeContextKt.c();
        if (r5 != null) goto L5;
    L7:
        r0.run();
        return;
    L5:
        if (r5.c() == false) goto L7;
        RuntimeContextKt.d().b(1000, r0);
    }

    @Override // com.bumptech.glide.load.engine.cache.i
    @Nullable
    public /* bridge */ /* synthetic */ t d(@NonNull com.bumptech.glide.load.c r1) {
        return (t) super.n(r1);
    }

    @Override // com.bumptech.glide.load.engine.cache.i
    public void e(@NonNull i.a r1) {
        this.e = r1;
    }

    @Override // com.bumptech.glide.util.h
    protected /* bridge */ /* synthetic */ int k(@Nullable t<?> r1) {
        return q(r1);
    }

    @Override // com.bumptech.glide.util.h
    protected /* bridge */ /* synthetic */ void l(@NonNull com.bumptech.glide.load.c r1, @Nullable t<?> r2) {
        s(r1, r2);
    }

    protected int q(@Nullable t<?> r1) {
        if (r1 != null) goto L6;
        return super.k(null);
    L6:
        return r1.getSize();
    }

    protected void s(@NonNull com.bumptech.glide.load.c r1, @Nullable t<?> r2) {
        i.a r3 = this.e;
        if (r3 == null) goto L7;
        if (r2 == null) goto L8;
        r3.d(r2);
        return;
    L8:
        return;
    }
}
