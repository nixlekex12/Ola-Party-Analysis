package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.view.View;
import com.bytedance.sdk.component.utils.uc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FlowLightView extends View {
    private LinearGradient IP;
    private int Jd;
    private PorterDuff.Mode Ju;
    private int[] Mxy;
    private int NB;
    private Bitmap Wyp;
    private final List<pvs> bNS;
    Rect icD;
    private Xfermode kj;
    Rect pvs;
    private Paint qh;
    private int sUS;
    private int so;
    private int vG;
    private int yiw;

    public static class pvs {
        private int icD;
        private final int pvs;

        public pvs(int r1) {
            this.pvs = r1;
        }

        static /* synthetic */ int pvs(pvs r0) {
            return r0.icD;
        }

        public void pvs() {
            this.icD += this.pvs;
        }
    }

    public FlowLightView(Context r1) {
        super(r1);
        this.Ju = PorterDuff.Mode.DST_IN;
        this.bNS = new ArrayList();
        pvs();
    }

    private void pvs() {
        this.vG = uc.Jd(getContext(), "tt_splash_unlock_image_arrow");
        this.Jd = Color.parseColor("#00ffffff");
        this.NB = Color.parseColor("#ffffffff");
        int r0 = Color.parseColor("#00ffffff");
        this.sUS = r0;
        this.yiw = 10;
        this.so = 40;
        this.Mxy = new int[]{this.Jd, this.NB, r0};
        setLayerType(1, null);
        this.qh = new Paint(1);
        this.Wyp = BitmapFactory.decodeResource(getResources(), this.vG);
        this.kj = new PorterDuffXfermode(this.Ju);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r13) {
        super.onDraw(r13);
        r13.drawBitmap(this.Wyp, this.pvs, this.icD, this.qh);
        r13.save();
        Iterator<pvs> r0 = this.bNS.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        pvs r1 = r0.next();
        this.IP = new LinearGradient(pvs.pvs(r1), 0.0f, pvs.pvs(r1) + this.so, this.yiw, this.Mxy, null, Shader.TileMode.CLAMP);
        this.qh.setColor(-1);
        this.qh.setShader(this.IP);
        r13.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.qh);
        this.qh.setShader(null);
        r1.pvs();
        if (pvs.pvs(r1) <= getWidth()) goto L4;
        r0.remove();
        goto L4
    L8:
        this.qh.setXfermode(this.kj);
        r13.drawBitmap(this.Wyp, this.pvs, this.icD, this.qh);
        this.qh.setXfermode(null);
        r13.restore();
        invalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        if (this.Wyp != null) goto L5;
        return;
    L5:
        this.pvs = new Rect(0, 0, this.Wyp.getWidth(), this.Wyp.getHeight());
        this.icD = new Rect(0, 0, getWidth(), getHeight());
    }

    public void pvs(int r3) {
        this.bNS.add(new pvs(r3));
        postInvalidate();
    }
}
