package com.bytedance.sdk.openadsdk.core.ugen.component;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.uc;

/* JADX INFO: loaded from: classes2.dex */
public class pvs extends com.bytedance.adsdk.ugeno.component.text.icD {
    public pvs(Context r1) {
        super(r1);
    }

    @Override // com.bytedance.adsdk.ugeno.component.text.icD
    public void NB(String r4) {
        super.NB(r4);
        if (TextUtils.isEmpty(r4) == false) goto L6;
        return;
    L6:
        if (TextUtils.equals("null", r4) == false) goto L11;
        return;
    L11:
        String r5 = String.format(uc.pvs(this.icD, "tt_comment_num_backup"), new Object[]{Integer.valueOf(Integer.parseInt(r4))});     // Catch: Exception -> L10
        ((TextView) this.NB).setText("(" + r5 + ")");     // Catch: Exception -> L10
        return;
    }
}
