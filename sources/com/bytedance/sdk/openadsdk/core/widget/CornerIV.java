package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.NinePatchDrawable;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class CornerIV extends PAGImageView {
    private int icD;
    private int pvs;

    public CornerIV(Context r1) {
        super(r1);
        this.icD = 0;
    }

    private Paint getPaint() {
        Paint r0 = new Paint();
        r0.setAntiAlias(true);
        r0.setFilterBitmap(true);
        r0.setDither(true);
        return r0;
    }

    private int getRadius() {
        if (this.pvs != 0) goto L6;
        this.pvs = getWidth();
    L6:
        if (this.icD != 0) goto L8;
        this.icD = getHeight();
    L8:
        int r0 = this.pvs;
        int r1 = this.icD;
        if (r0 < r1) goto L13;
        r0 = r1;
    L13:
        return r0 / 2;
    }

    private boolean icD() {
        if (getDrawable().getClass() != NinePatchDrawable.class) goto L5;
        return true;
    L5:
        if ((getDrawable() instanceof BitmapDrawable) == true) goto L7;
        return false;
    L7:
        if (((BitmapDrawable) getDrawable()).getBitmap() == null) goto L14;
        return false;
    L14:
        return true;
    }

    private Bitmap pvs(Bitmap r7, int r8) {
        int r9 = r8 * 2;
        int r0 = r7.getWidth();
        int r1 = r7.getHeight();
        if (r1 <= r0) goto L5;
        Bitmap r2 = Bitmap.createBitmap(r7, 0, (r1 - r0) / 2, r0, r0);
    L8:
        if (r2 == null) goto L12;
        r7 = r2;
    L12:
        if (r7.getWidth() == r9) goto L14;
    L15:
        r7 = Bitmap.createScaledBitmap(r7, r9, r9, true);
    L16:
        Bitmap r10 = Bitmap.createBitmap(r7.getWidth(), r7.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas r3 = new Canvas(r10);
        Paint r4 = getPaint();
        Rect r5 = new Rect(0, 0, r7.getWidth(), r7.getHeight());
        r3.drawARGB(0, 0, 0, 0);
        r3.drawCircle(r7.getWidth() / 2, r7.getHeight() / 2, r7.getWidth() / 2, r4);
        r4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        r3.drawBitmap(r7, r5, r5, r4);
        return r10;
    L14:
        if (r7.getHeight() == r9) goto L16;
    L5:
        if (r1 >= r0) goto L7;
        r2 = Bitmap.createBitmap(r7, (r0 - r1) / 2, 0, r1, r1);
        goto L8
    L7:
        r2 = null;
        goto L8
    }

    private boolean pvs() {
        if (getDrawable() != null) goto L5;
        return true;
    L5:
        if (getWidth() != 0) goto L7;
        return true;
    L7:
        if (getHeight() == 0) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r6) {
        if (pvs() == false) goto L5;
        return;
    L5:
        measure(0, 0);
        if (icD() == false) goto L24;
        return;
    L24:
        Bitmap r1 = ((BitmapDrawable) getDrawable()).getBitmap().copy(Bitmap.Config.ARGB_8888, true);     // Catch: Throwable -> L11
    L12:
        if (r1 != null) goto L15;
        super.onDraw(r6);
        return;
    L15:
        int r2 = getRadius();
        Bitmap r3 = pvs(r1, r2);     // Catch: Throwable -> L18
    L19:
        if (r3 != null) goto L22;
        super.onDraw(r6);
        return;
    L22:
        r6.drawBitmap(r3, (this.pvs / 2) - r2, (this.icD / 2) - r2, null);
        return;
    L18:
        r3 = null;
    L11:
        r1 = null;
        goto L12
    }
}
