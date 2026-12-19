package com.bytedance.sdk.openadsdk.utils;

import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public class Ju {

    public interface pvs {
        void pvs();

        void pvs(com.bytedance.sdk.openadsdk.qh.pvs.icD r1);
    }

    public static Drawable pvs(byte[] r1, int r2) {
        if (r1 == null) goto L12;
        if (r1.length <= 0) goto L12;
        return new BitmapDrawable(BitmapFactory.decodeByteArray(r1, 0, r1.length));
    L10:
        return new ColorDrawable(0);
    L12:
        return new ColorDrawable(0);
    }

    public static void pvs(com.bytedance.sdk.openadsdk.qh.pvs r6, int r7, int r8, pvs r9, String r10) {
        pvs(r6, r7, r8, r9, r10, 0);
    }

    public static void pvs(com.bytedance.sdk.openadsdk.qh.pvs r10, int r11, int r12, final pvs r13, String r14, int r15) {
        com.bytedance.sdk.component.utils.Ju.pvs("splashLoadAd", " getImageBytes url ".concat(String.valueOf(r10)));
        com.bytedance.sdk.openadsdk.qh.vG.pvs().vG().pvs(r10, new AnonymousClass1(r13), r11, r12, ImageView.ScaleType.CENTER_INSIDE, r14, r15, null);
    }
}
