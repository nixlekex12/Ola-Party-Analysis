package com.bytedance.sdk.openadsdk.core.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.mnm;

/* JADX INFO: loaded from: classes2.dex */
public class vG extends Drawable {

    @Nullable
    private final float[] Jd;
    private final int Mxy;

    @Nullable
    private final LinearGradient NB;

    @Nullable
    private RectF Wyp;

    @ColorInt
    private final int icD;

    @ColorInt
    private final int pvs;

    @Nullable
    private Paint qh;
    private final int sUS;
    private final int so;

    @Nullable
    private final int[] vG;
    private final int yiw;

    public static class pvs {

        @Nullable
        private float[] Jd;
        private int Mxy;
        private LinearGradient NB;

        @ColorInt
        private int icD;

        @ColorInt
        private int pvs;
        private int sUS;
        private int so;
        private int[] vG;
        private int yiw;

        public pvs() {
            this.pvs = uc.Mxy(mnm.pvs(), "tt_ssxinmian8");
            this.icD = uc.Mxy(mnm.pvs(), "tt_ssxinxian3");
            this.sUS = 10;
            this.yiw = 16;
            this.so = 0;
            this.Mxy = 0;
        }

        public pvs Jd(int r1) {
            this.so = r1;
            return this;
        }

        public pvs NB(int r1) {
            this.Mxy = r1;
            return this;
        }

        public pvs icD(@ColorInt int r1) {
            this.icD = r1;
            return this;
        }

        public pvs pvs(@ColorInt int r1) {
            this.pvs = r1;
            return this;
        }

        public pvs pvs(@Nullable int[] r1) {
            this.vG = r1;
            return this;
        }

        public vG pvs() {
            return new vG(this.pvs, this.vG, this.Jd, this.icD, this.NB, this.sUS, this.yiw, this.so, this.Mxy);
        }

        public pvs vG(int r1) {
            this.sUS = r1;
            return this;
        }
    }

    public vG(@ColorInt int r1, @Nullable int[] r2, @Nullable float[] r3, @ColorInt int r4, @Nullable LinearGradient r5, int r6, int r7, int r8, int r9) {
        this.pvs = r1;
        this.vG = r2;
        this.Jd = r3;
        this.icD = r4;
        this.NB = r5;
        this.sUS = r6;
        this.yiw = r7;
        this.so = r8;
        this.Mxy = r9;
    }

    private void pvs() {
        Paint r0 = new Paint();
        this.qh = r0;
        boolean r1 = true;
        r0.setAntiAlias(true);
        this.qh.setShadowLayer(this.yiw, this.so, this.Mxy, this.icD);
        if (this.Wyp == null) goto L25;
        int[] r2 = this.vG;
        if (r2 == null) goto L25;
        if (r2.length <= 1) goto L25;
        float[] r3 = this.Jd;
        if (r3 != null) goto L11;
    L15:
        r1 = false;
    L16:
        Paint r4 = this.qh;
        LinearGradient r5 = this.NB;
        if (r5 != null) goto L23;
        RectF r6 = this.Wyp;
        float r7 = r6.left;
        float r8 = r6.right;
        int[] r9 = this.vG;
        if (r1 == false) goto L21;
        float[] r10 = this.Jd;
    L22:
        r5 = new LinearGradient(r7, 0.0f, r8, 0.0f, r9, r10, Shader.TileMode.CLAMP);
        goto L23
    L21:
        r10 = null;
    L23:
        r4.setShader(r5);
        return;
    L11:
        if (r3.length <= 0) goto L15;
        if (r3.length != r2.length) goto L15;
    L25:
        this.qh.setColor(this.pvs);
    }

    public static void pvs(View r2, pvs r3) {
        if (r2 == null) goto L7;
        if (r3 == null) goto L8;
        r2.setLayerType(1, null);
        r2.setBackground(r3.pvs());
        return;
    L8:
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r9) {
        if (this.Wyp != null) goto L6;
        Rect r0 = getBounds();
        int r2 = r0.left;
        int r3 = this.yiw;
        int r4 = this.so;
        int r5 = r0.top + r3;
        int r6 = this.Mxy;
        this.Wyp = new RectF((r2 + r3) - r4, r5 - r6, (r0.right - r3) - r4, (r0.bottom - r3) - r6);
    L6:
        if (this.qh != null) goto L8;
        pvs();
    L8:
        RectF r1 = this.Wyp;
        int r7 = this.sUS;
        r9.drawRoundRect(r1, r7, r7, this.qh);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r2) {
        Paint r0 = this.qh;
        if (r0 == null) goto L6;
        r0.setAlpha(r2);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter r2) {
        Paint r0 = this.qh;
        if (r0 == null) goto L6;
        r0.setColorFilter(r2);
        return;
    }
}
