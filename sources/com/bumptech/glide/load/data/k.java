package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class k implements e<InputStream> {
    private final RecyclableBufferedInputStream a;

    public static final class a implements e.a<InputStream> {
        private final com.bumptech.glide.load.engine.bitmap_recycle.b a;

        public a(com.bumptech.glide.load.engine.bitmap_recycle.b r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.data.e.a
        @NonNull
        public Class<InputStream> a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.e.a
        @NonNull
        public /* bridge */ /* synthetic */ e<InputStream> b(InputStream r1) {
            return c(r1);
        }

        @NonNull
        public e<InputStream> c(InputStream r3) {
            return new k(r3, this.a);
        }
    }

    public k(InputStream r2, com.bumptech.glide.load.engine.bitmap_recycle.b r3) {
        RecyclableBufferedInputStream r0 = new RecyclableBufferedInputStream(r2, r3);
        this.a = r0;
        r0.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.e
    @NonNull
    public /* bridge */ /* synthetic */ InputStream a() throws IOException {
        return d();
    }

    @Override // com.bumptech.glide.load.data.e
    public void b() {
        this.a.release();
    }

    public void c() {
        this.a.b();
    }

    @NonNull
    public InputStream d() throws IOException {
        this.a.reset();
        return this.a;
    }
}
