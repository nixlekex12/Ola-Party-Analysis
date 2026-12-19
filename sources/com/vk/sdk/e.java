package com.vk.sdk;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    private static Context a;

    @Nullable
    public static Context a() {
        return a;
    }

    public static Bitmap b(Bitmap r8, int r9, int r10) {
        if (r8 == null) goto L8;
        Context r0 = a;
        if (r0 == null) goto L8;
        int r11 = (int) (r0.getResources().getDisplayMetrics().density * r9);
        int r1 = (int) (r8.getWidth() / ((r8.getHeight() * 1.0f) / r11));
        Bitmap r2 = Bitmap.createBitmap(r1, r11, Bitmap.Config.ARGB_8888);
        Canvas r3 = new Canvas(r2);
        Paint r4 = new Paint();
        Rect r5 = new Rect(0, 0, r8.getWidth(), r8.getHeight());
        Rect r6 = new Rect(0, 0, r1, r11);
        RectF r12 = new RectF(r6);
        r4.setAntiAlias(true);
        r3.drawARGB(0, 0, 0, 0);
        r4.setColor(-1);
        float r13 = r10;
        r3.drawRoundRect(r12, r13, r13, r4);
        r4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        r3.drawBitmap(r8, r5, r6, r4);
        return r2;
    L8:
        return r8;
    }

    static void c(Context r0) {
        if (r0 == null) goto L5;
        a = r0.getApplicationContext();
        return;
    }
}
