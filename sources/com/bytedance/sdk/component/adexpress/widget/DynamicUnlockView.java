package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.vG.pvs;

/* JADX INFO: loaded from: classes.dex */
public class DynamicUnlockView extends FrameLayout {
    private final RotateAnimation Jd;
    private final ImageView icD;
    private final TextView pvs;
    private final FlowLightView vG;

    public DynamicUnlockView(Context r8) {
        super(r8);
        addView(pvs.Jd(r8));
        this.pvs = (TextView) findViewById(2097610742);
        this.icD = (ImageView) findViewById(2097610745);
        this.vG = (FlowLightView) findViewById(2097610744);
        RotateAnimation r9 = new RotateAnimation(0.0f, 30.0f, 1, 0.65f, 1, 0.9f);
        this.Jd = r9;
        r9.setDuration(300);
        r9.setRepeatMode(2);
        r9.setRepeatCount(1);
        r9.setInterpolator(new LinearInterpolator());
    }

    static /* synthetic */ Runnable Jd(DynamicUnlockView r0) {
        return r0.getHaloAnimation();
    }

    private Runnable getHaloAnimation() {
        return new AnonymousClass1(this);
    }

    static /* synthetic */ ImageView icD(DynamicUnlockView r0) {
        return r0.icD;
    }

    static /* synthetic */ RotateAnimation pvs(DynamicUnlockView r0) {
        return r0.Jd;
    }

    static /* synthetic */ FlowLightView vG(DynamicUnlockView r0) {
        return r0.vG;
    }

    public void icD() {
        this.Jd.cancel();
    }

    public void pvs() {
        postDelayed(getHaloAnimation(), 300);
    }

    public void setText(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        r2 = "Slide or click to jump to the details page or third-party application";
    L5:
        TextView r0 = this.pvs;
        if (r0 == null) goto L9;
        r0.setText(r2);
        return;
    }
}
