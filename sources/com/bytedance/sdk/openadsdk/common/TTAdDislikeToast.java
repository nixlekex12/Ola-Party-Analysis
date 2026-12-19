package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class TTAdDislikeToast extends PAGFrameLayout {
    private static String Jd;
    private static String NB;
    private static String vG;
    private TextView icD;
    private final Handler pvs;

    public TTAdDislikeToast(Context r2) {
        this(r2, null);
    }

    public TTAdDislikeToast(Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public TTAdDislikeToast(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.pvs = new Handler(Looper.getMainLooper());
        setVisibility(8);
        setClickable(false);
        setFocusable(false);
        pvs(r1);
    }

    public static String getDislikeSendTip() {
        if (NB != null) goto L6;
        Context r0 = mnm.pvs();
        NB = uc.pvs(r0, "tt_feedback_thank_text") + "\n" + uc.pvs(r0, "tt_feedback_experience_text");
    L6:
        return NB;
    }

    public static String getDislikeTip() {
        if (vG != null) goto L6;
        vG = uc.pvs(mnm.pvs(), "tt_feedback_submit_text");
    L6:
        return vG;
    }

    public static String getSkipText() {
        if (Jd != null) goto L6;
        Jd = uc.pvs(mnm.pvs(), "tt_txt_skip");
    L6:
        return Jd;
    }

    static /* synthetic */ TextView pvs(TTAdDislikeToast r0) {
        return r0.icD;
    }

    public static void pvs() {
        Context r0 = mnm.pvs();
        Jd = uc.pvs(r0, "tt_txt_skip");
        vG = uc.pvs(r0, "tt_feedback_submit_text");
        NB = uc.pvs(r0, "tt_feedback_thank_text") + "\n" + uc.pvs(r0, "tt_feedback_experience_text");
    }

    private void pvs(Context r6) {
        TextView r0 = new TextView(r6);
        this.icD = r0;
        r0.setClickable(false);
        this.icD.setFocusable(false);
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-2, -2);
        r1.gravity = 17;
        int r2 = Pj.icD(mnm.pvs(), 20.0f);
        int r3 = Pj.icD(mnm.pvs(), 12.0f);
        this.icD.setPadding(r2, r3, r2, r3);
        this.icD.setLayoutParams(r1);
        this.icD.setTextColor(-1);
        this.icD.setTextSize(16.0f);
        this.icD.setGravity(17);
        GradientDrawable r4 = new GradientDrawable();
        r4.setShape(0);
        r4.setColor(Color.parseColor("#CC000000"));
        r4.setCornerRadius(Pj.icD(mnm.pvs(), 6.0f));
        this.icD.setBackgroundDrawable(r4);
        addView(this.icD);
    }

    public void icD() {
        setVisibility(8);
        this.pvs.removeCallbacksAndMessages(null);
    }

    public void pvs(final String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        this.pvs.removeCallbacksAndMessages(null);
        this.pvs.post(new AnonymousClass1(this, r4));
        this.pvs.postDelayed(new AnonymousClass2(this), 2000);
    }

    public void vG() {
        setVisibility(8);
        this.pvs.removeCallbacksAndMessages(null);
    }
}
