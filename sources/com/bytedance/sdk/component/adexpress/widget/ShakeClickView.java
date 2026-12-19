package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.uc;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ShakeClickView extends ShakeAnimationView {
    private TextView pvs;

    public ShakeClickView(Context r1, View r2, int r3, int r4, int r5, JSONObject r6) {
        super(r1, r2, r3, r4, r5, r6);
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView
    protected void pvs(Context r1, View r2) {
        addView(r2);
        this.pvs = (TextView) findViewById(2097610747);
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView
    public void setShakeText(String r2) {
        if (this.pvs != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r2) == true) goto L14;
        this.pvs.setText(r2);
        return;
    L14:
        int r3 = uc.icD(this.pvs.getContext(), "tt_splash_default_click_shake");     // Catch: Exception -> L9
        this.pvs.setText(r3);     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        Ju.pvs("shakeClickView", e.getMessage());
    }
}
