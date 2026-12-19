package com.bytedance.sdk.openadsdk.component.pvs;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.icD.vG;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.mnm.pvs.NB;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class pvs extends com.bytedance.sdk.openadsdk.core.icD.pvs {
    private final com.bytedance.sdk.openadsdk.component.so.pvs pvs;

    public pvs(@NonNull Context r1, @NonNull cR r2, @NonNull String r3, int r4, com.bytedance.sdk.openadsdk.component.so.pvs r5) {
        super(r1, r2, r3, r4);
        this.pvs = r5;
    }

    @Override // com.bytedance.sdk.openadsdk.core.icD.pvs, com.bytedance.sdk.openadsdk.core.icD.icD, com.bytedance.sdk.openadsdk.core.icD.vG
    public void pvs(View r4, float r5, float r6, float r7, float r8, SparseArray<vG.pvs> r9, boolean r10) {
        if (r4.getTag() != "open_ad_click_button_tag") goto L5;
        String r0 = "click_bar";
    L6:
        pvs(r0);
        HashMap r1 = new HashMap();
        r1.put("duration", Long.valueOf(this.pvs.icD()));
        pvs(r1);
        super.pvs(r4, r5, r6, r7, r8, r9, r10);
        NB.pvs(this.sUS, 9);
        return;
    L5:
        r0 = "click_material";
        goto L6
    }
}
