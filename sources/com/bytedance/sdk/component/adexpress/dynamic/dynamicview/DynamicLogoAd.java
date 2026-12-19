package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.adexpress.dynamic.Jd.qh;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import com.bytedance.sdk.component.utils.uc;

/* JADX INFO: loaded from: classes.dex */
public class DynamicLogoAd extends DynamicBaseWidgetImp {
    public DynamicLogoAd(Context r1, DynamicRootView r2, so r3) {
        super(r1, r2, r3);
        TextView r4 = new TextView(r1);
        this.bNS = r4;
        r4.setTag(Integer.valueOf(getClickArea()));
        addView(this.bNS, getWidgetLayoutParams());
    }

    private boolean pvs() {
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L6;
        return false;
    L6:
        if (TextUtils.isEmpty(this.kj.icD) == true) goto L10;
        if (this.kj.icD.contains("adx:") == false) goto L10;
        return true;
    L10:
        if (qh.icD() == true) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Jd
    public boolean Mxy() {
        super.Mxy();
        this.bNS.setTextAlignment(this.kj.so());
        ((TextView) this.bNS).setTextColor(this.kj.yiw());
        ((TextView) this.bNS).setTextSize(this.kj.NB());
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L7;
        ((TextView) this.bNS).setIncludeFontPadding(false);
        ((TextView) this.bNS).setTextSize(Math.min(((yiw.icD(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.so) - this.kj.icD()) - this.kj.pvs()) - 0.5f, this.kj.NB()));
        TextView r0 = (TextView) this.bNS;
        String r1 = uc.pvs(getContext(), "tt_logo_en");
    L5:
        r0.setText(r1);
        return true;
    L7:
        if (pvs() == true) goto L9;
        ((TextView) this.bNS).setText(uc.icD(getContext(), "tt_logo_cn"));
        return true;
    L9:
        if (qh.icD() == false) goto L11;
        r0 = (TextView) this.bNS;
        r1 = qh.pvs();
        goto L5
    L11:
        r0 = (TextView) this.bNS;
        r1 = qh.pvs(this.kj.icD);
        goto L5
    }
}
