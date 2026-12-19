package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicImageView;
import com.bytedance.sdk.component.adexpress.dynamic.vG.yiw;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private int Jd;
    private int NB;
    Path icD;
    Paint pvs;
    private int sUS;
    Path vG;

    public pvs() {
        this.icD = new Path();
        this.vG = new Path();
        Paint r0 = new Paint();
        this.pvs = r0;
        r0.setAntiAlias(true);
    }

    public void pvs(Canvas r23, IAnimation r24, View r25) {
        if (r24.getRippleValue() == 0.0f) goto L19;
        if (com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG() == null) goto L17;
        float[] r1 = null;
        String r3 = (String) r25.getTag(2097610712);     // Catch: Exception -> L11
        r1 = yiw.icD(r3);     // Catch: Exception -> L10
    L13:
        if (r3.startsWith("#") == false) goto L15;
        this.pvs.setColor(Color.parseColor(r3));
        this.pvs.setAlpha(90);
        goto L17
    L15:
        if (r1 == null) goto L17;
        this.pvs.setColor(com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(r1[3] * (1.0f - r24.getRippleValue()), r1[0] / 256.0f, r1[1] / 256.0f, r1[2] / 256.0f));
    L11:
        r3 = "";
    L17:
        ((ViewGroup) r25.getParent()).setClipChildren(true);
        int r2 = this.Jd;
        int r4 = this.NB;
        r23.drawCircle(r2, r4, (Math.min(r2, r4) * 2) * r24.getRippleValue(), this.pvs);
    L19:
        if (r24.getShineValue() == 0.0f) goto L36;
        if (r25.getParent() == null) goto L24;
        ((ViewGroup) r25.getParent()).setClipChildren(true);
    L24:
        if (r25.getParent().getParent() == null) goto L26;
        ((ViewGroup) r25.getParent().getParent()).setClipChildren(true);
    L26:
        this.icD.reset();
        int r5 = ((Integer) r25.getTag(2097610711)).intValue();     // Catch: Exception -> L29
    L30:
        if (r5 < 0) goto L36;
        int r6 = ((int) ((((this.Jd * 4) + (r5 * 2)) + (this.NB * 2)) * r24.getShineValue())) - ((this.NB * 2) + r5);
        float r7 = r6;
        int r8 = this.NB;
        this.pvs.setShader(new LinearGradient(r7, 0.0f, ((r5 + r8) / 2) + r6, r8 / 2, new int[]{Color.parseColor("#20ffffff"), Color.parseColor("#60ffffff"), Color.parseColor("#65ffffff")}, null, Shader.TileMode.MIRROR));
        this.pvs.setStrokeWidth(this.Jd * 2);
        Path r9 = this.vG;
        if (r9 == null) goto L34;
        r23.clipPath(r9, Region.Op.INTERSECT);
    L34:
        int r10 = r6 + r5;
        int r11 = this.NB;
        r23.drawLine(r7, 0.0f, r10 + r11, r11, this.pvs);
    L29:
        r5 = 0;
    L36:
        if (r24.getMarqueeValue() != 0.0f) goto L50;
        return;
    L50:
        int r12 = ((Integer) r25.getTag(2097610709)).intValue();     // Catch: Exception -> L40
    L41:
        if (r12 < 0) goto L53;
        this.icD.reset();
        this.icD.moveTo(0.0f, 0.0f);
        this.icD.lineTo(this.Jd * 2, 0.0f);
        this.icD.lineTo(this.Jd * 2, this.NB * 2);
        this.icD.lineTo(0.0f, this.NB * 2);
        this.icD.lineTo(0.0f, 0.0f);
        this.pvs.setShader(new LinearGradient(0.0f, 0.0f, this.Jd * 2, this.NB * 2, new int[]{(int) (r24.getMarqueeValue() * (-65536.0f)), (int) ((1.0f - r24.getMarqueeValue()) * (-65536.0f))}, null, Shader.TileMode.CLAMP));
        this.pvs.setColor(-65536);
        this.pvs.setStyle(Paint.Style.STROKE);
        this.pvs.setStrokeWidth(r12);
        r23.drawPath(this.icD, this.pvs);
        return;
    L53:
        return;
    L40:
        r12 = 0;
        goto L41
    }

    public void pvs(View r5, float r6) {
        ViewGroup.LayoutParams r0 = r5.getLayoutParams();
        int r1 = this.sUS;
        int r7 = (int) (r1 * r6);
        r0.width = r7;
        r5.setTranslationX((r1 - r7) / 2);
        if ((r5 instanceof DynamicImageView) == false) goto L8;
        int r8 = 0;
    L5:
        ViewGroup r2 = (ViewGroup) r5;
        if (r8 >= r2.getChildCount()) goto L8;
        r2.getChildAt(r8).setTranslationX((-(this.sUS - r0.width)) / 2);
        r8 = r8 + 1;
    L8:
        r5.setLayoutParams(r0);
    }

    public void pvs(View r6, int r7, int r8) {
        this.Jd = r7 / 2;
        this.NB = r8 / 2;
        if (this.sUS != 0) goto L23;
        if (r6.getLayoutParams().width <= 0) goto L23;
        this.sUS = r6.getLayoutParams().width;
    L23:
        String r0 = (String) r6.getTag(2097610710);     // Catch: Exception -> L12
        this.vG.addRoundRect(new RectF(0.0f, 0.0f, r7, r8), r8 / 2, r8 / 2, Path.Direction.CW);     // Catch: Exception -> L11
    L14:
        if ("right".equals(r0) == false) goto L20;
        int r9 = this.Jd * 2;
    L16:
        r6.setPivotX(r9);
    L17:
        r6.setPivotY(this.NB);
        return;
    L20:
        if ("left".equals(r0) == false) goto L22;
        r6.setPivotX(0.0f);
        goto L17
    L22:
        r9 = this.Jd;
    L12:
        r0 = "";
        goto L14
    }
}
