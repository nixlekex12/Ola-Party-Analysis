package com.bytedance.sdk.openadsdk.component.view;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.so;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private static Drawable icD;
    private static boolean pvs;
    private TTRoundRectImageView Jd;
    private TextView NB;
    private LinearLayout vG;

    public pvs() {
    }

    private void pvs(cR r3, float r4, float r5, boolean r6) {
        int r0 = r3.Ju();
        if (r0 != 1) goto L5;
    L6:
        if (r6 == false) goto L8;
        int r7 = r3.od().vG();
        int r8 = r3.od().icD();
    L9:
        if (r7 <= 0) goto L24;
        if (r8 <= 0) goto L26;
        float r9 = r8;
        float r10 = r5 - (r9 * Math.min(r4 / r7, r5 / r9));
        float r11 = Pj.icD(mnm.pvs(), 60.0f);     // Catch: Throwable -> L20
        if (r10 >= r11) goto L16;
        r10 = r11;
    L16:
        ViewGroup.LayoutParams r12 = this.vG.getLayoutParams();     // Catch: Throwable -> L20
        if (r12 == null) goto L25;
        r12.width = -1;     // Catch: Throwable -> L20
        r12.height = (int) r10;     // Catch: Throwable -> L20
        this.vG.setLayoutParams(r12);     // Catch: Throwable -> L20
        return;
    L25:
        return;
    L27:
        return;
    L26:
        return;
    L24:
        return;
    L8:
        r7 = r3.BSi().get(0).icD();
        r8 = r3.BSi().get(0).vG();
        goto L9
    L5:
        if (r0 == 3) goto L6;
    }

    public static Drawable vG() {
        return icD;
    }

    public void icD() {
        if (pvs == false) goto L12;
        return;
    L12:
        int r1 = so.icD().sUS();     // Catch: Throwable -> L10
        if (r1 == 0) goto L8;
        icD = mnm.pvs().getResources().getDrawable(r1);     // Catch: Throwable -> L10
    L8:
        pvs = true;
        return;
    L10:
        pvs = true;
    }

    public void pvs() {
        String r0 = so.icD().NB();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        this.NB.setVisibility(8);
    L6:
        icD();
        Drawable r1 = icD;     // Catch: Throwable -> L15
        if (r1 != null) goto L11;
        this.Jd.setVisibility(8);     // Catch: Throwable -> L15
        return;
    L11:
        this.Jd.setImageDrawable(r1);     // Catch: Throwable -> L15
        if (this.NB.getVisibility() != 8) goto L18;
        ViewGroup.MarginLayoutParams r2 = (ViewGroup.MarginLayoutParams) this.Jd.getLayoutParams();     // Catch: Throwable -> L15
        r2.setMargins(0, 0, 0, 0);     // Catch: Throwable -> L15
        this.Jd.setLayoutParams(r2);     // Catch: Throwable -> L15
        return;
    L18:
        return;
    L15:
        this.Jd.setVisibility(8);
        return;
    L5:
        this.NB.setText(r0);
        goto L6
    }

    public void pvs(PAGAppOpenBaseLayout r2, cR r3, float r4, float r5, boolean r6) {
        if (r2 == null) goto L4;
        this.vG = r2.getUserInfo();
        this.Jd = r2.getAppIcon();
        this.NB = r2.getAppName();
        this.vG.setOnClickListener(new AnonymousClass1(this));
    L4:
        pvs(r3, r4, r5, r6);
    }
}
