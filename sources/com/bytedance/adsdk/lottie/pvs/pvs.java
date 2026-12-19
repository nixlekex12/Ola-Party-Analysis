package com.bytedance.adsdk.lottie.pvs;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import com.bytedance.adsdk.lottie.sUS.NB;

/* JADX INFO: loaded from: classes.dex */
public class pvs extends Paint {
    public pvs() {
    }

    public pvs(int r1) {
        super(r1);
    }

    public pvs(int r1, PorterDuff.Mode r2) {
        super(r1);
        setXfermode(new PorterDuffXfermode(r2));
    }

    public pvs(PorterDuff.Mode r2) {
        setXfermode(new PorterDuffXfermode(r2));
    }

    @Override // android.graphics.Paint
    public void setAlpha(int r5) {
        if (Build.VERSION.SDK_INT >= 29) goto L6;
        int r0 = getColor();
        setColor((NB.pvs(r5, 0, 255) << 24) | (r0 & 16777215));
        return;
    L6:
        super.setAlpha(NB.pvs(r5, 0, 255));
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList r1) {
    }
}
