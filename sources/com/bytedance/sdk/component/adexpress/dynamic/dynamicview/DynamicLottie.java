package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.vG.sUS;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import com.bytedance.sdk.component.adexpress.widget.DynamicLottieView;

/* JADX INFO: loaded from: classes.dex */
public class DynamicLottie extends DynamicBaseWidgetImp {
    so icD;
    String pvs;

    public DynamicLottie(Context r1, DynamicRootView r2, so r3, String r4) {
        super(r1, r2, r3);
        this.pvs = r4;
        this.icD = r3;
        DynamicLottieView r5 = getLottieView();
        if (r5 == null) goto L6;
        addView(r5, getWidgetLayoutParams());
        return;
    }

    private DynamicLottieView getLottieView() {
        so r0 = this.Ju;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.Wyp() != null) goto L7;
        return null;
    L7:
        if (this.qh != null) goto L9;
        return null;
    L9:
        if (TextUtils.isEmpty(this.pvs) == true) goto L23;
        sUS r1 = this.Ju.Wyp().NB();
        if (r1 == null) goto L14;
        String r2 = r1.Zm();
    L16:
        if (TextUtils.isEmpty(r2) == true) goto L22;
        String r3 = this.pvs + "static/lotties/" + r2 + ".json";
        DynamicLottieView r4 = new DynamicLottieView(this.qh);
        r4.setImageLottieTosPath(r3);
        r4.sUS();
        return r4;
    L22:
        return null;
    L14:
        r2 = "";
        goto L16
    L23:
        return null;
    }
}
