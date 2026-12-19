package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;

/* JADX INFO: loaded from: classes.dex */
public class DynamicVideoView extends DynamicBaseWidgetImp implements com.bytedance.sdk.component.adexpress.dynamic.NB {
    FrameLayout icD;
    TextView pvs;
    boolean uc;

    public DynamicVideoView(Context r3, DynamicRootView r4, so r5) {
        super(r3, r4, r5);
        View r6 = new View(r3);
        this.bNS = r6;
        r6.setTag(Integer.valueOf(getClickArea()));
        this.pvs = new TextView(r3);
        this.icD = new FrameLayout(r3);
        FrameLayout.LayoutParams r7 = new FrameLayout.LayoutParams((int) yiw.pvs(r3, 40.0f), (int) yiw.pvs(r3, 15.0f));
        r7.gravity = 8388693;
        r7.rightMargin = 20;
        r7.bottomMargin = 20;
        this.pvs.setLayoutParams(r7);
        GradientDrawable r8 = new GradientDrawable();
        r8.setShape(0);
        r8.setCornerRadius(25.0f);
        r8.setColor(Color.parseColor("#57000000"));
        this.pvs.setBackground(r8);
        this.pvs.setTextSize(10.0f);
        this.pvs.setGravity(17);
        this.pvs.setTextColor(-1);
        this.pvs.setVisibility(8);
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L5;
        addView(this.icD, new FrameLayout.LayoutParams(-1, -1));
    L5:
        addView(this.pvs);
        addView(this.bNS, getWidgetLayoutParams());
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == true) goto L8;
        addView(this.icD, getWidgetLayoutParams());
    L8:
        r4.vG = this.icD;
        r4.setVideoListener(this);
    }

    private void vG(View r4) {
        if (r4 != this.pvs) goto L6;
        return;
    L6:
        if (r4 != this.zM) goto L19;
        return;
    L19:
        if (((Integer) r4.getTag(com.bytedance.sdk.component.adexpress.dynamic.pvs.sUS)).intValue() != 1) goto L13;
        return;
    L13:
        int r0 = 0;
        r4.setVisibility(0);
        if ((r4 instanceof ViewGroup) == false) goto L18;
    L15:
        ViewGroup r1 = (ViewGroup) r4;
        if (r0 >= r1.getChildCount()) goto L22;
        vG(r1.getChildAt(r0));
        r0 = r0 + 1;
        goto L15
    L22:
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Jd
    public boolean Mxy() {
        super.Mxy();
        so r0 = this.Ju;
        double r4 = 0.0d;
        double r2 = 0.0d;
    L3:
        if (r0 == null) goto L15;
        double r3 = r2 + ((double) r0.sUS());
        double r5 = r4 + ((double) r0.yiw());
        r2 = r3 - ((double) r0.Jd());
        r4 = r5 - ((double) r0.NB());
        r0 = r0.kj();
        goto L3
    L15:
        float r1 = (float) r2;     // Catch: Exception -> L14
        int r6 = (int) yiw.pvs(getContext(), r1);     // Catch: Exception -> L14
        int r7 = (int) yiw.pvs(getContext(), r1 + this.NB);     // Catch: Exception -> L14
        if (com.bytedance.sdk.component.adexpress.Jd.icD.pvs(getContext()) == false) goto L9;
        int r8 = ((DynamicRoot) this.IP.getChildAt(0)).getDynamicWidth();     // Catch: Exception -> L14
        int r9 = r8 - r7;     // Catch: Exception -> L14
        r7 = r8 - r6;     // Catch: Exception -> L14
        r6 = r9;
    L9:
        if ("open_ad".equals(this.IP.getRenderRequest().Jd()) == true) goto L11;
        float r10 = (float) r4;     // Catch: Exception -> L14
        ((DynamicRoot) this.IP.getChildAt(0)).pvs.pvs(r6, (int) yiw.pvs(getContext(), r10), r7, (int) yiw.pvs(getContext(), r10 + this.sUS));     // Catch: Exception -> L14
        goto L12
    L11:
        this.IP.vG = this.icD;     // Catch: Exception -> L14
    L12:
        this.IP.pvs(r2, r4, this.NB, this.sUS, this.kj.bNS());
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    public boolean NB() {
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.NB
    public void pvs() {
        this.pvs.setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.NB
    public void setTimeUpdate(int r6) {
        int r1 = 0;
        if (this.Ju.Wyp().NB().VVr() == false) goto L17;
        if (r6 <= 0) goto L17;
        if (this.uc == true) goto L17;
        if (r6 < 60) goto L10;
        StringBuilder r4 = new StringBuilder();
        r4.append("");
        r4.append("0");
        r4.append(r6 / 60);
    L11:
        String r0 = r4.toString() + ":";
        int r7 = r6 % 60;
        if (r7 <= 9) goto L14;
        String r8 = r0 + r7;
    L15:
        this.pvs.setText(r8);
        this.pvs.setVisibility(0);
        return;
    L14:
        r8 = r0 + "0" + r7;
        goto L15
    L10:
        r4 = new StringBuilder();
        r4.append("");
        r4.append("00");
    L17:
        this.uc = true;
    L19:
        if (r1 >= getChildCount()) goto L21;
        vG(getChildAt(r1));
        r1 = r1 + 1;
        goto L19
    L21:
        this.pvs.setVisibility(8);
    }
}
