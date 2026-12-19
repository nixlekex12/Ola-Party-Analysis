package com.bytedance.sdk.openadsdk.common;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class qh {
    final AtomicBoolean Jd;
    private TextView Mxy;
    private final RelativeLayout NB;
    private PAGProgressBar Wyp;
    TTAdDislikeToast icD;
    private boolean kj;
    TTAdDislikeDialog pvs;
    private final int qh;
    private final cR sUS;
    private ImageView so;
    final AtomicBoolean vG;
    private final Context yiw;

    public qh(Context r3, RelativeLayout r4, cR r5) {
        this.vG = new AtomicBoolean(false);
        this.Jd = new AtomicBoolean(false);
        this.yiw = r3;
        this.NB = r4;
        this.sUS = r5;
        this.qh = Pj.icD(mnm.pvs(), 44.0f);
        NB();
    }

    private void NB() {
        this.so = (ImageView) this.NB.findViewById(kj.Zm);
        this.Mxy = (TextView) this.NB.findViewById(kj.HWd);
        ImageView r0 = (ImageView) this.NB.findViewById(kj.Ye);
        this.Wyp = (PAGProgressBar) this.NB.findViewById(kj.Ayu);
        cR r1 = this.sUS;
        if (r1 == null) goto L9;
        TextView r2 = this.Mxy;
        if (TextUtils.isEmpty(r1.qd()) == false) goto L7;
        String r3 = uc.pvs(this.yiw, "tt_web_title_default");
    L8:
        r2.setText(r3);
        goto L9
    L7:
        r3 = this.sUS.qd();
    L9:
        r0.setOnClickListener(new AnonymousClass1(this));
    }

    static /* synthetic */ RelativeLayout pvs(qh r0) {
        return r0.NB;
    }

    static /* synthetic */ boolean pvs(qh r0, boolean r1) {
        r0.kj = r1;
        return r1;
    }

    private void sUS() {
    L9:
        th = move-exception;
        ApmHelper.reportCustomError("initDislike error", "TTTitleNewStyleManager", th);
        return;
    L3:
        if (this.pvs != null) goto L5;
        TTAdDislikeDialog r0 = new TTAdDislikeDialog(this.yiw, this.sUS);     // Catch: Throwable -> L9
        this.pvs = r0;     // Catch: Throwable -> L9
        r0.setDislikeSource("landing_page");     // Catch: Throwable -> L9
        this.pvs.setCallback(new AnonymousClass6(this));     // Catch: Throwable -> L9
    L5:
        FrameLayout r1 = (FrameLayout) this.NB.getRootView().findViewById(R.id.content);     // Catch: Throwable -> L9
        r1.addView(this.pvs);     // Catch: Throwable -> L9
        if (this.icD != null) goto L14;
        TTAdDislikeToast r2 = new TTAdDislikeToast(this.yiw);     // Catch: Throwable -> L9
        this.icD = r2;     // Catch: Throwable -> L9
        r1.addView(r2);     // Catch: Throwable -> L9
        return;
    }

    private void yiw() {
        this.icD.pvs(TTAdDislikeToast.getDislikeTip());
    }

    protected void Jd() {
        if (this.Jd.get() == false) goto L7;
        yiw();
        return;
    L7:
        if (this.pvs != null) goto L9;
        sUS();
    L9:
        TTAdDislikeDialog r0 = this.pvs;
        if (r0 == null) goto L13;
        r0.pvs();
        return;
    }

    public void icD() {
        final ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) this.NB.getLayoutParams();     // Catch: Throwable -> L8
        if (this.kj == false) goto L5;
        return;
    L5:
        if (r0.topMargin != 0) goto L12;
        ValueAnimator r1 = ValueAnimator.ofInt(new int[]{0, -this.qh});     // Catch: Throwable -> L8
        r1.setDuration(300);     // Catch: Throwable -> L8
        r1.addUpdateListener(new AnonymousClass4(this, r0));     // Catch: Throwable -> L8
        r1.addListener(new AnonymousClass5(this));     // Catch: Throwable -> L8
        r1.start();     // Catch: Throwable -> L8
        return;
    L12:
        return;
    }

    public void pvs() {
        final ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) this.NB.getLayoutParams();     // Catch: Throwable -> L8
        if (this.kj == true) goto L11;
        int r1 = r0.topMargin;     // Catch: Throwable -> L8
        int r2 = this.qh;     // Catch: Throwable -> L8
        if (r1 != (-r2)) goto L12;
        ValueAnimator r3 = ValueAnimator.ofInt(new int[]{-r2, 0});     // Catch: Throwable -> L8
        r3.setDuration(300);     // Catch: Throwable -> L8
        r3.addUpdateListener(new AnonymousClass2(this, r0));     // Catch: Throwable -> L8
        r3.addListener(new AnonymousClass3(this));     // Catch: Throwable -> L8
        r3.start();     // Catch: Throwable -> L8
        return;
    L12:
        return;
    L11:
        return;
    }

    public void pvs(int r3) {
        if (r3 != 100) goto L6;
        this.Wyp.setVisibility(8);
        return;
    L6:
        this.Wyp.setVisibility(0);
        this.Wyp.setProgress(r3);
    }

    public ImageView vG() {
        return this.so;
    }
}
