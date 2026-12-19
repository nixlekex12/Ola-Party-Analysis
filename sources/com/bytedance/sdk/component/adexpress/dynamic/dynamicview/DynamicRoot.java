package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.component.sdk.annotation.ColorInt;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;

/* JADX INFO: loaded from: classes.dex */
public class DynamicRoot extends DynamicBaseWidgetImp {
    public icD pvs;

    public DynamicRoot(Context r1, DynamicRootView r2, so r3) {
        super(r1, r2, r3);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Jd
    public boolean Mxy() {
        return super.Mxy();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    protected GradientDrawable getDrawable() {
        icD r0 = new icD();
        this.pvs = r0;
        return r0;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    protected GradientDrawable pvs(GradientDrawable.Orientation r2, @ColorInt int[] r3) {
        icD r0 = new icD(r2, r3);
        this.pvs = r0;
        return r0;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    protected icD pvs(Bitmap r3) {
        pvs r0 = new pvs(r3, this.pvs);
        this.pvs = r0;
        return r0;
    }
}
