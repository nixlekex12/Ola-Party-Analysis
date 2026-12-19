package com.tradplus.ads.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import com.tradplus.ads.base.util.PrivacyDataInfo;

/* JADX INFO: loaded from: classes4.dex */
public class LoadingView extends ImageView {
    public LoadingView(Context r1) {
        super(r1);
        init();
    }

    public LoadingView(Context r1, AttributeSet r2) {
        super(r1, r2);
        init();
    }

    public LoadingView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        init();
    }

    private void init() {
        setImageDrawable(getResources().getDrawable(CommonUtil.getResId(getContext(), "core_loading", "drawable")));
        if (PrivacyDataInfo.getInstance().getOSVersion() < 19) goto L8;
        int r0 = 2;
    L6:
        setLayerType(r0, null);     // Catch: Exception -> L11
        goto L9
    L8:
        r0 = 1;
    L9:
        startAnimation(this);
    }

    private void startAnimation(View r9) {
        RotateAnimation r7 = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        LinearInterpolator r0 = new LinearInterpolator();
        r7.setRepeatCount(-1);
        r7.setInterpolator(r0);
        r7.setDuration(1000);
        r9.startAnimation(r7);
    }

    public void startAnimation() {
        startAnimation(this);
    }
}
