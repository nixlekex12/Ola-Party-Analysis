package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class PAGLogoView extends LinearLayout {
    public PAGLogoView(Context r2) {
        this(r2, null);
    }

    public PAGLogoView(Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public PAGLogoView(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        pvs(r1);
    }

    private void pvs(Context r8) {
        PAGImageView r0 = new PAGImageView(r8);
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(Pj.icD(r8, 14.0f), Pj.icD(r8, 5.0f));
        int r2 = Pj.icD(r8, 4.0f);
        int r4 = Pj.icD(r8, 2.0f);
        r1.topMargin = r2;
        r1.bottomMargin = r2;
        r1.leftMargin = r4;
        r0.setLayoutParams(r1);
        r0.setImageDrawable(uc.vG(r8, "tt_ad_logo"));
        PAGTextView r3 = new PAGTextView(r8);
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(-2, -1);
        r5.leftMargin = r4;
        r5.rightMargin = r4;
        r3.setLayoutParams(r5);
        r3.setText(uc.pvs(r8, "tt_logo_en"));
        r3.setTextSize(1, 8.0f);
        r3.setGravity(17);
        r3.setTextColor(Color.parseColor("#BFFFFFFF"));
        addView(r0);
        addView(r3);
        GradientDrawable r6 = new GradientDrawable();
        r6.setShape(0);
        r6.setColor(Color.parseColor("#1F161823"));
        r6.setCornerRadius(Pj.icD(r8, 2.0f));
        setBackground(r6);
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams r3) {
        r3.width = -2;
        r3.height = Pj.icD(getContext(), 13.0f);
        super.setLayoutParams(com.bytedance.sdk.openadsdk.core.customview.pvs.pvs(this, r3));
    }
}
