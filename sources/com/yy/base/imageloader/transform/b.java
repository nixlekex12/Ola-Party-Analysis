package com.yy.base.imageloader.transform;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes5.dex */
public class b extends d {
    private static final byte[] b = null;

    static {
        b = "com.yy.base.imageloader.transform.GlideCircleTransform".getBytes(com.bumptech.glide.load.c.a);
    }

    public b() {
    }

    private Bitmap d(com.bumptech.glide.load.engine.bitmap_recycle.d r12, Bitmap r13) {
        if (r13 != null) goto L5;
        return null;
    L5:
        int r0 = r13.getWidth();
        int r1 = r13.getHeight();
        if (r0 > r1) goto L8;
        float r2 = r0 / 2;
        float r3 = r0;
        float r5 = r3;
        float r4 = 0.0f;
    L9:
        Bitmap r14 = r12.d(r0, r0, Bitmap.Config.ARGB_8888);
        if (r14 != null) goto L12;
        r14 = com.yy.base.memoryrecycle.b.a(r0, r0, Bitmap.Config.ARGB_8888);
    L12:
        Canvas r6 = new Canvas(r14);
        Paint r7 = new Paint();
        Rect r8 = new Rect((int) r4, (int) 0.0f, (int) r3, (int) r5);
        Rect r9 = new Rect((int) 0.0f, (int) 0.0f, (int) r5, (int) r5);
        RectF r10 = new RectF(r9);
        r7.setAntiAlias(true);
        r6.drawARGB(0, 0, 0, 0);
        r7.setColor(-12434878);
        r6.drawRoundRect(r10, r2, r2, r7);
        r7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        r6.drawBitmap(r13, r8, r9, r7);
        return r14;
    L8:
        r4 = (r0 - r1) / 2;
        r5 = r1;
        r3 = r0 - r4;
        r0 = r1;
        r2 = r1 / 2;
        goto L9
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NonNull MessageDigest r2) {
        r2.update(b);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.e
    protected Bitmap c(com.bumptech.glide.load.engine.bitmap_recycle.d r1, Bitmap r2, int r3, int r4) {
        return d(r1, r2);
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object r1) {
        return r1 instanceof b;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return 1190439477;
    }
}
