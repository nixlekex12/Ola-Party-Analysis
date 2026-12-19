package com.bytedance.sdk.openadsdk.dislike;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.customview.PAGEditText;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.so;

/* JADX INFO: loaded from: classes2.dex */
public class NB extends Dialog {
    private PAGTextView Jd;
    private String Mxy;
    private PAGTextView NB;
    private pvs icD;
    private PAGLinearLayout pvs;
    private PAGImageView sUS;
    private String so;
    private PAGEditText vG;
    private String yiw;

    public interface pvs {
        void icD();

        void pvs();

        void pvs(int r1, FilterWord r2);

        void vG();
    }

    public NB(@NonNull Context r2) {
        super(r2, uc.sUS(r2, "tt_quick_option_dialog"));
        setCanceledOnTouchOutside(false);
    }

    static /* synthetic */ String Jd(NB r0) {
        return r0.Mxy;
    }

    private void Jd() {
        setOnCancelListener(new AnonymousClass5(this));
    }

    static /* synthetic */ pvs NB(NB r0) {
        return r0.icD;
    }

    static /* synthetic */ String icD(NB r0) {
        return r0.yiw;
    }

    static /* synthetic */ PAGEditText pvs(NB r0) {
        return r0.vG;
    }

    private PAGLinearLayout pvs(Context r14) {
        PAGLinearLayout r0 = new PAGLinearLayout(r14);
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        r0.setOrientation(1);
        r0.setBackground(so.pvs(r14, "tt_dislike_dialog_bg"));
        PAGRelativeLayout r4 = new PAGRelativeLayout(r14);
        r4.setLayoutParams(new LinearLayout.LayoutParams(-1, Pj.icD(r14, 48.0f)));
        this.sUS = new PAGImageView(r14);
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(-2, -2);
        r5.addRule(16);
        r5.topMargin = Pj.icD(r14, 12.0f);
        r5.leftMargin = Pj.icD(r14, 12.0f);
        this.sUS.setLayoutParams(r5);
        this.sUS.setClickable(true);
        this.sUS.setFocusable(true);
        this.sUS.setImageDrawable(so.pvs(r14, "tt_titlebar_close_seletor"));
        PAGTextView r6 = new PAGTextView(r14);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-1, -2);
        r8.addRule(16);
        r8.topMargin = Pj.icD(r14, 12.0f);
        r6.setLayoutParams(r8);
        r6.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        r6.setGravity(17);
        r6.setSingleLine(true);
        r6.setText(uc.pvs(r14, "tt_display_error"));
        r6.setTextColor(Color.parseColor("#161823"));
        r6.setTextSize(15.0f);
        r6.setTypeface(Typeface.defaultFromStyle(0));
        this.NB = new PAGTextView(r14);
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(-2, -2);
        r11.addRule(11);
        r11.addRule(16);
        r11.topMargin = Pj.icD(r14, 12.0f);
        r11.leftMargin = Pj.icD(r14, 5.0f);
        r11.rightMargin = Pj.icD(r14, 12.0f);
        this.NB.setLayoutParams(r11);
        this.NB.setPadding(0, 0, Pj.icD(r14, 12.0f), 0);
        this.NB.setTextSize(14.0f);
        this.NB.setTextColor(-7829368);
        this.NB.setClickable(false);
        this.NB.setVisibility(0);
        this.NB.setGravity(5);
        this.NB.setSingleLine(true);
        this.NB.setText(uc.pvs(r14, "tt_suggestion_commit"));
        View r1 = new View(r14);
        r1.setLayoutParams(new LinearLayout.LayoutParams(-1, Pj.icD(r14, 0.5f)));
        r1.setBackgroundColor(Color.parseColor("#0F161823"));
        PAGLinearLayout r7 = new PAGLinearLayout(r14);
        r7.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        r7.setOrientation(0);
        this.vG = new PAGEditText(r14);
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(0, -2);
        r2.weight = 15.0f;
        r2.leftMargin = Pj.icD(r14, 12.0f);
        r2.topMargin = Pj.icD(r14, 11.5f);
        this.vG.setLayoutParams(r2);
        this.vG.setLines(7);
        this.vG.setHint(uc.pvs(r14, "tt_suggestion_description"));
        this.vG.setGravity(3);
        this.vG.setTextSize(15.0f);
        this.vG.setTextColor(Color.parseColor("#161823"));
        this.vG.setHintTextColor(Color.parseColor("#57161823"));
        this.vG.setBackground(null);
        this.vG.setImeOptions(268435456);
        this.Jd = new PAGTextView(r14);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(0, -2);
        r3.weight = 1.0f;
        r3.rightMargin = Pj.icD(r14, 12.0f);
        r3.bottomMargin = Pj.icD(r14, 6.0f);
        r3.gravity = 80;
        this.Jd.setLayoutParams(r3);
        this.Jd.setText("0");
        this.Jd.setGravity(5);
        this.Jd.setTextColor(Color.parseColor("#BF161823"));
        this.Jd.setHintTextColor(Color.parseColor("#57161823"));
        this.Jd.setTextSize(12.0f);
        r0.addView(r4);
        r0.addView(r1);
        r0.addView(r7);
        r4.addView(this.sUS);
        r4.addView(r6);
        r4.addView(this.NB);
        r7.addView(this.vG);
        r7.addView(this.Jd);
        return r0;
    }

    private void pvs(View r2) {
        pvs(this.vG);
        this.NB.setOnClickListener(new AnonymousClass1(this));
        this.sUS.setOnClickListener(new AnonymousClass2(this));
        this.vG.addTextChangedListener(new AnonymousClass3(this));
    }

    public static void pvs(EditText r3) {
        r3.setFilters(new InputFilter[]{new AnonymousClass4(), new InputFilter.LengthFilter(500)});
    }

    static /* synthetic */ PAGTextView sUS(NB r0) {
        return r0.Jd;
    }

    static /* synthetic */ String vG(NB r0) {
        return r0.so;
    }

    private void vG() {
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        Window r0 = getWindow();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getDecorView() == null) goto L7;
        r0.getDecorView().setPadding(0, 0, 0, 0);
    L7:
        WindowManager.LayoutParams r1 = r0.getAttributes();
        r1.width = -1;
        r1.height = -2;
        r0.setAttributes(r1);
        r0.setGravity(80);
    }

    static /* synthetic */ PAGTextView yiw(NB r0) {
        return r0.NB;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        icD();
        super.dismiss();
    }

    public void icD() {
        PAGEditText r0 = this.vG;
        if (r0 != null) goto L5;
        return;
    L5:
        InputMethodManager r1 = (InputMethodManager) r0.getContext().getSystemService("input_method");
        if (r1 == null) goto L9;
        r1.hideSoftInputFromWindow(this.pvs.getWindowToken(), 0);
        return;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle r1) {
        super.onCreate(r1);
        PAGLinearLayout r2 = pvs(mnm.pvs());
        this.pvs = r2;
        setContentView(r2);
        pvs(this.pvs);
        vG();
        pvs();
        Jd();
    }

    public void pvs() {
        PAGEditText r0 = this.vG;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.requestFocus();
        Window r1 = getWindow();
        if (r1 == null) goto L9;
        r1.setSoftInputMode(5);
        return;
    }

    public void pvs(pvs r1) {
        this.icD = r1;
    }

    public void pvs(String r1) {
        this.Mxy = r1;
    }

    public void pvs(String r1, String r2) {
        this.yiw = r1;
        this.so = r2;
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        pvs r0 = this.icD;
        if (r0 == null) goto L6;
        r0.pvs();
        return;
    }
}
