package com.bytedance.sdk.component.adexpress.Jd;

import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.Mxy;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class NB {
    private static void Jd(ImageView r8, byte[] r9, int r10, int r11) {
        Bitmap r12 = new com.bytedance.sdk.component.NB.vG.icD.pvs(r10, r11, r8.getScaleType(), Bitmap.Config.ARGB_4444, r10, r11).pvs(r9);
        if (r12 == null) goto L6;
        r8.setImageBitmap(r12);
        return;
    }

    private static void icD(ImageView r0, byte[] r1, int r2, int r3) {
        Jd(r0, r1, r2, r3);
    }

    public static void pvs(ImageView r2, byte[] r3, int r4, int r5) {
        if (TextUtils.equals("png", Mxy.pvs(Arrays.copyOfRange(r3, 0, Mxy.pvs()))) == false) goto L6;
        icD(r2, r3, r4, r5);
        return;
    L6:
        vG(r2, r3, r4, r5);
    }

    private static void vG(ImageView r3, byte[] r4, int r5, int r6) {
        ByteBuffer r0 = ByteBuffer.wrap(r4);
        if (Build.VERSION.SDK_INT >= 28) goto L10;
        Jd(r3, r4, r5, r6);
        return;
    L10:
        r3.setImageDrawable(b.a(a.a(r0)));     // Catch: IOException -> L9
        return;
    }
}
