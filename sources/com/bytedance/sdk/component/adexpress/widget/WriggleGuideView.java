package com.bytedance.sdk.component.adexpress.widget;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.View;
import com.bytedance.sdk.component.utils.uc;

/* JADX INFO: loaded from: classes.dex */
public class WriggleGuideView extends View {
    private Bitmap Jd;
    private pvs Mxy;
    private Paint NB;
    private int icD;
    private int pvs;
    private int sUS;
    private boolean so;
    private Bitmap vG;
    private boolean yiw;

    public interface pvs {
    }

    private Bitmap icD(int r8, int r9) {
        Bitmap r0 = Bitmap.createBitmap(r8, r9, Bitmap.Config.ARGB_8888);
        Canvas r1 = new Canvas(r0);
        Paint r2 = new Paint(1);
        Bitmap r3 = BitmapFactory.decodeResource(getContext().getResources(), uc.Jd(getContext(), "tt_wriggle_union_white"));
        if (r3 == null) goto L5;
        r1.drawBitmap(r3, null, new RectF(0.0f, 0.0f, r8, r9), r2);
    L5:
        return r0;
    }

    private Bitmap pvs(int r7, int r8) {
        Bitmap r0 = Bitmap.createBitmap(r7, r8, Bitmap.Config.ARGB_8888);
        Canvas r1 = new Canvas(r0);
        Bitmap r2 = BitmapFactory.decodeResource(getContext().getResources(), uc.Jd(getContext(), "tt_wriggle_union"));
        if (r2 == null) goto L5;
        r1.drawBitmap(r2, null, new RectF(0.0f, 0.0f, r7, r8), this.NB);
    L5:
        return r0;
    }

    private Bitmap vG(int r5, int r6) {
        Bitmap r7 = Bitmap.createBitmap(r5, r6, Bitmap.Config.ARGB_8888);
        Canvas r0 = new Canvas(r7);
        Paint r1 = new Paint(1);
        r1.setColor(-1);
        r0.drawCircle(r5 / 2, 10.0f, this.sUS, r1);
        return r7;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.Mxy == null) goto L6;
        this.Mxy = null;
        return;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r12) {
        super.onDraw(r12);
        if (this.yiw == false) goto L5;
        this.pvs = getWidth();
        int r0 = getHeight();
        this.icD = r0;
        this.vG = pvs(this.pvs, r0);
        this.Jd = icD(this.pvs, this.icD);
        this.yiw = false;
    L5:
        Bitmap r1 = this.vG;
        if (r1 == null) goto L8;
        r12.drawBitmap(r1, 0.0f, 0.0f, this.NB);
    L8:
        int r2 = r12.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        Bitmap r3 = this.Jd;
        if (r3 == null) goto L11;
        r12.drawBitmap(r3, 0.0f, 0.0f, this.NB);
    L11:
        this.NB.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        r12.drawBitmap(vG(this.pvs, this.icD), 0.0f, 0.0f, this.NB);
        this.NB.setXfermode(null);
        r12.restoreToCount(r2);
        if (this.so == false) goto L17;
        this.sUS += 5;
        invalidate();
        if (this.sUS < this.pvs) goto L18;
        this.so = false;
        return;
    L18:
        return;
    }
}
