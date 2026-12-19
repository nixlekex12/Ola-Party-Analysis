package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.adsdk.lottie.LottieAnimationView;
import com.bytedance.sdk.component.adexpress.dynamic.vG.Wyp;
import com.bytedance.sdk.component.utils.rCZ;

/* JADX INFO: loaded from: classes.dex */
public class WriggleGuideAnimationView extends LinearLayout {
    private pvs Jd;
    private LinearLayout NB;
    private rCZ icD;
    private TextView pvs;
    private LottieAnimationView sUS;
    private TextView vG;
    private Wyp yiw;

    public interface pvs {
    }

    public WriggleGuideAnimationView(Context r1, View r2, Wyp r3) {
        super(r1);
        this.yiw = r3;
        pvs(r1, r2);
    }

    static /* synthetic */ LottieAnimationView pvs(WriggleGuideAnimationView r0) {
        return r0.sUS;
    }

    private void pvs(Context r1, View r2) {
        setClipChildren(false);
        addView(r2);
        this.NB = (LinearLayout) findViewById(2097610722);
        this.pvs = (TextView) findViewById(2097610719);
        this.vG = (TextView) findViewById(2097610718);
        LottieAnimationView r3 = (LottieAnimationView) findViewById(2097610706);
        this.sUS = r3;
        r3.setAnimation("lottie_json/twist_multi_angle.json");
        this.sUS.setImageAssetsFolder("images/");
        this.sUS.icD(true);
    }

    public TextView getTopTextView() {
        return this.pvs;
    }

    public LinearLayout getWriggleLayout() {
        return this.NB;
    }

    public View getWriggleProgressIv() {
        return this.sUS;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown() == true) goto L5;
        return;
    L5:
        if (this.icD != null) goto L7;
        this.icD = new rCZ(getContext().getApplicationContext(), 2);
    L7:
        new AnonymousClass2(this);
        Wyp r0 = this.yiw;
        if (r0 == null) goto L12;
        r0.vG();
        this.yiw.NB();
        this.yiw.sUS();
        this.yiw.so();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LottieAnimationView r0 = this.sUS;     // Catch: Exception -> L7
        if (r0 == null) goto L10;
        r0.vG();     // Catch: Exception -> L7
        return;
    L10:
        return;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r1) {
    }

    public void pvs() {
        postDelayed(new AnonymousClass1(this), 500);
    }

    public void setOnShakeViewListener(pvs r1) {
        this.Jd = r1;
    }

    public void setShakeText(String r2) {
        this.vG.setText(r2);
    }
}
