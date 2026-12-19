package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.adexpress.vG.pvs;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ClickSlideUpShakeView extends SlideUpView {
    private ShakeClickView pvs;

    public ClickSlideUpShakeView(Context r1, int r2, int r3, int r4, JSONObject r5) {
        super(r1);
        pvs(r1, r2, r3, r4, r5);
    }

    private void pvs(Context r9, int r10, int r11, int r12, JSONObject r13) {
        ShakeClickView r7 = new ShakeClickView(r9, pvs.vG(r9), r10, r11, r12, r13);
        this.pvs = r7;
        addView(r7);
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(-2, -2);
        r14.addRule(14);
        r14.addRule(12);
        this.pvs.setLayoutParams(r14);
    }

    public ShakeClickView getShakeView() {
        return this.pvs;
    }

    public void setShakeText(String r2) {
        if (this.pvs != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r2) == false) goto L9;
        this.pvs.setShakeText("");
        return;
    L9:
        this.pvs.setShakeText(r2);
    }
}
