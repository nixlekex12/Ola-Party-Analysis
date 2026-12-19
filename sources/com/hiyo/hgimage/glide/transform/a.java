package com.hiyo.hgimage.glide.transform;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.bumptech.glide.util.m;
import com.hiyo.hgimage.glide.RuntimeContextKt;
import com.hiyo.hgimage.glide.j;
import com.hiyo.hgimage.glide.k;
import com.hiyo.hgimage.glide.n;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    @NotNull
    public static final C0501a d = null;
    private final int b;
    private final int c;

    /* JADX INFO: renamed from: com.hiyo.hgimage.glide.transform.a$a, reason: collision with other inner class name */
    public static final class C0501a {
        private C0501a() {
        }

        public /* synthetic */ C0501a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new C0501a(null);
    }

    @JvmOverloads
    public a() {
        int r0 = 0;
        this(r0, r0, 3, null);
    }

    @JvmOverloads
    public a(int r4) {
        this(r4, 0, 2, null);
    }

    @JvmOverloads
    public a(int r1, int r2) {
        this.b = r1;
        this.c = r2;
    }

    public /* synthetic */ a(int r1, int r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = 25;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = 1;
    L8:
        this(r1, r2);
    }

    private final float d(Bitmap r3) {
        if (r3.isRecycled() == true) goto L5;
        int r4 = m.k(r3);
    L7:
        if (r4 <= 5242880) goto L10;
        return 0.5f;
    L10:
        if (r4 <= 1048576) goto L14;
        return 0.75f;
    L14:
        if (r4 >= 102400) goto L18;
        return 5.0f;
    L18:
        if (r4 >= 512000) goto L20;
        return 3.0f;
    L20:
        return 0.0f;
    L5:
        r4 = 0;
        goto L7
    }

    private final void e(Bitmap r1, Bitmap r2) {
        r2.setDensity(r1.getDensity());
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NotNull MessageDigest r4) {
        Intrinsics.checkNotNullParameter(r4, "messageDigest");
        String r0 = "jp.wasabeef.glide.transformations.BlurTransformation.1" + this.b + this.c;
        Charset r1 = com.bumptech.glide.load.c.a;
        Intrinsics.checkNotNullExpressionValue(r1, "CHARSET");
        byte[] r2 = r0.getBytes(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).getBytes(charset)");
        r4.update(r2);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.e
    @Nullable
    protected Bitmap c(@NotNull com.bumptech.glide.load.engine.bitmap_recycle.d r4, @NotNull Bitmap r5, int r6, int r7) {
        Intrinsics.checkNotNullParameter(r4, "pool");
        Intrinsics.checkNotNullParameter(r5, "toTransform");
        k r8 = RuntimeContextKt.c();
        if (r8 == null) goto L14;
        Context r9 = r8.getContext();
        if (r9 == null) goto L14;
        int r10 = r5.getWidth();
        int r0 = r5.getHeight();
        int r1 = this.c;
        Bitmap r11 = r4.d(r10 / r1, r0 / r1, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(r11, "pool.get(scaledWidth, sc… Bitmap.Config.ARGB_8888)");
        e(r5, r11);
        Canvas r12 = new Canvas(r11);
        float r2 = 1;
        int r3 = this.c;
        r12.scale(r2 / r3, r2 / r3);
        Paint r13 = new Paint();
        r13.setFlags(2);
        r12.drawBitmap(r5, 0.0f, 0.0f, r13);
        long r14 = System.currentTimeMillis();
        int r15 = this.b;
        if (r15 <= 0) goto L10;
        if (r15 > 25) goto L10;
    L11:
        r5 = com.hiyo.hgimage.glide.a.a(r9, r11, r15, d(r11));
        long r16 = System.currentTimeMillis() - r14;
        j r17 = RuntimeContextKt.e();
        if (r17 == null) goto L14;
        r17.debug("BlurTransformation", "blur end during: " + r16 + ", bitmap size: " + n.a(r11, ""));
    L10:
        r15 = 25;
    L14:
        return r5;
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof a) == false) goto L9;
        a r4 = (a) r3;
        if (r4.b != this.b) goto L9;
        if (r4.c != this.c) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return (737513610 + (this.b * 1000)) + (this.c * 10);
    }

    @NotNull
    public String toString() {
        return "BlurTransformation(radius=" + this.b + ", sampling=" + this.c + ')';
    }
}
