package com.bytedance.sdk.openadsdk.component.view;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class PAGAppOpenThreeLayout extends PAGAppOpenOneLayout {
    public PAGAppOpenThreeLayout(Context r1) {
        super(r1);
    }

    @Override // com.bytedance.sdk.openadsdk.component.view.PAGAppOpenOneLayout
    public View pvs(Context r8) {
        PAGLinearLayout r0 = new PAGLinearLayout(r8);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, Pj.icD(r8, 48.0f));
        r1.addRule(12);
        r1.bottomMargin = Pj.icD(r8, 60.0f);
        r0.setLayoutParams(r1);
        r0.setOrientation(0);
        View r3 = new View(r8);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(0, -2);
        r4.weight = Pj.icD(r8, 53.0f);
        r3.setLayoutParams(r4);
        PAGLinearLayout r5 = new PAGLinearLayout(r8);
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(0, -2);
        r6.weight = Pj.icD(r8, 47.0f);
        r5.setLayoutParams(r6);
        ButtonFlash r2 = new ButtonFlash(r8);
        this.NB = r2;
        r2.setId(520093717);
        this.NB.setLayoutParams(new LinearLayout.LayoutParams(Pj.icD(r8, 236.0f), Pj.icD(r8, 48.0f)));
        this.NB.setBackground(uc.vG(r8, "tt_button_back"));
        this.NB.setEllipsize(TextUtils.TruncateAt.END);
        this.NB.setGravity(17);
        this.NB.setLines(1);
        this.NB.setText(uc.icD(r8, "tt_video_download_apk"));
        this.NB.setTextColor(Color.parseColor("#FFFFFF"));
        this.NB.setTextSize(1, 16.0f);
        this.NB.setTag("open_ad_click_button_tag");
        r5.addView(this.NB);
        r0.addView(r3);
        r0.addView(r5);
        return r0;
    }
}
