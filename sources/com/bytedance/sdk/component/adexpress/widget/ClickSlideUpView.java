package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.CycleInterpolator;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.adexpress.vG.pvs;

/* JADX INFO: loaded from: classes.dex */
public class ClickSlideUpView extends SlideUpView {
    private View icD;
    private TextView pvs;
    private AnimatorSet vG;

    public ClickSlideUpView(Context r2) {
        super(r2);
        this.vG = new AnimatorSet();
        icD(r2);
    }

    private void Jd() {
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this.icD, "translationY", new float[]{0.0f, yiw.pvs(getContext(), -3.0f)});
        r0.setInterpolator(new CycleInterpolator(1.0f));
        r0.setDuration(1000);
        r0.setRepeatCount(-1);
        ObjectAnimator r8 = ObjectAnimator.ofFloat(this.icD, "alpha", new float[]{1.0f, 0.8f});
        r8.setDuration(1000);
        r8.setInterpolator(new CycleInterpolator(1.0f));
        r8.setRepeatCount(-1);
        this.vG.playTogether(new Animator[]{r0, r8});
        this.vG.setDuration(1000);
        this.vG.start();
    }

    private void icD(Context r1) {
        View r2 = pvs.pvs(r1);
        this.icD = r2;
        addView(r2);
        setClipChildren(false);
        this.pvs = (TextView) findViewById(2097610748);
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.SlideUpView
    public void icD() {
        this.vG.cancel();
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.SlideUpView
    public void pvs() {
        Jd();
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.SlideUpView
    protected void pvs(Context r1) {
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
