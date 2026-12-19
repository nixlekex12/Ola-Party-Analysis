package com.bytedance.sdk.component.NB.vG.icD;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    public static final Bitmap.Config icD = null;
    public static final ImageView.ScaleType pvs = null;
    private int Jd;
    private final int Mxy;
    private int NB;
    private final int Wyp;
    private final int sUS;
    private final ImageView.ScaleType so;
    private final Bitmap.Config vG;
    private final int yiw;

    static {
        pvs = ImageView.ScaleType.CENTER_INSIDE;
        icD = Bitmap.Config.ARGB_4444;
    }

    public pvs(int r2, int r3, ImageView.ScaleType r4, Bitmap.Config r5, int r6, int r7) {
        this.Mxy = 3840;
        this.Wyp = 104857600;
        this.vG = r5;
        this.Jd = r2;
        this.NB = r3;
        this.so = r4;
        this.sUS = r6;
        this.yiw = r7;
        pvs(r2, r3);
    }

    static int pvs(int r4, int r5, int r6, int r7, int r8, int r9) {
        double r10 = Math.min(((double) r4) / ((double) r6), ((double) r5) / ((double) r7));
        if (r8 <= 0) goto L6;
        if (r9 <= 0) goto L6;
        r10 = Math.max(r10, Math.min(((double) Math.max(r4, r5)) / ((double) Math.max(r8, r9)), ((double) Math.min(r4, r5)) / ((double) Math.min(r8, r9))));
    L6:
        float r11 = 1.0f;
    L7:
        float r12 = 2.0f * r11;
        if (r12 > r10) goto L11;
        r11 = r12;
        goto L7
    L11:
        return (int) r11;
    }

    private static int pvs(int r4, int r5, int r6, int r7, ImageView.ScaleType r8) {
        if (r4 != 0) goto L6;
        if (r5 != 0) goto L6;
        return r6;
    L6:
        if (r8 != ImageView.ScaleType.FIT_XY) goto L10;
        if (r4 != 0) goto L9;
        return r6;
    L9:
        return r4;
    L10:
        if (r4 == 0) goto L12;
        if (r5 != 0) goto L15;
        return r4;
    L15:
        double r0 = ((double) r7) / ((double) r6);
        if (r8 != ImageView.ScaleType.CENTER_CROP) goto L21;
        double r2 = r5;
        if ((((double) r4) * r0) < r2) goto L20;
        return r4;
    L20:
        return (int) (r2 / r0);
    L21:
        double r3 = r5;
        if ((((double) r4) * r0) > r3) goto L24;
        return r4;
    L24:
        return (int) (r3 / r0);
    L12:
        return (int) (r6 * (((double) r5) / ((double) r7)));
    }

    private void pvs(int r2, int r3) {
        if (r2 <= 3840) goto L10;
        if (r3 <= 3840) goto L10;
        if (r2 <= r3) goto L8;
        this.Jd = 3840;
        this.NB = (r3 * 3840) / r2;
        return;
    L8:
        this.Jd = (r2 * 3840) / r3;
        this.NB = 3840;
        return;
    L10:
        if (r2 <= 3840) goto L13;
        this.Jd = 3840;
        this.NB = (r3 * 3840) / r2;
        return;
    L13:
        if (r3 <= 3840) goto L16;
        this.Jd = (r2 * 3840) / r3;
        this.NB = 3840;
        return;
    }

    public Bitmap pvs(byte[] r12) {
        BitmapFactory.Options r0 = new BitmapFactory.Options();
        if (this.Jd == 0) goto L5;
    L7:
        r0.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(r12, 0, r12.length, r0);
        int r4 = r0.outWidth;
        int r5 = r0.outHeight;
        int r1 = pvs(this.Jd, this.NB, r4, r5, this.so);
        int r10 = pvs(this.NB, this.Jd, r5, r4, this.so);
        r0.inJustDecodeBounds = false;
        r0.inSampleSize = pvs(r4, r5, r1, r10, this.sUS, this.yiw);
        Bitmap r13 = BitmapFactory.decodeByteArray(r12, 0, r12.length, r0);
        if (r13 != null) goto L10;
    L17:
        if (r13 != null) goto L19;
    L27:
        return r13;
    L19:
        if (r13.getByteCount() <= 104857600) goto L27;
        int r2 = r13.getWidth() / 2;
        int r3 = r13.getHeight() / 2;
        if (r2 <= 0) goto L27;
        if (r3 <= 0) goto L27;
        Bitmap r6 = Bitmap.createScaledBitmap(r13, r2, r3, true);
        if (r6 == r13) goto L26;
        r13.recycle();
    L26:
        return r6;
    L10:
        if (r13.getWidth() <= r1) goto L12;
    L13:
        Bitmap r7 = Bitmap.createScaledBitmap(r13, r1, r10, true);
        if (r7 == r13) goto L16;
        r13.recycle();
    L16:
        r13 = r7;
        goto L17
    L12:
        if (r13.getHeight() <= r10) goto L17;
    L5:
        if (this.NB != 0) goto L7;
        r0.inPreferredConfig = this.vG;
        r13 = BitmapFactory.decodeByteArray(r12, 0, r12.length, r0);
        goto L17
    }
}
