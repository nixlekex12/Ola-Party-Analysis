package com.bytedance.adsdk.lottie.icD;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.bytedance.adsdk.lottie.Jd;
import com.bytedance.adsdk.lottie.Mxy;
import com.bytedance.adsdk.lottie.sUS.sUS;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    private static final Object pvs = null;
    private Jd Jd;
    private final Map<String, Mxy> NB;
    private final Context icD;
    private final String vG;

    static {
        pvs = new Object();
    }

    public icD(Drawable.Callback r3, String r4, Jd r5, Map<String, Mxy> r6) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
    L7:
        this.vG = r4;
        this.NB = r6;
        pvs(r5);
        if ((r3 instanceof View) == true) goto L12;
        Context r7 = null;
    L10:
        this.icD = r7;
        return;
    L12:
        r7 = ((View) r3).getContext().getApplicationContext();
        goto L10
    L5:
        if (r4.charAt(r4.length() - 1) == '/') goto L7;
        r4 = r4 + '/';
        goto L7
    }

    private Bitmap icD(String r3, Bitmap r4) {
        Object r0 = pvs;
        monitor-enter(r0);
        this.NB.get(r3).pvs(r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public Bitmap pvs(String r8) {
        Mxy r0 = this.NB.get(r8);
        if (r0 != null) goto L5;
        return null;
    L5:
        Bitmap r2 = r0.sUS();
        if (r2 == null) goto L8;
        return r2;
    L8:
        Jd r3 = this.Jd;
        if (r3 != null) goto L11;
        Context r4 = this.icD;
        if (r4 != null) goto L15;
        return null;
    L15:
        String r5 = r0.Jd();
        BitmapFactory.Options r6 = new BitmapFactory.Options();
        r6.inScaled = true;
        r6.inDensity = 160;
        if (r5.startsWith("data:") == true) goto L18;
    L36:
    L35:
        return null;
    L26:
        if (TextUtils.isEmpty(this.vG) == true) goto L34;
        Bitmap r7 = BitmapFactory.decodeStream(r4.getAssets().open(this.vG + r5), null, r6);     // Catch: IllegalArgumentException -> L32
        if (r7 != null) goto L31;
        return null;
    L31:
        Bitmap r1 = sUS.pvs(r7, r0.pvs(), r0.icD());
    L23:
        return icD(r8, r1);
    L32:
        return null;
    L34:
        throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");     // Catch: IOException -> L35
    L18:
        if (r5.indexOf("base64,") <= 0) goto L36;
        byte[] r9 = Base64.decode(r5.substring(r5.indexOf(44) + 1), 0);     // Catch: IllegalArgumentException -> L24
        r1 = BitmapFactory.decodeByteArray(r9, 0, r9.length, r6);
    L24:
        return null;
    L11:
        return r3.pvs(r0);
    }

    public Bitmap pvs(String r2, Bitmap r3) {
        if (r3 != null) goto L5;
        Mxy r4 = this.NB.get(r2);
        Bitmap r5 = r4.sUS();
        r4.pvs(null);
        return r5;
    L5:
        Bitmap r0 = this.NB.get(r2).sUS();
        icD(r2, r3);
        return r0;
    }

    public void pvs(Jd r1) {
        this.Jd = r1;
    }

    public boolean pvs(Context r2) {
        if (r2 != null) goto L6;
        if (this.icD != null) goto L6;
        return true;
    L6:
        if (this.icD.equals(r2) == true) goto L11;
        return false;
    L11:
        return true;
    }
}
