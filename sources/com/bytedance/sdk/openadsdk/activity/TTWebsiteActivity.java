package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.common.Wyp;
import com.bytedance.sdk.openadsdk.core.Ju;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.gA;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.so;
import java.net.URLEncoder;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class TTWebsiteActivity extends TTBaseActivity {
    private Wyp icD;
    private String pvs;
    private WebView vG;

    public TTWebsiteActivity() {
    }

    static /* synthetic */ Wyp icD(TTWebsiteActivity r0) {
        return r0.icD;
    }

    static /* synthetic */ WebView pvs(TTWebsiteActivity r0) {
        return r0.vG;
    }

    static /* synthetic */ Wyp pvs(TTWebsiteActivity r0, Wyp r1) {
        r0.icD = r1;
        return r1;
    }

    public static void pvs(Context r3, cR r4, String r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(System.currentTimeMillis(), r4, r5, "open_policy");
        if (TextUtils.isEmpty(mnm.Jd().gSd()) == true) goto L11;
        Intent r6 = new Intent(r3, TTWebsiteActivity.class);
        if (r4 == null) goto L9;
        r6.putExtra("_extra_meta", r4.pR().toString());
        r6.putExtra("_extra_glo_d", r4.ekB());
    L9:
        com.bytedance.sdk.component.utils.icD.pvs(r3, r6, null);
        return;
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle r21) {
        super.onCreate(r21);
        mnm.pvs(getApplicationContext());
        if (Ju.NB() == true) goto L6;
        finish();
        return;
    L6:
        final String r0 = getIntent().getStringExtra("_extra_meta");
        String r2 = getIntent().getStringExtra("_extra_glo_d");
        PAGLinearLayout r3 = new PAGLinearLayout(this);
        r3.setBackgroundColor(-1);
        r3.setId(520093726);
        r3.setOrientation(1);
        r3.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        setContentView(r3);     // Catch: Throwable -> L34
        int r6 = Pj.icD(this, 5.0f);
        int r7 = Pj.icD(this, 8.0f);
        int r8 = Pj.icD(this, 10.0f);
        int r9 = Pj.icD(this, 12.0f);
        int r10 = Pj.icD(this, 14.0f);
        int r11 = Pj.icD(this, 20.0f);
        int r12 = Pj.icD(this, 24.0f);
        int r13 = Pj.icD(this, 40.0f);
        int r14 = Pj.icD(this, 44.0f);
        int r15 = Pj.icD(this, 191.0f);
        PAGRelativeLayout r5 = new PAGRelativeLayout(this);
        r5.setGravity(15);
        r5.setLayoutParams(new LinearLayout.LayoutParams(-1, r14));
        PAGImageView r4 = new PAGImageView(this);
        r4.setId(520093720);
        RelativeLayout.LayoutParams r16 = new RelativeLayout.LayoutParams(r13, r14);
        r16.setMarginStart(r7);
        r4.setLayoutParams(r16);
        r4.setClickable(true);
        r4.setFocusable(true);
        r4.setPadding(r10, r9, r10, r9);
        r4.setImageDrawable(uc.vG(this, "tt_ad_arrow_backward_wrapper"));
        final PAGImageView r17 = new PAGImageView(this);
        r17.setId(520093716);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(r13, r14);
        r1.addRule(17, 520093720);
        r17.setLayoutParams(r1);
        r17.setClickable(true);
        r17.setFocusable(true);
        r17.setPadding(r9, r10, r9, r10);
        r17.setImageDrawable(uc.vG(this, "tt_ad_xmark"));
        PAGTextView r18 = new PAGTextView(this);
        r18.setId(kj.FFl);
        RelativeLayout.LayoutParams r19 = new RelativeLayout.LayoutParams(r15, r12);
        r19.setMarginStart(r6);
        r19.addRule(15);
        r19.addRule(16, 520093741);
        r19.addRule(17, 520093716);
        r18.setLayoutParams(r19);
        r18.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        r18.setGravity(17);
        r18.setSingleLine(true);
        r18.setTextColor(Color.parseColor("#222222"));
        r18.setTextSize(17.0f);
        PAGImageView r20 = new PAGImageView(this);
        r20.setId(520093741);
        RelativeLayout.LayoutParams r22 = new RelativeLayout.LayoutParams(r13, r14);
        r22.addRule(16, 520093742);
        r20.setLayoutParams(r22);
        r20.setPadding(r8, r9, r8, r9);
        r20.setImageDrawable(uc.vG(this, "tt_ad_link"));
        PAGImageView r23 = new PAGImageView(this);
        r23.setId(520093742);
        RelativeLayout.LayoutParams r24 = new RelativeLayout.LayoutParams(r13, r14);
        r24.addRule(21);
        r24.setMarginEnd(r7);
        r23.setLayoutParams(r24);
        r23.setPadding(r9, r11, r9, r11);
        r23.setImageDrawable(uc.vG(this, "tt_ad_threedots"));
        final PAGProgressBar r25 = new PAGProgressBar(this, null, R.style.Widget.ProgressBar.Horizontal);
        r25.setId(520093743);
        RelativeLayout.LayoutParams r26 = new RelativeLayout.LayoutParams(-1, Pj.icD(this, 2.0f));
        r26.addRule(12);
        r25.setLayoutParams(r26);
        r25.setProgress(1);
        r25.setProgressDrawable(so.pvs(this, "tt_privacy_progress_style"));
        View r27 = new View(this);
        RelativeLayout.LayoutParams r28 = new RelativeLayout.LayoutParams(-1, Pj.icD(this, 1.0f));
        r28.addRule(12);
        r27.setLayoutParams(r28);
        r5.addView(r4);
        r5.addView(r17);
        r5.addView(r18);
        r5.addView(r20);
        r5.addView(r23);
        r5.addView(r25);
        r5.addView(r27);
        r3.addView(r5);
        WebView r29 = new WebView(this);     // Catch: Exception -> L31
        this.vG = r29;     // Catch: Exception -> L31
        r29.setBackgroundColor(-1);     // Catch: Exception -> L31
        r3.addView(this.vG, new ViewGroup.LayoutParams(-1, -1));     // Catch: Exception -> L31
        r4.setOnClickListener(new AnonymousClass1(this));
        r17.setOnClickListener(new AnonymousClass2(this));
        r17.setVisibility(4);
        r17.setClickable(false);
        r18.setText(uc.pvs(this, "tt_privacy_title"));
        r20.setOnClickListener(new AnonymousClass3(this));
        r23.setOnClickListener(new AnonymousClass4(this, r0));
        if (mnm.Jd() == null) goto L20;
        this.pvs = mnm.Jd().gSd();
        if (TextUtils.isEmpty(r2) == true) goto L20;
        String r30 = URLEncoder.encode(r2);
        if (this.pvs.contains("?") == false) goto L17;
        StringBuilder r31 = new StringBuilder();
        r31.append(this.pvs);
        String r32 = "&gdid_encrypted=";
    L18:
        r31.append(r32);
        r31.append(r30);
        this.pvs = r31.toString();
        goto L20
    L17:
        r31 = new StringBuilder();
        r31.append(this.pvs);
        r32 = "?gdid_encrypted=";
    L20:
        if (this.pvs == null) goto L29;
        WebSettings r33 = this.vG.getSettings();
        r33.setMixedContentMode(0);
        r33.setJavaScriptEnabled(true);     // Catch: Throwable -> L36
        r33.setDomStorageEnabled(true);     // Catch: Throwable -> L36
        r33.setSavePassword(false);     // Catch: Throwable -> L36
        r33.setAllowFileAccess(false);     // Catch: Throwable -> L36
    L23:
        HashMap r34 = new HashMap();
        r34.put("Referer", "https://www.pangleglobal.com/");
        this.vG.loadUrl(this.pvs, r34);     // Catch: Throwable -> L26
    L27:
        this.vG.setWebChromeClient(new AnonymousClass5(this, r25, r17));
        this.vG.setWebViewClient(new AnonymousClass6(this));
        com.bytedance.sdk.openadsdk.core.widget.pvs.vG.icD(this.vG);
        return;
    L26:
        this.vG.loadUrl(this.pvs);
        goto L27
    L29:
        finish();
        return;
    L31:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.TTWebsiteActivity", "onCreate: ", e);
        finish();
        return;
    L34:
        finish();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        gA.pvs(this.vG);
    }
}
