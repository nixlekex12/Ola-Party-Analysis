package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.bytedance.sdk.component.adexpress.dynamic.Jd.qh;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.component.utils.uc;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AnimationText extends TextSwitcher implements ViewSwitcher.ViewFactory, dyT.pvs {
    private Handler IP;
    private final int Jd;
    private int Ju;
    private float Mxy;
    private Context NB;
    private int Wyp;
    private List<String> icD;
    private int kj;
    Animation.AnimationListener pvs;
    private int qh;
    private TextView sUS;
    private int so;
    private int vG;
    private int yiw;

    public AnimationText(Context r3, int r4, float r5, int r6, int r7) {
        super(r3);
        this.icD = new ArrayList();
        this.vG = 0;
        this.Jd = 1;
        this.IP = new dyT(Looper.getMainLooper(), this);
        this.pvs = new AnonymousClass1(this);
        this.NB = r3;
        this.so = r4;
        this.Mxy = r5;
        this.Wyp = r6;
        this.Ju = r7;
        vG();
    }

    static /* synthetic */ TextView pvs(AnimationText r0) {
        return r0.sUS;
    }

    private void vG() {
        setFactory(this);
    }

    public void icD() {
        List<String> r0 = this.icD;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L11;
        int r1 = this.vG;
        this.vG = r1 + 1;
        this.qh = r1;
        setText(this.icD.get(r1));
        if (this.vG <= (this.icD.size() - 1)) goto L12;
        this.vG = 0;
        return;
    L12:
        return;
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        TextView r0 = new TextView(getContext());
        this.sUS = r0;
        r0.setTextColor(this.so);
        this.sUS.setTextSize(this.Mxy);
        this.sUS.setMaxLines(this.Wyp);
        this.sUS.setTextAlignment(this.Ju);
        return this.sUS;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.IP.sendEmptyMessageDelayed(1, this.yiw);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.IP.removeMessages(1);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r4, int r5) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(qh.icD(this.icD.get(this.qh), this.Mxy, false)[0], 1073741824), r4);     // Catch: Exception -> L4
        return;
    L4:
        super.onMeasure(r4, r5);
    }

    public void pvs() {
        int r0 = this.kj;
        if (r0 != 1) goto L5;
        setInAnimation(getContext(), uc.Wyp(this.NB, "tt_text_animation_y_in"));
        setOutAnimation(getContext(), uc.Wyp(this.NB, "tt_text_animation_y_out"));
    L7:
        this.IP.sendEmptyMessage(1);
        return;
    L5:
        if (r0 != 0) goto L7;
        setInAnimation(getContext(), uc.Wyp(this.NB, "tt_text_animation_x_in"));
        setOutAnimation(getContext(), uc.Wyp(this.NB, "tt_text_animation_x_in"));
        getInAnimation().setInterpolator(new LinearInterpolator());
        getOutAnimation().setInterpolator(new LinearInterpolator());
        getInAnimation().setAnimationListener(this.pvs);
        getOutAnimation().setAnimationListener(this.pvs);
        goto L7
    }

    @Override // com.bytedance.sdk.component.utils.dyT.pvs
    public void pvs(Message r4) {
        if (r4.what != 1) goto L7;
        icD();
        this.IP.sendEmptyMessageDelayed(1, this.yiw);
        return;
    }

    public void setAnimationDuration(int r1) {
        this.yiw = r1;
    }

    public void setAnimationText(List<String> r1) {
        this.icD = r1;
    }

    public void setAnimationType(int r1) {
        this.kj = r1;
    }

    public void setMaxLines(int r1) {
        this.Wyp = r1;
    }

    public void setTextColor(int r1) {
        this.so = r1;
    }

    public void setTextSize(float r1) {
        this.Mxy = r1;
    }
}
