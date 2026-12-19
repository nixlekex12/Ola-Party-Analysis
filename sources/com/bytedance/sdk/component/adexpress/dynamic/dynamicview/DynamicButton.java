package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.AnimationButton;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;

/* JADX INFO: loaded from: classes.dex */
public class DynamicButton extends DynamicBaseWidgetImp {
    public DynamicButton(Context r1, DynamicRootView r2, so r3) {
        super(r1, r2, r3);
        AnimationButton r4 = new AnimationButton(r1);
        this.bNS = r4;
        r4.setTag(Integer.valueOf(getClickArea()));
        addView(this.bNS, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Jd
    public boolean Mxy() {
        super.Mxy();
        if (TextUtils.equals("download-progress-button", this.Ju.Wyp().icD()) == true) goto L5;
    L8:
        this.bNS.setTextAlignment(this.kj.so());
        ((TextView) this.bNS).setText(this.kj.Wyp());
        ((TextView) this.bNS).setTextColor(this.kj.yiw());
        ((TextView) this.bNS).setTextSize(this.kj.NB());
        ((TextView) this.bNS).setGravity(17);
        ((TextView) this.bNS).setIncludeFontPadding(false);
        if ("fillButton".equals(this.Ju.Wyp().icD()) == false) goto L11;
        this.bNS.setPadding(0, 0, 0, 0);
    L12:
        return true;
    L11:
        this.bNS.setPadding(this.kj.vG(), this.kj.icD(), this.kj.Jd(), this.kj.pvs());
        goto L12
    L5:
        if (TextUtils.isEmpty(this.kj.Wyp()) == false) goto L8;
        this.bNS.setVisibility(4);
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L9;
        if ("fillButton".equals(this.Ju.Wyp().icD()) == false) goto L9;
        ((TextView) this.bNS).setEllipsize(TextUtils.TruncateAt.END);
        ((TextView) this.bNS).setMaxLines(1);
        FrameLayout.LayoutParams r0 = super.getWidgetLayoutParams();
        r0.width -= this.kj.cR() * 2;
        r0.height -= this.kj.cR() * 2;
        r0.topMargin += this.kj.cR();
        int r1 = r0.leftMargin + this.kj.cR();
        r0.leftMargin = r1;
        r0.setMarginStart(r1);
        r0.setMarginEnd(r0.rightMargin);
        return r0;
    L9:
        return super.getWidgetLayoutParams();
    }
}
