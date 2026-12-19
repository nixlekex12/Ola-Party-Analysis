package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Base64;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3456Lx {
    public static Bitmap A00(Bitmap r8) {
        Matrix r7 = new Matrix();
        r7.setScale(-1.0f, 1.0f);
        r7.postTranslate(r8.getWidth(), 0.0f);
        return Bitmap.createBitmap(r8, 0, 0, r8.getWidth(), r8.getHeight(), r7, true);
    }

    public static Bitmap A01(EnumC3455Lw r2) {
        byte[] r1 = Base64.decode(r2.A00(LD.A02), 0);
        return BitmapFactory.decodeByteArray(r1, 0, r1.length);
    }

    public static Bitmap A02(EnumC3455Lw r2) {
        byte[] r1 = Base64.decode(r2.A00(LD.A02), 0);
        return A00(BitmapFactory.decodeByteArray(r1, 0, r1.length));
    }

    public static Drawable A03(C3780Yn r2, EnumC3455Lw r3) {
        return new BitmapDrawable(r2.getResources(), A01(r3));
    }
}
