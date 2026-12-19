package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface n<Model, Data> {

    public static class a<Data> {
        public final com.bumptech.glide.load.c a;
        public final List<com.bumptech.glide.load.c> b;
        public final com.bumptech.glide.load.data.d<Data> c;

        public a(@NonNull com.bumptech.glide.load.c r2, @NonNull com.bumptech.glide.load.data.d<Data> r3) {
            this(r2, Collections.emptyList(), r3);
        }

        public a(@NonNull com.bumptech.glide.load.c r1, @NonNull List<com.bumptech.glide.load.c> r2, @NonNull com.bumptech.glide.load.data.d<Data> r3) {
            this.a = (com.bumptech.glide.load.c) com.bumptech.glide.util.l.d(r1);
            this.b = (List) com.bumptech.glide.util.l.d(r2);
            this.c = (com.bumptech.glide.load.data.d) com.bumptech.glide.util.l.d(r3);
        }
    }

    @Nullable
    a<Data> a(@NonNull Model r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4);

    boolean b(@NonNull Model r1);
}
