package com.bytedance.sdk.openadsdk.common;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.jlb;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Wyp extends Dialog {
    private static final String[] icD = null;
    private TextView Jd;
    private Button NB;
    private final Handler pvs;
    private ImageView sUS;
    private String vG;

    static {
        icD = new String[]{"SDK version", "App", "App version", "OS", "Device", "Creative info"};
    }

    public Wyp(@NonNull Context r2) {
        super(r2, uc.sUS(r2, "tt_privacy_dialog_theme_ad_report"));
        this.pvs = new Handler(Looper.getMainLooper());
        this.vG = "";
    }

    static /* synthetic */ TextView icD(Wyp r0) {
        return r0.Jd;
    }

    private void icD() {
        final String r2 = jlb.NB();
        final String r3 = jlb.yiw();
        final String r4 = "Android " + Build.VERSION.RELEASE;
        final String r5 = Build.BRAND + " " + Build.MODEL;
        this.NB.setOnClickListener(new AnonymousClass1(this, r2, r3, r4, r5));
        this.sUS.setOnClickListener(new AnonymousClass2(this));
    }

    private int pvs(float r2) {
        return Pj.icD(getContext(), r2);
    }

    private View pvs(Context r19) {
        PAGLinearLayout r2 = new PAGLinearLayout(r19);
        ViewGroup.LayoutParams r3 = new ViewGroup.LayoutParams(-1, -1);
        r2.setBackground(com.bytedance.sdk.openadsdk.utils.so.pvs(r19, "tt_ad_report_info_bg"));
        r2.setOrientation(1);
        r2.setLayoutParams(r3);
        PAGRelativeLayout r4 = new PAGRelativeLayout(r19);
        r4.setLayoutParams(new ViewGroup.LayoutParams(-1, pvs(44.0f)));
        PAGTextView r6 = new PAGTextView(r19);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(pvs(191.0f), pvs(24.0f));
        r8.addRule(13);
        r6.setGravity(17);
        r6.setText("Ad Report");
        r6.setTextColor(Color.parseColor("#161823"));
        r6.setTextSize(1, 17.0f);
        r6.setLayoutParams(r8);
        this.sUS = new PAGImageView(r19);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(pvs(40.0f), pvs(44.0f));
        r9.addRule(11);
        r9.addRule(15);
        r9.rightMargin = pvs(8.0f);
        this.sUS.setPadding(pvs(12.0f), pvs(14.0f), pvs(12.0f), pvs(14.0f));
        this.sUS.setImageResource(uc.Jd(r19, "tt_ad_xmark"));
        this.sUS.setLayoutParams(r9);
        View r7 = new View(r19);
        ViewGroup.LayoutParams r10 = new ViewGroup.LayoutParams(-1, pvs(0.5f));
        r7.setBackgroundColor(Color.parseColor("#1F161823"));
        r7.setLayoutParams(r10);
        ScrollView r11 = new ScrollView(r19);
        LinearLayout.LayoutParams r12 = new LinearLayout.LayoutParams(-1, 0);
        r12.leftMargin = pvs(16.0f);
        r12.rightMargin = pvs(16.0f);
        r12.weight = 1.0f;
        r12.setMarginStart(pvs(16.0f));
        r12.setMarginEnd(pvs(16.0f));
        r11.setLayoutParams(r12);
        PAGLinearLayout r13 = new PAGLinearLayout(r19);
        ViewGroup.LayoutParams r14 = new ViewGroup.LayoutParams(-1, -1);
        r13.setOrientation(1);
        r13.setLayoutParams(r14);
        String r5 = jlb.NB();
        String r15 = jlb.yiw();
        String r16 = "Android " + Build.VERSION.RELEASE;
        String r17 = Build.BRAND + " " + Build.MODEL;
        PAGLinearLayout r18 = pvs(r19, "SDK version", BuildConfig.VERSION_NAME);
        PAGLinearLayout r20 = pvs(r19, "App", r5);
        PAGLinearLayout r110 = pvs(r19, "App version", r15);
        PAGLinearLayout r111 = pvs(r19, "OS", r16);
        PAGLinearLayout r112 = pvs(r19, "Device", r17);
        PAGLinearLayout r113 = pvs(r19, "Creative info", "loading ...");
        PAGLinearLayout r114 = new PAGLinearLayout(r19);
        LinearLayout.LayoutParams r21 = new LinearLayout.LayoutParams(-1, pvs(76.0f));
        r114.setBackgroundColor(Color.parseColor("#ffffff"));
        r114.setLayoutParams(r21);
        this.NB = new Button(r19);
        LinearLayout.LayoutParams r22 = new LinearLayout.LayoutParams(-1, -1);
        int r115 = pvs(16.0f);
        r22.setMargins(r115, r115, r115, r115);
        this.NB.setBackground(com.bytedance.sdk.openadsdk.utils.so.pvs(r19, "tt_ad_report_info_button_bg"));
        this.NB.setText("copy all");
        this.NB.setTextColor(Color.parseColor("#333333"));
        this.NB.setTextSize(14.0f);
        this.NB.setLayoutParams(r22);
        r2.addView(r4);
        r4.addView(r6);
        r4.addView(this.sUS);
        r2.addView(r7);
        r2.addView(r11);
        r11.addView(r13);
        r13.addView(r18);
        r13.addView(r20);
        r13.addView(r110);
        r13.addView(r111);
        r13.addView(r112);
        r13.addView(r113);
        r2.addView(r114);
        r114.addView(this.NB);
        return r2;
    }

    private PAGLinearLayout pvs(Context r10, String r11, String r12) {
        PAGLinearLayout r0 = new PAGLinearLayout(r10);
        if (r11.equals("Creative info") == false) goto L5;
        int r3 = -2;
    L6:
        ViewGroup.LayoutParams r1 = new LinearLayout.LayoutParams(-1, r3);
        r0.setOrientation(1);
        r0.setPadding(0, pvs(16.0f), 0, pvs(16.0f));
        r0.setLayoutParams(r1);
        PAGTextView r2 = new PAGTextView(r10);
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(-2, -2);
        r6.bottomMargin = pvs(7.0f);
        r2.setIncludeFontPadding(false);
        r2.setText(r11);
        r2.setTextColor(Color.parseColor("#333333"));
        r2.setTextSize(16.0f);
        r2.setTypeface(Typeface.defaultFromStyle(1));
        r2.setLayoutParams(r6);
        r0.addView(r2);
        PAGTextView r4 = new PAGTextView(r10);
        if (r11.equals("Creative info") == false) goto L9;
        this.Jd = r4;
    L9:
        LinearLayout.LayoutParams r13 = new LinearLayout.LayoutParams(-2, -2);
        r4.setIncludeFontPadding(false);
        r4.setTextColor(Color.parseColor("#666666"));
        r4.setText(r12);
        r4.setTextSize(14.0f);
        r4.setLayoutParams(r13);
        r0.addView(r4);
        return r0;
    L5:
        r3 = pvs(74.0f);
        goto L6
    }

    static /* synthetic */ String pvs(Wyp r0) {
        return r0.vG;
    }

    static /* synthetic */ String[] pvs() {
        return icD;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle r7) {
        super.onCreate(r7);
        setContentView(pvs(getContext()), new ViewGroup.LayoutParams(Pj.vG(getContext()), (int) (((double) Pj.Jd(getContext())) * 0.9d)));
        icD();
        if (getWindow() == null) goto L6;
        getWindow().setGravity(80);
        return;
    }

    public void pvs(String r2) {
    L6:
        e = move-exception;
        Ju.pvs("TTPrivacyAdReportDialog", e.getMessage());
        return;
    L3:
        if (TextUtils.isEmpty(r2) == true) goto L11;
        this.vG = com.bytedance.sdk.component.utils.pvs.pvs(new JSONObject(r2)).toString();     // Catch: JSONException -> L6
        return;
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();     // Catch: Exception -> L4
        this.pvs.postDelayed(new AnonymousClass3(this), 1000);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        ApmHelper.reportCustomError("showPrivacyAdReportDialogError", "showPrivacyAdReportDialogError", e);
    }
}
