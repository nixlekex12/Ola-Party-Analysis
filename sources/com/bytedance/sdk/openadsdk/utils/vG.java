package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class vG {

    private static class pvs implements View.OnLayoutChangeListener {
        private int icD;
        private final Drawable pvs;
        private int vG;

        public pvs(Drawable r1) {
            this.pvs = r1;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            int r10 = r4 - r2;
            int r11 = r5 - r3;
            if (r10 == this.icD) goto L5;
        L7:
            this.icD = r10;
            this.vG = r11;
            this.pvs.setBounds(0, 0, r10, r11);
            return;
        L5:
            if (r11 != this.vG) goto L7;
        }
    }

    @Nullable
    private static Drawable pvs(Resources r4, com.bytedance.sdk.openadsdk.core.model.cR r5) {
        String r6 = r5.BHd();     // Catch: Throwable -> L8
        if (TextUtils.isEmpty(r6) == false) goto L6;
        return null;
    L6:
        byte[] r7 = Base64.decode(r6, 0);     // Catch: Throwable -> L8
        BitmapDrawable r2 = new BitmapDrawable(r4, BitmapFactory.decodeByteArray(r7, 0, r7.length));     // Catch: Throwable -> L8
        Shader.TileMode r8 = Shader.TileMode.REPEAT;     // Catch: Throwable -> L8
        r2.setTileModeXY(r8, r8);     // Catch: Throwable -> L8
        r2.setTargetDensity(r4.getDisplayMetrics());     // Catch: Throwable -> L8
        return r2;
    L8:
        return null;
    }

    public static void pvs(Activity r3, com.bytedance.sdk.openadsdk.core.model.cR r4) {
        if (r3 == null) goto L23;
        if (r4 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r4.BHd()) == true) goto L25;
        View r0 = r3.getWindow().getDecorView();     // Catch: Throwable -> L19
        int r1 = kj.ekB;     // Catch: Throwable -> L19
        if (r0.getTag(r1) == null) goto L10;
        return;
    L10:
        r3.getWindow().getDecorView().setTag(r1, Integer.valueOf(r1));     // Catch: Throwable -> L19
        Drawable r5 = pvs(r3.getResources(), r4);     // Catch: Throwable -> L19
        if (r5 != null) goto L14;
        return;
    L14:
        if (Build.VERSION.SDK_INT < 23) goto L17;
        a.a(r3.getWindow().getDecorView(), r5);     // Catch: Throwable -> L19
        return;
    L17:
        r3.getWindow().getDecorView().getOverlay().add(r5);     // Catch: Throwable -> L19
        r3.getWindow().getDecorView().addOnLayoutChangeListener(new pvs(r5));     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("add overlay fail", th.getMessage());
        return;
    L25:
        return;
    }

    public static void pvs(ViewGroup r2, com.bytedance.sdk.openadsdk.core.model.cR r3) {
        if (r2 == null) goto L23;
        if (r3 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3.BHd()) == true) goto L25;
        int r0 = kj.ekB;     // Catch: Throwable -> L19
        if (r2.getTag(r0) == null) goto L10;
        return;
    L10:
        r2.setTag(r0, Integer.valueOf(r0));     // Catch: Throwable -> L19
        Drawable r4 = pvs(r2.getResources(), r3);     // Catch: Throwable -> L19
        if (r4 != null) goto L14;
        return;
    L14:
        if (Build.VERSION.SDK_INT < 23) goto L17;
        b.a(r2, r4);     // Catch: Throwable -> L19
        return;
    L17:
        r2.getOverlay().add(r4);     // Catch: Throwable -> L19
        r2.addOnLayoutChangeListener(new pvs(r4));     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("add overlay fail", th.getMessage());
        return;
    L25:
        return;
    }
}
