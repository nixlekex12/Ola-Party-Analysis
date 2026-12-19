package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.Jd.sUS;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.adexpress.dynamic.Jd.qh;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import com.bytedance.sdk.component.utils.uc;

/* JADX INFO: loaded from: classes.dex */
public class DynamicTimeOuter extends DynamicButton implements com.bytedance.sdk.component.adexpress.dynamic.vG {
    private boolean icD;
    private boolean pvs;
    private boolean uc;

    public DynamicTimeOuter(Context r1, DynamicRootView r2, so r3) {
        super(r1, r2, r3);
        r2.setTimeOutListener(this);
        if ("timedown".equals(r3.Wyp().icD()) == false) goto L6;
        r2.setTimedown(this.so);
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicButton, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Jd
    public boolean Mxy() {
        super.Mxy();
        if (sUS.icD(this.IP.getRenderRequest().Jd()) == false) goto L6;
        setVisibility(8);
    L6:
        if ("timedown".equals(this.Ju.Wyp().icD()) == false) goto L10;
        TextView r0 = (TextView) this.bNS;
        String r2 = String.valueOf((int) Double.parseDouble(this.kj.Wyp()));
    L8:
        r0.setText(r2);
        return true;
    L10:
        r0 = (TextView) this.bNS;
        r2 = ((int) Double.parseDouble(this.kj.Wyp())) + "s";
        goto L8
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        if (TextUtils.isEmpty(((TextView) this.bNS).getText()) == false) goto L6;
        setMeasuredDimension(0, this.so);
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.vG
    public void pvs(CharSequence r4, boolean r5, int r6, boolean r7) {
        String r0 = "";
        if (r7 == false) goto L5;
    L39:
        ((TextView) this.bNS).setText("");
        setVisibility(8);
        return;
    L5:
        if (this.uc == true) goto L39;
        if (Integer.parseInt((String) r4) > 0) goto L12;
        setVisibility(8);     // Catch: Exception -> L11
        return;
    L12:
        setVisibility(0);
        if (r5 == true) goto L21;
        if (this.IP.getRenderRequest().pvs() == false) goto L21;
        if (sUS.icD(this.IP.getRenderRequest().Jd()) == false) goto L21;
        ((TextView) this.bNS).setText(String.format(uc.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), "tt_reward_full_skip"), new Object[]{Integer.valueOf(r6)}));
        this.pvs = true;
        return;
    L21:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L29;
        if ("open_ad".equals(this.IP.getRenderRequest().Jd()) == true) goto L29;
        if (this.IP.getRenderRequest().pvs() == false) goto L29;
        this.uc = true;
        setVisibility(8);
        return;
    L29:
        if ("timedown".equals(this.Ju.Wyp().icD()) == false) goto L32;
        ((TextView) this.bNS).setText(r4);
        return;
    L32:
        ((TextView) this.bNS).setText(r4 + "s");
        this.icD = true;
        if (this.pvs == false) goto L43;
        CharSequence r8 = ((TextView) this.bNS).getText();
        if (r8 == null) goto L37;
        r0 = r8.toString();
    L37:
        FrameLayout.LayoutParams r9 = new FrameLayout.LayoutParams((int) (qh.icD(r0, this.kj.NB(), true)[0] + yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.vG() + this.kj.Jd())), this.so);
        r9.gravity = 8388629;
        this.bNS.setLayoutParams(r9);
        this.pvs = false;
        requestLayout();
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    public void sUS() {
        if (TextUtils.equals("skip-with-countdowns-video-countdown", this.Ju.Wyp().icD()) == false) goto L5;
    L9:
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(this.yiw, this.so);
        r0.gravity = 8388627;
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L12;
        r0.leftMargin = this.Mxy;
    L12:
        r0.setMarginStart(r0.leftMargin);
        r0.setMarginEnd(r0.rightMargin);
        setLayoutParams(r0);
        return;
    L5:
        if (TextUtils.equals("skip-with-time-countdown", this.Ju.Wyp().icD()) == true) goto L9;
        super.sUS();
    }
}
