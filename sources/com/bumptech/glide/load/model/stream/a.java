package com.bumptech.glide.load.model.stream;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.data.j;
import com.bumptech.glide.load.model.m;
import com.bumptech.glide.load.model.n;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.model.r;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class a implements n<com.bumptech.glide.load.model.g, InputStream> {
    public static final com.bumptech.glide.load.e<Integer> b = null;

    @Nullable
    private final m<com.bumptech.glide.load.model.g, com.bumptech.glide.load.model.g> a;

    /* JADX INFO: renamed from: com.bumptech.glide.load.model.stream.a$a, reason: collision with other inner class name */
    public static class C0168a implements o<com.bumptech.glide.load.model.g, InputStream> {
        private final m<com.bumptech.glide.load.model.g, com.bumptech.glide.load.model.g> a;

        public C0168a() {
            this.a = new m(500);
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public n<com.bumptech.glide.load.model.g, InputStream> d(r r2) {
            return new a(this.a);
        }
    }

    static {
        b = com.bumptech.glide.load.e.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);
    }

    public a(@Nullable m<com.bumptech.glide.load.model.g, com.bumptech.glide.load.model.g> r1) {
        this.a = r1;
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ n.a<InputStream> a(@NonNull com.bumptech.glide.load.model.g r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4) {
        return c(r1, r2, r3, r4);
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ boolean b(@NonNull com.bumptech.glide.load.model.g r1) {
        return d(r1);
    }

    public n.a<InputStream> c(@NonNull com.bumptech.glide.load.model.g r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4) {
        m<com.bumptech.glide.load.model.g, com.bumptech.glide.load.model.g> r5 = this.a;
        if (r5 == null) goto L9;
        com.bumptech.glide.load.model.g r6 = r5.a(r1, 0, 0);
        if (r6 != null) goto L7;
        this.a.b(r1, 0, 0, r1);
        goto L9
    L7:
        r1 = r6;
    L9:
        return new n.a(r1, new j(r1, ((Integer) r4.c(b)).intValue()));
    }

    public boolean d(@NonNull com.bumptech.glide.load.model.g r1) {
        return true;
    }
}
