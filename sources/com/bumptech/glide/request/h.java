package com.bumptech.glide.request;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.s;

/* JADX INFO: loaded from: classes.dex */
public interface h<R> {
    boolean c(R r1, Object r2, com.bumptech.glide.request.target.k<R> r3, DataSource r4, boolean r5, @Nullable s r6);

    boolean f(@Nullable GlideException r1, Object r2, com.bumptech.glide.request.target.k<R> r3, boolean r4);

    boolean j(R r1, Object r2, com.bumptech.glide.request.target.k<R> r3, DataSource r4, boolean r5);
}
