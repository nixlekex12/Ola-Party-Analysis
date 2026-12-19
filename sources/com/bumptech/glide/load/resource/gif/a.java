package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder;
import com.bumptech.glide.util.m;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class a implements com.bumptech.glide.load.g<ByteBuffer, c> {
    private static final C0171a f = null;
    private static final b g = null;
    private final Context a;
    private final List<ImageHeaderParser> b;
    private final b c;
    private final C0171a d;
    private final com.bumptech.glide.load.resource.gif.b e;

    /* JADX INFO: renamed from: com.bumptech.glide.load.resource.gif.a$a, reason: collision with other inner class name */
    @VisibleForTesting
    static class C0171a {
        C0171a() {
        }

        GifDecoder a(GifDecoder.a r2, com.bumptech.glide.load.resource.gif.gifdecoder.b r3, ByteBuffer r4, int r5) {
            return new com.bumptech.glide.load.resource.gif.gifdecoder.d(r2, r3, r4, r5);
        }
    }

    @VisibleForTesting
    static class b {
        private final Queue<com.bumptech.glide.load.resource.gif.gifdecoder.c> a;

        b() {
            this.a = m.g(0);
        }

        synchronized com.bumptech.glide.load.resource.gif.gifdecoder.c a(ByteBuffer r2) {
            monitor-enter(this);
            com.bumptech.glide.load.resource.gif.gifdecoder.c r0 = this.a.poll();     // Catch: Throwable -> L9
            if (r0 != null) goto L6;
            r0 = new com.bumptech.glide.load.resource.gif.gifdecoder.c();     // Catch: Throwable -> L9
        L6:
            com.bumptech.glide.load.resource.gif.gifdecoder.c r3 = r0.p(r2);     // Catch: Throwable -> L9
            monitor-exit(this);
            return r3;
        L9:
            th = move-exception;
            throw th;
        }

        synchronized void b(com.bumptech.glide.load.resource.gif.gifdecoder.c r2) {
            monitor-enter(this);
            r2.a();     // Catch: Throwable -> L6
            this.a.offer(r2);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }
    }

    static {
        f = new C0171a();
        g = new b();
    }

    public a(Context r8, List<ImageHeaderParser> r9, com.bumptech.glide.load.engine.bitmap_recycle.d r10, com.bumptech.glide.load.engine.bitmap_recycle.b r11) {
        this(r8, r9, r10, r11, g, f);
    }

    @VisibleForTesting
    a(Context r1, List<ImageHeaderParser> r2, com.bumptech.glide.load.engine.bitmap_recycle.d r3, com.bumptech.glide.load.engine.bitmap_recycle.b r4, b r5, C0171a r6) {
        this.a = r1.getApplicationContext();
        this.b = r2;
        this.d = r6;
        this.e = new com.bumptech.glide.load.resource.gif.b(r3, r4);
        this.c = r5;
    }

    @Nullable
    private e d(ByteBuffer r15, int r16, int r17, com.bumptech.glide.load.resource.gif.gifdecoder.c r18, com.bumptech.glide.load.f r19, @Nullable com.bumptech.glide.load.engine.g.b r20) {
        com.bumptech.glide.util.g.b();
        com.bumptech.glide.load.resource.gif.gifdecoder.b r4 = r18.c();     // Catch: Throwable -> L24
        if (r4.b() > 0) goto L6;
    L22:
        m.u("BufferGifDecoder", 2);
        return null;
    L6:
        if (r4.c() != 0) goto L22;
        if (r19.c(i.a) != DecodeFormat.PREFER_RGB_565) goto L11;
        Bitmap.Config r5 = Bitmap.Config.RGB_565;     // Catch: Throwable -> L24
    L12:
        int r7 = e(r4, r16, r17);     // Catch: Throwable -> L24
        GifDecoder r9 = this.d.a(this.e, r4, r15, r7);     // Catch: Throwable -> L24
        r9.b(r5);     // Catch: Throwable -> L24
        r9.advance();     // Catch: Throwable -> L24
        Bitmap r13 = r9.getNextFrame();     // Catch: Throwable -> L24
        if (r13 != null) goto L16;
        m.u("BufferGifDecoder", 2);
        return null;
    L16:
        com.bumptech.glide.load.resource.b r10 = com.bumptech.glide.load.resource.b.c();     // Catch: Throwable -> L24
        c r6 = new c(this.a, r9, r10, r16, r17, r13);     // Catch: Throwable -> L24
        if (r20 == null) goto L19;
        r20.a(ImageHeaderParser.ImageType.GIF);     // Catch: Throwable -> L24
    L19:
        e r0 = new e(r6);     // Catch: Throwable -> L24
        m.u("BufferGifDecoder", 2);
        return r0;
    L11:
        r5 = Bitmap.Config.ARGB_8888;     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        m.u("BufferGifDecoder", 2);
        throw th;
    }

    private static int e(com.bumptech.glide.load.resource.gif.gifdecoder.b r1, int r2, int r3) {
        int r4 = Math.min(r1.a() / r3, r1.d() / r2);
        if (r4 != 0) goto L5;
        int r5 = 0;
    L6:
        int r6 = Math.max(1, r5);
        m.u("BufferGifDecoder", 2);
        return r6;
    L5:
        r5 = Integer.highestOneBit(r4);
        goto L6
    }

    @Override // com.bumptech.glide.load.g
    public /* bridge */ /* synthetic */ boolean a(@NonNull ByteBuffer r1, @NonNull com.bumptech.glide.load.f r2) throws IOException {
        return f(r1, r2);
    }

    @Override // com.bumptech.glide.load.g
    @Nullable
    public /* bridge */ /* synthetic */ t<c> b(@NonNull ByteBuffer r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4, @Nullable com.bumptech.glide.load.engine.g.b r5) throws IOException {
        return c(r1, r2, r3, r4, r5);
    }

    @Nullable
    public t<c> c(@NonNull ByteBuffer r9, int r10, int r11, @NonNull com.bumptech.glide.load.f r12, @Nullable com.bumptech.glide.load.engine.g.b r13) throws IOException {
        com.bumptech.glide.load.resource.gif.gifdecoder.c r0 = this.c.a(r9);
        e r14 = d(r9, r10, r11, r0, r12, r13);     // Catch: Throwable -> L6
        this.c.b(r0);
        return r14;
    L6:
        th = move-exception;
        this.c.b(r0);
        throw th;
    }

    public boolean f(@NonNull ByteBuffer r2, @NonNull com.bumptech.glide.load.f r3) throws IOException {
        if (((Boolean) r3.c(i.b)).booleanValue() == false) goto L5;
    L7:
        return false;
    L5:
        if (com.bumptech.glide.load.b.g(this.b, r2) != ImageHeaderParser.ImageType.GIF) goto L7;
        return true;
    }
}
