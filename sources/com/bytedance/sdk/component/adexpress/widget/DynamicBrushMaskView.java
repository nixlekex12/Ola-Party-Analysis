package com.bytedance.sdk.component.adexpress.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.adexpress.vG.pvs;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.uc;

/* JADX INFO: loaded from: classes.dex */
public class DynamicBrushMaskView extends FrameLayout {
    private Context Jd;
    private volatile boolean Mxy;
    private ObjectAnimator NB;
    private volatile boolean Wyp;
    private BrushMaskView icD;
    private RelativeLayout pvs;
    private ImageView sUS;
    private FrameLayout so;
    private TextView vG;
    private ImageView yiw;

    public DynamicBrushMaskView(Context r1) {
        super(r1);
        this.Jd = r1;
        addView(pvs.NB(r1));
        vG();
    }

    static /* synthetic */ BrushMaskView Jd(DynamicBrushMaskView r0) {
        return r0.icD;
    }

    private void Jd() {
        if (this.icD == null) goto L14;
        this.Mxy = false;
        int r1 = yiw.pvs(this.Jd);
        int r2 = (r1 * 336) / 375;
        int r3 = (r2 * 80) / 336;
        this.so.setLayoutParams(new RelativeLayout.LayoutParams(r2, r3));
        float r4 = (this.icD.getHeight() * 3) / 5.0f;
        float r5 = this.icD.getWidth() / 6.0f;
        float r7 = this.icD.getHeight() / 2.0f;
        float r6 = r2;
        final float r8 = r6 - (r6 / 3.0f);
        this.icD.setEraserSize(r4);
        float r9 = yiw.pvs(getContext(), 15.0f);
        final FrameLayout.LayoutParams r10 = new FrameLayout.LayoutParams((int) r8, r3 / 2);
        int r11 = r3 / 4;
        r10.topMargin = r11;
        float r12 = r6 / 6.0f;
        int r13 = (int) r12;
        r10.leftMargin = r13;
        r10.setMarginStart(r13);
        r10.setMarginEnd(r10.rightMargin);
        this.sUS.setLayoutParams(r10);
        int r14 = (r1 * 58) / 375;
        this.yiw.setLayoutParams(new RelativeLayout.LayoutParams(500, 500));
        RelativeLayout.LayoutParams r15 = new RelativeLayout.LayoutParams(r14, (r14 * 76) / 58);
        r15.topMargin = (int) (r11 + r9);
        int r16 = (int) (r12 - (r9 * 1.5f));
        r15.leftMargin = r16;
        r15.setMarginStart(r16);
        r15.setMarginEnd(r15.rightMargin);
        this.pvs.setLayoutParams(r15);
        this.icD.pvs(r5, r7);
        ObjectAnimator r17 = ObjectAnimator.ofFloat(this.pvs, "translationX", new float[]{0.0f, r8});
        this.NB = r17;
        r17.setDuration(1000);
        this.NB.setRepeatMode(1);
        this.NB.addUpdateListener(new AnonymousClass2(this, r10, r8));
        this.NB.addListener(new AnonymousClass3(this, r10));
        ObjectAnimator r0 = this.NB;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.isStarted() == false) goto L9;
        return;
    L9:
        if (this.NB.isRunning() == false) goto L11;
        return;
    L11:
        if (this.Wyp == true) goto L18;
        this.NB.start();
        return;
    L18:
        return;
    }

    static /* synthetic */ boolean NB(DynamicBrushMaskView r0) {
        return r0.Mxy;
    }

    static /* synthetic */ void icD(DynamicBrushMaskView r0) {
        r0.Jd();
    }

    static /* synthetic */ ObjectAnimator pvs(DynamicBrushMaskView r0) {
        return r0.NB;
    }

    static /* synthetic */ boolean pvs(DynamicBrushMaskView r0, boolean r1) {
        r0.Wyp = r1;
        return r1;
    }

    static /* synthetic */ ImageView vG(DynamicBrushMaskView r0) {
        return r0.sUS;
    }

    private void vG() {
        this.icD = (BrushMaskView) findViewById(2097610740);
        this.pvs = (RelativeLayout) findViewById(2097610737);
        this.sUS = (ImageView) findViewById(2097610739);
        this.so = (FrameLayout) findViewById(2097610741);
        this.yiw = (ImageView) findViewById(2097610736);
        this.so.setClipChildren(false);
        this.vG = (TextView) findViewById(2097610738);
        BrushMaskView r0 = this.icD;
        if (r0 == null) goto L6;
        r0.setWatermark(uc.Jd(this.Jd, "tt_splash_brush_bg"));
        this.icD.post(new AnonymousClass1(this));
        return;
    }

    public void icD() {
        clearAnimation();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r2) {
        super.onWindowFocusChanged(r2);
        if (r2 == false) goto L28;
        ObjectAnimator r3 = this.NB;     // Catch: Exception -> L20
        if (r3 != null) goto L7;
    L12:
        BrushMaskView r4 = this.icD;     // Catch: Exception -> L20
        if (r4 == null) goto L15;
        r4.pvs();     // Catch: Exception -> L20
    L15:
        RelativeLayout r5 = this.pvs;     // Catch: Exception -> L20
        if (r5 == null) goto L18;
        r5.setVisibility(0);     // Catch: Exception -> L20
    L18:
        Jd();     // Catch: Exception -> L20
        return;
    L7:
        if (r3.isStarted() == false) goto L9;
        return;
    L9:
        if (this.NB.isRunning() == false) goto L11;
        return;
    L11:
        if (this.Wyp == false) goto L12;
        return;
    L20:
        e = move-exception;
        Ju.pvs("DynamicBrushMaskView", e.getMessage());
        return;
    }

    public void pvs() {
        if (this.Mxy == true) goto L14;
        this.Mxy = true;
        ObjectAnimator r0 = this.NB;
        if (r0 == null) goto L10;
        r0.cancel();
        RelativeLayout r1 = this.pvs;
        if (r1 == null) goto L9;
        r1.clearAnimation();
        this.pvs.setVisibility(4);
    L9:
        this.icD.pvs();
    L10:
        BrushMaskView r2 = this.icD;
        if (r2 == null) goto L15;
        r2.setEraserSize(r2.getHeight());
        BrushMaskView r3 = this.icD;
        r3.pvs(0.0f, r3.getHeight() / 2.0f);
        this.icD.icD();
        return;
    L15:
        return;
    }

    public void setBrushText(String r2) {
        if (this.vG != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        this.vG.setText(r2);
        return;
    }
}
