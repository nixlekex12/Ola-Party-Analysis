package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class x implements com.bumptech.glide.load.g<InputStream, Bitmap> {
    private final l a;
    private final com.bumptech.glide.load.engine.bitmap_recycle.b b;

    static class a implements l.b {
        private final RecyclableBufferedInputStream a;
        private final com.bumptech.glide.util.d b;

        a(RecyclableBufferedInputStream r1, com.bumptech.glide.util.d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l.b
        public void a() {
            this.a.b();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l.b
        public void b(com.bumptech.glide.load.engine.bitmap_recycle.d r2, Bitmap r3) throws IOException {
            IOException r0 = this.b.a();
            if (r0 == null) goto L7;
            if (r3 == null) goto L8;
            r2.b(r3);
            throw r0;
        L8:
            throw r0;
        }
    }

    public x(l r1, com.bumptech.glide.load.engine.bitmap_recycle.b r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.bumptech.glide.load.g
    public /* bridge */ /* synthetic */ boolean a(@NonNull InputStream r1, @NonNull com.bumptech.glide.load.f r2) throws IOException {
        return d(r1, r2);
    }

    @Override // com.bumptech.glide.load.g
    public /* bridge */ /* synthetic */ com.bumptech.glide.load.engine.t<Bitmap> b(@NonNull InputStream r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4, com.bumptech.glide.load.engine.g.b r5) throws IOException {
        return c(r1, r2, r3, r4, r5);
    }

    public com.bumptech.glide.load.engine.t<Bitmap> c(@NonNull InputStream r10, int r11, int r12, @NonNull com.bumptech.glide.load.f r13, com.bumptech.glide.load.engine.g.b r14) throws IOException {
        if ((r10 instanceof RecyclableBufferedInputStream) == false) goto L5;
        RecyclableBufferedInputStream r15 = (RecyclableBufferedInputStream) r10;
        boolean r0 = false;
    L6:
        com.bumptech.glide.util.d r1 = com.bumptech.glide.util.d.b(r15);
        com.bumptech.glide.util.i r3 = new com.bumptech.glide.util.i(r1);
        a r7 = new a(r15, r1);
        com.bumptech.glide.load.engine.t<Bitmap> r16 = this.a.f(r3, r11, r12, r13, r7, r14);     // Catch: Throwable -> L12
        r1.release();
        if (r0 == false) goto L11;
        r15.release();
    L11:
        return r16;
    L12:
        th = move-exception;
        r1.release();
        if (r0 == false) goto L16;
        r15.release();
    L16:
        throw th;
    L5:
        r15 = new RecyclableBufferedInputStream(r10, this.b);
        r0 = true;
        goto L6
    }

    public boolean d(@NonNull InputStream r1, @NonNull com.bumptech.glide.load.f r2) {
        return this.a.p(r1);
    }
}
