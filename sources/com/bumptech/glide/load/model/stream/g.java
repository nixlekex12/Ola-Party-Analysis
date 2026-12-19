package com.bumptech.glide.load.model.stream;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.model.n;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.model.r;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class g implements n<URL, InputStream> {
    private final n<com.bumptech.glide.load.model.g, InputStream> a;

    public static class a implements o<URL, InputStream> {
        public a() {
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public n<URL, InputStream> d(r r4) {
            return new g(r4.d(com.bumptech.glide.load.model.g.class, InputStream.class));
        }
    }

    public g(n<com.bumptech.glide.load.model.g, InputStream> r1) {
        this.a = r1;
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ n.a<InputStream> a(@NonNull URL r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4) {
        return c(r1, r2, r3, r4);
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ boolean b(@NonNull URL r1) {
        return d(r1);
    }

    public n.a<InputStream> c(@NonNull URL r3, int r4, int r5, @NonNull com.bumptech.glide.load.f r6) {
        return this.a.a(new com.bumptech.glide.load.model.g(r3), r4, r5, r6);
    }

    public boolean d(@NonNull URL r1) {
        return true;
    }
}
