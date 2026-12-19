package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class z implements com.bumptech.glide.load.g<Bitmap, Bitmap> {

    private static final class a implements com.bumptech.glide.load.engine.t<Bitmap> {
        private final Bitmap a;

        a(@NonNull Bitmap r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.engine.t
        public void a() {
        }

        @Override // com.bumptech.glide.load.engine.t
        @NonNull
        public Class<Bitmap> b() {
            return Bitmap.class;
        }

        @NonNull
        public Bitmap c() {
            return this.a;
        }

        @Override // com.bumptech.glide.load.engine.t
        @NonNull
        public /* bridge */ /* synthetic */ Bitmap get() {
            return c();
        }

        @Override // com.bumptech.glide.load.engine.t
        public int getSize() {
            return com.bumptech.glide.util.m.k(this.a);
        }
    }

    public z() {
    }

    @Override // com.bumptech.glide.load.g
    public /* bridge */ /* synthetic */ boolean a(@NonNull Bitmap r1, @NonNull com.bumptech.glide.load.f r2) throws IOException {
        return d(r1, r2);
    }

    @Override // com.bumptech.glide.load.g
    @Nullable
    public /* bridge */ /* synthetic */ com.bumptech.glide.load.engine.t<Bitmap> b(@NonNull Bitmap r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4, @Nullable com.bumptech.glide.load.engine.g.b r5) throws IOException {
        return c(r1, r2, r3, r4, r5);
    }

    @Nullable
    public com.bumptech.glide.load.engine.t<Bitmap> c(@NonNull Bitmap r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4, @Nullable com.bumptech.glide.load.engine.g.b r5) throws IOException {
        return new a(r1);
    }

    public boolean d(@NonNull Bitmap r1, @NonNull com.bumptech.glide.load.f r2) {
        return true;
    }
}
