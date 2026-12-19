package com.yy.base.imageloader.transform;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import com.bumptech.glide.util.m;
import com.yy.base.g;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes5.dex */
public class a extends d {
    private static int d = 25;
    private static int e = 1;
    private int b;
    private int c;

    static {
    }

    public a() {
        this(d, e);
    }

    public a(int r2) {
        this(r2, e);
    }

    public a(int r1, int r2) {
        this.b = r1;
        this.c = r2;
    }

    private float d(@NonNull Bitmap r3) {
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
        if (r4 >= 512000) goto L21;
        return 3.0f;
    L21:
        return 0.0f;
    L5:
        r4 = 0;
        goto L7
    }

    private void e(@NonNull Bitmap r1, @NonNull Bitmap r2) {
        r2.setDensity(r1.getDensity());
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NonNull MessageDigest r3) {
        r3.update(("jp.wasabeef.glide.transformations.BlurTransformation.1" + this.b + this.c).getBytes(com.bumptech.glide.load.c.a));
    }

    @Override // com.bumptech.glide.load.resource.bitmap.e
    protected Bitmap c(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.d r3, @NonNull Bitmap r4, int r5, int r6) {
        int r7 = r4.getWidth();
        int r8 = r4.getHeight();
        int r0 = this.c;
        Bitmap r9 = r3.d(r7 / r0, r8 / r0, Bitmap.Config.ARGB_8888);
        e(r4, r9);
        Canvas r10 = new Canvas(r9);
        int r11 = this.c;
        r10.scale(1.0f / r11, 1.0f / r11);
        Paint r12 = new Paint();
        r12.setFlags(2);
        r10.drawBitmap(r4, 0.0f, 0.0f, r12);
        System.currentTimeMillis();
        int r13 = this.b;
        if (r13 > 0) goto L5;
    L6:
        r13 = d;
    L7:
        Bitmap r14 = com.yy.base.utils.blur.a.b(g.b, r9, r13, d(r9));
        System.currentTimeMillis();
        return r14;
    L5:
        if (r13 <= d) goto L7;
        goto L6
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object r3) {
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

    public String toString() {
        return "BlurTransformation(radius=" + this.b + ", sampling=" + this.c + ")";
    }
}
