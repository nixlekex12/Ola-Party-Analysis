package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.WriggleGuideAnimationView;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class uc implements so<WriggleGuideAnimationView> {
    private com.bytedance.sdk.component.adexpress.dynamic.vG.yiw Jd;
    private String NB;
    private Context icD;
    private WriggleGuideAnimationView pvs;
    private com.bytedance.sdk.component.adexpress.dynamic.vG.Wyp sUS;
    private DynamicBaseWidget vG;

    public uc(Context r1, DynamicBaseWidget r2, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r3, String r4, com.bytedance.sdk.component.adexpress.dynamic.vG.Wyp r5) {
        this.icD = r1;
        this.vG = r2;
        this.Jd = r3;
        this.NB = r4;
        this.sUS = r5;
        NB();
    }

    private void NB() {
        int r0 = this.Jd.ea();
        final com.bytedance.sdk.component.adexpress.dynamic.NB.pvs r1 = this.vG.getDynamicClickListener();
        new JSONObject().put("convertActionType", 2);     // Catch: Throwable -> L5
    L7:
        if ("18".equals(this.NB) == false) goto L17;
        Context r3 = this.icD;
        WriggleGuideAnimationView r2 = new WriggleGuideAnimationView(r3, com.bytedance.sdk.component.adexpress.vG.pvs.Wyp(r3), this.sUS);
        this.pvs = r2;
        if (r2.getWriggleLayout() == null) goto L12;
        this.pvs.getWriggleLayout().setOnClickListener((View.OnClickListener) r1);
    L12:
        if (this.pvs.getTopTextView() != null) goto L14;
    L18:
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(-2, -2);
        r4.gravity = 81;
        this.pvs.setTranslationY(-((int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.icD, r0)));
        this.pvs.setLayoutParams(r4);
        this.pvs.setShakeText(this.Jd.cnN());
        this.pvs.setClipChildren(false);
        final View r5 = this.pvs.getWriggleProgressIv();
        this.pvs.setOnShakeViewListener(new AnonymousClass1(this, r5, r1));
        return;
    L14:
        if (TextUtils.isEmpty(this.Jd.HWd()) == false) goto L16;
        this.pvs.getTopTextView().setText(com.bytedance.sdk.component.utils.uc.icD(this.icD, "tt_splash_wriggle_top_text_style_17"));
        goto L18
    L16:
        this.pvs.getTopTextView().setText(this.Jd.HWd());
        goto L18
    L17:
        Context r6 = this.icD;
        this.pvs = new WriggleGuideAnimationView(r6, com.bytedance.sdk.component.adexpress.vG.pvs.Wyp(r6), this.sUS);
        goto L18
    }

    public WriggleGuideAnimationView Jd() {
        return this.pvs;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public void icD() {
        this.pvs.clearAnimation();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public void pvs() {
        this.pvs.pvs();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public /* synthetic */ ViewGroup vG() {
        return Jd();
    }
}
