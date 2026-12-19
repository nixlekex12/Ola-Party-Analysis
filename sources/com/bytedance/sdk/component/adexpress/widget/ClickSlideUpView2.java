package com.bytedance.sdk.component.adexpress.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.vG.pvs;

/* JADX INFO: loaded from: classes.dex */
public class ClickSlideUpView2 extends SlideUpView {
    private ImageView Jd;
    private int NB;
    private ImageView icD;
    private TextView pvs;
    private AnimatorSet sUS;
    private ImageView vG;

    public ClickSlideUpView2(Context r2) {
        super(r2);
        this.sUS = new AnimatorSet();
        icD(r2);
    }

    private void Jd() {
        ObjectAnimator r0 = ObjectAnimator.ofInt(this, "alphaColor", new int[]{0, 60});
        r0.setInterpolator(new LinearInterpolator());
        r0.setDuration(2000);
        r0.setRepeatCount(-1);
        r0.start();
    }

    private void icD(Context r1) {
        addView(pvs.icD(r1));
        this.icD = (ImageView) findViewById(2097610751);
        this.vG = (ImageView) findViewById(2097610750);
        this.Jd = (ImageView) findViewById(2097610749);
        this.pvs = (TextView) findViewById(2097610748);
    }

    public float getAlphaColor() {
        return this.NB;
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.SlideUpView
    public void icD() {
        this.sUS.cancel();
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.SlideUpView
    public void pvs() {
        Jd();
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.SlideUpView
    protected void pvs(Context r1) {
    }

    public void setAlphaColor(int r5) {
        if (r5 >= 0) goto L4;
        return;
    L4:
        if (r5 > 60) goto L8;
        int r1 = r5 + 195;
        this.Jd.setColorFilter(Color.rgb(r1, r1, r1), PorterDuff.Mode.SRC_IN);
        int r2 = ((r5 + 20) % 60) + 195;
        this.vG.setColorFilter(Color.rgb(r2, r2, r2), PorterDuff.Mode.SRC_IN);
        int r6 = ((r5 + 40) % 60) + 195;
        this.icD.setColorFilter(Color.rgb(r6, r6, r6), PorterDuff.Mode.SRC_IN);
        return;
    }

    public void setButtonText(String r2) {
        if (this.pvs != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        this.pvs.setText(r2);
        return;
    }
}
