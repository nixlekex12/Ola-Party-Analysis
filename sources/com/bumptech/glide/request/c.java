package com.bumptech.glide.request;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.s;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class c<ResourceT> implements h<ResourceT> {
    public c() {
    }

    public void a(Object r1) {
    }

    @Override // com.bumptech.glide.request.h
    public /* synthetic */ boolean c(Object r1, Object r2, com.bumptech.glide.request.target.k r3, DataSource r4, boolean r5, s r6) {
        return g.b(this, r1, r2, r3, r4, r5, r6);
    }

    @Override // com.bumptech.glide.request.h
    public /* synthetic */ boolean j(Object r1, Object r2, com.bumptech.glide.request.target.k r3, DataSource r4, boolean r5) {
        return g.a(this, r1, r2, r3, r4, r5);
    }
}
