package com.hiyo.hgimage.gif.decoder;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements com.bumptech.glide.load.resource.transcode.e<Drawable, byte[]> {

    @NotNull
    public static final C0499a e = null;

    @NotNull
    private final com.bumptech.glide.load.engine.bitmap_recycle.d a;

    @NotNull
    private final com.bumptech.glide.load.resource.transcode.e<Bitmap, byte[]> b;

    @NotNull
    private final com.bumptech.glide.load.resource.transcode.e<com.bumptech.glide.load.resource.gif.c, byte[]> c;

    @NotNull
    private final com.bumptech.glide.load.resource.transcode.e<pl.droidsonroids.gif.c, byte[]> d;

    /* JADX INFO: renamed from: com.hiyo.hgimage.gif.decoder.a$a, reason: collision with other inner class name */
    public static final class C0499a {
        private C0499a() {
        }

        public /* synthetic */ C0499a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ t a(C0499a r0, t r1) {
            return r0.c(r1);
        }

        public static final /* synthetic */ t b(C0499a r0, t r1) {
            return r0.d(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final t<com.bumptech.glide.load.resource.gif.c> c(t<Drawable> r2) {
            Intrinsics.f(r2, "null cannot be cast to non-null type com.bumptech.glide.load.engine.Resource<com.bumptech.glide.load.resource.gif.GifDrawable>");
            return r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final t<pl.droidsonroids.gif.c> d(t<Drawable> r2) {
            Intrinsics.f(r2, "null cannot be cast to non-null type com.bumptech.glide.load.engine.Resource<pl.droidsonroids.gif.GifDrawable>");
            return r2;
        }
    }

    static {
        e = new C0499a(null);
    }

    public a(@NotNull com.bumptech.glide.load.engine.bitmap_recycle.d r2, @NotNull com.bumptech.glide.load.resource.transcode.e<Bitmap, byte[]> r3, @NotNull com.bumptech.glide.load.resource.transcode.e<com.bumptech.glide.load.resource.gif.c, byte[]> r4, @NotNull com.bumptech.glide.load.resource.transcode.e<pl.droidsonroids.gif.c, byte[]> r5) {
        Intrinsics.checkNotNullParameter(r2, "bitmapPool");
        Intrinsics.checkNotNullParameter(r3, "bitmapBytesTranscoder");
        Intrinsics.checkNotNullParameter(r4, "gifDrawableBytesTranscoder");
        Intrinsics.checkNotNullParameter(r5, "gifLibTranscoder");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @Override // com.bumptech.glide.load.resource.transcode.e
    @Nullable
    public t<byte[]> a(@NotNull t<Drawable> r3, @NotNull com.bumptech.glide.load.f r4) {
        Intrinsics.checkNotNullParameter(r3, "toTranscode");
        Intrinsics.checkNotNullParameter(r4, "options");
        Drawable r0 = r3.get();
        Intrinsics.checkNotNullExpressionValue(r0, "toTranscode.get()");
        Drawable r1 = r0;
        if ((r1 instanceof BitmapDrawable) == false) goto L6;
        com.bumptech.glide.load.resource.transcode.e<Bitmap, byte[]> r5 = this.b;
        com.bumptech.glide.load.resource.bitmap.d r2 = com.bumptech.glide.load.resource.bitmap.d.d(((BitmapDrawable) r1).getBitmap(), this.a);
        Intrinsics.e(r2);
        return r5.a(r2, r4);
    L6:
        if ((r1 instanceof pl.droidsonroids.gif.c) == false) goto L10;
        com.bumptech.glide.load.resource.transcode.e r6 = this.d;
        t r7 = C0499a.b(e, r3);
    L15:
        return r6.a(r7, r4);
    L10:
        if ((r1 instanceof com.bumptech.glide.load.resource.gif.c) == false) goto L12;
        r6 = this.c;
        r7 = C0499a.a(e, r3);
        goto L15
    L12:
        return null;
    }
}
