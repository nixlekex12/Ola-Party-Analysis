package com.bumptech.glide.load.model;

import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class x<Data> implements n<Uri, Data> {
    private static final Set<String> b = null;
    private final n<g, Data> a;

    public static class a implements o<Uri, InputStream> {
        public a() {
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public n<Uri, InputStream> d(r r4) {
            return new x(r4.d(g.class, InputStream.class));
        }
    }

    static {
        b = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"http", "https"})));
    }

    public x(n<g, Data> r1) {
        this.a = r1;
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ n.a a(@NonNull Uri r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4) {
        return c(r1, r2, r3, r4);
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ boolean b(@NonNull Uri r1) {
        return d(r1);
    }

    public n.a<Data> c(@NonNull Uri r2, int r3, int r4, @NonNull com.bumptech.glide.load.f r5) {
        g r0 = new g(r2.toString());
        return this.a.a(r0, r3, r4, r5);
    }

    public boolean d(@NonNull Uri r2) {
        return b.contains(r2.getScheme());
    }
}
