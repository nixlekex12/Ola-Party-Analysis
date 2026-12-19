package com.bytedance.sdk.openadsdk.component.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.vG;
import com.bytedance.sdk.openadsdk.core.widget.DSPAdChoice;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class PAGAppOpenHtmlLayout extends PAGAppOpenBaseLayout {
    pvs IP;

    public interface pvs {
        void pvs(View r1, int r2);
    }

    public PAGAppOpenHtmlLayout(Context r1, cR r2) {
        super(r1);
        pvs(r1, r2);
    }

    private void pvs(Context r6, cR r7) {
        DspHtmlWebView r0 = new DspHtmlWebView(r6);
        vG.pvs().vG(r0);
        r0.pvs(r7, new AnonymousClass1(this), "open_ad");
        addView(r0, new ViewGroup.LayoutParams(-1, -1));
        r0.mnm();
        int r8 = Pj.icD(r6, 9.0f);
        int r1 = Pj.icD(r6, 10.0f);
        this.Jd = new PAGLogoView(r6);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-2, Pj.icD(r6, 14.0f));
        r2.leftMargin = r1;
        r2.bottomMargin = r1;
        r2.addRule(12);
        r2.addRule(9);
        addView(this.Jd, r2);
        DSPAdChoice r3 = new DSPAdChoice(r6);
        this.Ju = r3;
        r3.setPadding(r8, 0, r8, 0);
        this.Ju.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(Pj.icD(r6, 32.0f), Pj.icD(r6, 14.0f));
        r9.addRule(12);
        r9.addRule(11);
        r9.setMargins(0, 0, r1, r1);
        addView(this.Ju, r9);
        View r10 = this.Mxy;
        if (r10 == null) goto L6;
        addView(r10);
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.IP = null;
    }

    public void setRenderListener(pvs r1) {
        this.IP = r1;
    }
}
