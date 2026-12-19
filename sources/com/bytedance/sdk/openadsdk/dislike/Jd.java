package com.bytedance.sdk.openadsdk.dislike;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.settings.mnm;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.so;

/* JADX INFO: loaded from: classes2.dex */
public class Jd {
    public Jd() {
    }

    public View pvs(Context r17) {
        PAGLinearLayout r1 = new PAGLinearLayout(r17);
        r1.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        r1.setOrientation(1);
        PAGRelativeLayout r5 = new PAGRelativeLayout(r17);
        r5.setId(kj.VR);
        r5.setLayoutParams(new LinearLayout.LayoutParams(-1, Pj.icD(r17, 44.0f)));
        r5.setBackground(so.pvs(r17, "tt_dislike_top_bg"));
        r5.setVisibility(8);
        PAGTextView r7 = new PAGTextView(r17);
        r7.setId(kj.bGM);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-2, -2);
        r8.addRule(9);
        r8.addRule(15);
        r7.setLayoutParams(r8);
        r7.setCompoundDrawablesWithIntrinsicBounds(so.pvs(r17, "tt_lefterbackicon_titlebar_press_wrapper"), null, null, null);
        r7.setGravity(17);
        r7.setTextColor(Color.parseColor("#FF9B9B9B"));
        r7.setTextSize(14.0f);
        r7.setTextDirection(5);
        r5.addView(r7);
        PAGTextView r9 = new PAGTextView(r17);
        r9.setId(kj.Uv);
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(-2, -2);
        r11.addRule(13);
        r9.setLayoutParams(r11);
        r9.setGravity(17);
        r9.setTextColor(Color.parseColor("#FF9B9B9B"));
        r9.setTextSize(15.0f);
        r5.addView(r9);
        View r10 = new View(r17);
        r10.setId(kj.gOj);
        r10.setLayoutParams(new LinearLayout.LayoutParams(-1, Pj.icD(r17, 1.0f)));
        r10.setBackgroundColor(Color.parseColor("#DCDCDC"));
        PAGFrameLayout r12 = new PAGFrameLayout(r17);
        r12.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        TTDislikeListView r13 = new TTDislikeListView(r17);
        r13.setId(kj.fl);
        r13.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        r13.setDivider(new ColorDrawable(Color.parseColor("#DCDCDC")));
        r13.setDividerHeight(Pj.icD(r17, 1.0f));
        r13.setSelector(new ColorDrawable(Color.parseColor("#00000000")));
        r13.setVerticalScrollBarEnabled(true);
        r12.addView(r13);
        TTDislikeListView r14 = new TTDislikeListView(r17);
        r14.setId(kj.AMP);
        r14.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        r14.setDivider(new ColorDrawable(Color.parseColor("#DCDCDC")));
        r14.setDividerHeight(Pj.icD(r17, 1.0f));
        r14.setSelector(new ColorDrawable(Color.parseColor("#00000000")));
        r14.setVerticalScrollBarEnabled(true);
        r14.setVisibility(8);
        r12.addView(r14);
        r1.addView(r5);
        r1.addView(r10);
        r1.addView(r12);
        if (mnm.Lxj().CjQ() == false) goto L5;
        View r2 = new View(r17);
        r2.setLayoutParams(new FrameLayout.LayoutParams(-1, Pj.icD(r17, 1.0f)));
        r2.setBackgroundColor(Color.parseColor("#DCDCDC"));
        FrameLayout r6 = new FrameLayout(r17);
        r6.setLayoutParams(new ViewGroup.LayoutParams(-1, Pj.icD(r17, 50.0f)));
        r6.setBackground(so.pvs(r17, "tt_dislike_bottom_seletor"));
        PAGTextView r15 = new PAGTextView(r17);
        r15.setId(kj.Es);
        FrameLayout.LayoutParams r16 = new FrameLayout.LayoutParams(-1, -2);
        r16.leftMargin = Pj.icD(r17, 20.0f);
        r16.rightMargin = Pj.icD(r17, 20.0f);
        r16.gravity = 17;
        r15.setLayoutParams(r16);
        r15.setBackground(so.pvs(r17, "tt_comment_tv"));
        Drawable r3 = uc.vG(r17, "tt_suggestion_logo");
        r3.setBounds(0, 0, r3.getIntrinsicWidth(), r3.getIntrinsicHeight());
        r15.setCompoundDrawables(r3, null, null, null);
        r15.setCompoundDrawablePadding(Pj.icD(r17, 5.0f));
        r15.setPadding(Pj.icD(r17, 8.6f), Pj.icD(r17, 10.0f), Pj.icD(r17, 8.6f), Pj.icD(r17, 10.0f));
        r15.setFocusable(false);
        r15.setHint(uc.pvs(r17, "tt_display_error"));
        r15.setHintTextColor(Color.parseColor("#80161823"));
        r15.setTextSize(12.0f);
        r15.setGravity(8388615);
        r15.setVisibility(0);
        r6.addView(r15);
        r1.addView(r2);
        r1.addView(r6);
    L5:
        return r1;
    }
}
