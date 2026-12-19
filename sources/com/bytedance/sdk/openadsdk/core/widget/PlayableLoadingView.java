package com.bytedance.sdk.openadsdk.core.widget;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.so;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class PlayableLoadingView extends PAGFrameLayout {
    private long Jd;
    private long NB;
    private TextView icD;
    private PAGProgressBar pvs;
    private boolean sUS;
    private TextView vG;

    public PlayableLoadingView(@NonNull Context r1) {
        super(r1);
        setVisibility(8);
    }

    private void Jd() {
        if (this.sUS == false) goto L5;
        return;
    L5:
        this.sUS = true;
        setBackgroundColor(Color.parseColor("#0D1833"));
        setClickable(true);
        Context r1 = getContext();
        int r2 = Pj.icD(r1, 80.0f);
        int r3 = Pj.icD(r1, 10.0f);
        LinearLayout r4 = new LinearLayout(r1);
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(-2, -2);
        r5.gravity = 17;
        r4.setOrientation(1);
        r4.setLayoutParams(r5);
        ImageView r6 = new ImageView(r1);
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(r2, Pj.icD(r1, 53.0f));
        r8.gravity = 17;
        r6.setScaleType(ImageView.ScaleType.FIT_XY);
        r6.setBackgroundResource(uc.Jd(r1, "tt_pangle_logo_white"));
        r4.addView(r6, r8);
        LinearLayout r7 = new LinearLayout(r1);
        LinearLayout.LayoutParams r9 = new LinearLayout.LayoutParams(-2, -2);
        r9.topMargin = r3;
        r9.gravity = 17;
        r7.setOrientation(0);
        r7.setLayoutParams(r9);
        r4.addView(r7);
        this.pvs = new PAGProgressBar(r1, null, R.attr.progressBarStyleHorizontal);
        LinearLayout.LayoutParams r10 = new LinearLayout.LayoutParams(r2, Pj.icD(r1, 3.0f));
        r10.gravity = 17;
        this.pvs.setProgress(1);
        this.pvs.setProgressDrawable(so.pvs(r1, "tt_playable_progress_style"));
        this.pvs.setLayoutParams(r10);
        r7.addView(this.pvs);
        this.icD = new TextView(r1);
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams(-2, -2);
        r11.leftMargin = r3;
        this.icD.setGravity(16);
        int r12 = Color.parseColor("#EEEEEE");
        this.icD.setTextColor(r12);
        this.icD.setTextSize(12.0f);
        this.icD.setLayoutParams(r11);
        r7.addView(this.icD);
        int r13 = Pj.icD(r1, 24.0f);
        int r14 = Pj.icD(r1, 8.0f);
        TextView r15 = new TextView(r1);
        this.vG = r15;
        r15.setId(kj.sDK);
        LinearLayout.LayoutParams r16 = new LinearLayout.LayoutParams(-2, -2);
        r16.topMargin = Pj.icD(r1, 72.0f);
        r16.gravity = 17;
        this.vG.setBackground(so.pvs(r1, "tt_playable_btn_bk"));
        this.vG.setClickable(true);
        this.vG.setPadding(r13, r14, r13, r14);
        this.vG.setMaxLines(1);
        this.vG.setEllipsize(TextUtils.TruncateAt.END);
        this.vG.setTextColor(r12);
        this.vG.setTextSize(14.0f);
        this.vG.setText(uc.pvs(r1, "tt_try_now"));
        this.vG.setLayoutParams(r16);
        r4.addView(this.vG);
        addView(r4);
    }

    public long getDisplayDuration() {
        if (this.Jd != 0) goto L6;
        return 0;
    L6:
        if (this.NB != 0) goto L9;
        this.NB = SystemClock.elapsedRealtime();
    L9:
        return this.NB - this.Jd;
    }

    @Nullable
    public TextView getPlayView() {
        return this.vG;
    }

    public void icD() {
        if (isShown() == false) goto L5;
        return;
    L5:
        Jd();
        setVisibility(0);
        this.Jd = SystemClock.elapsedRealtime();
    }

    public void pvs() {
        setVisibility(8);
        if (this.Jd == 0) goto L6;
        this.NB = SystemClock.elapsedRealtime();
        return;
    }

    public void setProgress(int r5) {
        if (r5 >= 0) goto L6;
        r5 = 0;
    L6:
        if (r5 <= 100) goto L8;
        r5 = 100;
    L8:
        PAGProgressBar r1 = this.pvs;
        if (r1 == null) goto L11;
        r1.setProgress(r5);
    L11:
        TextView r2 = this.icD;
        if (r2 == null) goto L15;
        r2.setText(String.format(Locale.getDefault(), "%d%%", new Object[]{Integer.valueOf(r5)}));
        return;
    }

    public boolean vG() {
        if (this.Jd > 0) goto L5;
        return false;
    L5:
        if (this.NB <= 0) goto L10;
        return true;
    L10:
        return false;
    }
}
