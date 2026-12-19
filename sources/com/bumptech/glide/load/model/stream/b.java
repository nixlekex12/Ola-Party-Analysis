package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.model.n;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.model.r;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class b implements n<Uri, InputStream> {
    private final Context a;

    public static class a implements o<Uri, InputStream> {
        private final Context a;

        public a(Context r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public n<Uri, InputStream> d(r r2) {
            return new b(this.a);
        }
    }

    public b(Context r1) {
        this.a = r1.getApplicationContext();
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ n.a<InputStream> a(@NonNull Uri r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4) {
        return c(r1, r2, r3, r4);
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ boolean b(@NonNull Uri r1) {
        return d(r1);
    }

    public n.a<InputStream> c(@NonNull Uri r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4) {
        if (com.bumptech.glide.load.data.mediastore.b.d(r2, r3) == true) goto L5;
        return null;
    L5:
        return new n.a(new com.bumptech.glide.signature.d(r1), com.bumptech.glide.load.data.mediastore.c.e(this.a, r1));
    }

    public boolean d(@NonNull Uri r1) {
        return com.bumptech.glide.load.data.mediastore.b.a(r1);
    }
}
