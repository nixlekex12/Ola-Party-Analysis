package com.hiyo.hgimage.glide.transform;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class c extends d {

    @NotNull
    public static final a c = null;

    @NotNull
    private static final byte[] d = null;
    private float b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
        Charset r0 = com.bumptech.glide.load.c.a;
        Intrinsics.checkNotNullExpressionValue(r0, "CHARSET");
        byte[] r1 = "com.yy.base.imageloader.transform.GlideRoundTransform".getBytes(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).getBytes(charset)");
        d = r1;
    }

    @JvmOverloads
    public c(int r2) {
        this.b = Resources.getSystem().getDisplayMetrics().density * r2;
    }

    private final Bitmap d(com.bumptech.glide.load.engine.bitmap_recycle.d r6, Bitmap r7) {
        if (r7 != null) goto L5;
        return null;
    L5:
        Bitmap r8 = r6.d(r7.getWidth(), r7.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(r8, "pool[source.width, sourc… Bitmap.Config.ARGB_8888]");
        Canvas r0 = new Canvas(r8);
        Paint r1 = new Paint();
        Shader.TileMode r3 = Shader.TileMode.CLAMP;
        r1.setShader(new BitmapShader(r7, r3, r3));
        r1.setAntiAlias(true);
        RectF r2 = new RectF(0.0f, 0.0f, r7.getWidth(), r7.getHeight());
        float r9 = this.b;
        r0.drawRoundRect(r2, r9, r9, r1);
        return r8;
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NotNull MessageDigest r2) {
        Intrinsics.checkNotNullParameter(r2, "messageDigest");
        r2.update(d);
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
        return r1 instanceof c;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return 454470821;
    }
}
