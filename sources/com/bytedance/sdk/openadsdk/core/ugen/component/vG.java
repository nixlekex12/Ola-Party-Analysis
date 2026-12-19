package com.bytedance.sdk.openadsdk.core.ugen.component;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;

/* JADX INFO: loaded from: classes2.dex */
public class vG extends com.bytedance.adsdk.ugeno.component.icD<FrameLayout> {
    public vG(Context r1) {
        super(r1);
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public void icD() {
        super.icD();
    }

    public FrameLayout pvs() {
        FrameLayout r0 = new FrameLayout(this.icD);
        r0.addView(new PAGLogoView(this.icD));
        return r0;
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public /* synthetic */ View vG() {
        return pvs();
    }
}
