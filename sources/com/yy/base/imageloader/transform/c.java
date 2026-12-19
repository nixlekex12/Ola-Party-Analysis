package com.yy.base.imageloader.transform;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes5.dex */
public class c extends d {
    private static final byte[] c = null;
    private float b;

    static {
        c = "com.yy.base.imageloader.transform.GlideRoundTransform".getBytes(com.bumptech.glide.load.c.a);
    }

    public c(int r2) {
        this.b = Resources.getSystem().getDisplayMetrics().density * r2;
    }

    private Bitmap d(com.bumptech.glide.load.engine.bitmap_recycle.d r6, Bitmap r7) {
        if (r7 != null) goto L5;
        return null;
    L5:
        Bitmap r8 = r6.d(r7.getWidth(), r7.getHeight(), Bitmap.Config.ARGB_8888);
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
    public void b(@NonNull MessageDigest r2) {
        r2.update(c);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.e
    protected Bitmap c(com.bumptech.glide.load.engine.bitmap_recycle.d r1, Bitmap r2, int r3, int r4) {
        return d(r1, r2);
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object r1) {
        return r1 instanceof c;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return 454470821;
    }
}
