package com.hiyo.hgimage.glide.transform;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import com.hiyo.hgimage.glide.RuntimeContextKt;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class b extends d {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final byte[] c = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
        Charset r0 = com.bumptech.glide.load.c.a;
        Intrinsics.checkNotNullExpressionValue(r0, "CHARSET");
        byte[] r1 = "com.yy.base.imageloader.transform.GlideCircleTransform".getBytes(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).getBytes(charset)");
        c = r1;
    }

    public b() {
    }

    private final Bitmap d(com.bumptech.glide.load.engine.bitmap_recycle.d r13, Bitmap r14) {
        if (r14 != null) goto L5;
        return null;
    L5:
        int r0 = r14.getWidth();
        int r1 = r14.getHeight();
        if (r0 > r1) goto L8;
        float r2 = r0 / 2;
        float r3 = r0;
        float r5 = r3;
        float r4 = 0.0f;
    L9:
        Bitmap r15 = r13.d(r0, r0, Bitmap.Config.ARGB_8888);
        if (r15 != null) goto L12;
        r15 = RuntimeContextKt.a().b(r0, r0, Bitmap.Config.ARGB_8888);
    L12:
        Intrinsics.e(r15);
        Canvas r6 = new Canvas(r15);
        Paint r7 = new Paint();
        Rect r8 = new Rect((int) r4, (int) 0.0f, (int) r3, (int) r5);
        Rect r9 = new Rect((int) 0.0f, (int) 0.0f, (int) r5, (int) r5);
        RectF r10 = new RectF(r9);
        r7.setAntiAlias(true);
        r6.drawARGB(0, 0, 0, 0);
        r7.setColor(-12434878);
        r6.drawRoundRect(r10, r2, r2, r7);
        r7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        r6.drawBitmap(r14, r8, r9, r7);
        return r15;
    L8:
        r4 = (r0 - r1) / 2;
        r5 = r1;
        r3 = r0 - r4;
        r0 = r1;
        r2 = r1 / 2;
        goto L9
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NotNull MessageDigest r2) {
        Intrinsics.checkNotNullParameter(r2, "messageDigest");
        r2.update(c);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.e
    @NotNull
    protected Bitmap c(@NotNull com.bumptech.glide.load.engine.bitmap_recycle.d r1, @NotNull Bitmap r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "pool");
        Intrinsics.checkNotNullParameter(r2, "toTransform");
        Bitmap r5 = d(r1, r2);
        Intrinsics.e(r5);
        return r5;
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(@Nullable Object r1) {
        return r1 instanceof b;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return 1190439477;
    }
}
