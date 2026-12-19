package com.bytedance.sdk.openadsdk.core.widget;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.customview.PAGButton;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.so;

/* JADX INFO: loaded from: classes2.dex */
public class pvs extends Dialog {
    private boolean IP;
    private PAGTextView Jd;
    private int Ju;
    private String Mxy;
    private PAGButton NB;
    private String Wyp;
    private PAGImageView icD;
    private String kj;
    public InterfaceC0250pvs pvs;
    private String qh;
    private PAGButton sUS;
    private final Context so;
    private PAGTextView vG;
    private View yiw;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.pvs$pvs, reason: collision with other inner class name */
    public interface InterfaceC0250pvs {
        void icD();

        void pvs();
    }

    public pvs(Context r2) {
        super(r2, uc.sUS(r2, "tt_custom_dialog"));
        this.Ju = -1;
        this.IP = false;
        this.so = r2;
    }

    private void icD() {
        if (TextUtils.isEmpty(this.Wyp) == true) goto L5;
        this.vG.setText(this.Wyp);
        this.vG.setVisibility(0);
    L7:
        if (TextUtils.isEmpty(this.Mxy) == true) goto L10;
        this.Jd.setText(this.Mxy);
    L10:
        if (TextUtils.isEmpty(this.qh) == true) goto L12;
        PAGButton r0 = this.sUS;
        String r3 = this.qh;
    L13:
        r0.setText(r3);
        if (TextUtils.isEmpty(this.kj) == true) goto L16;
        PAGButton r1 = this.NB;
        String r4 = this.kj;
    L17:
        r1.setText(r4);
        int r2 = this.Ju;
        if (r2 == (-1)) goto L20;
        this.icD.setImageResource(r2);
        this.icD.setVisibility(0);
    L22:
        if (this.IP == false) goto L25;
        this.yiw.setVisibility(8);
        this.NB.setVisibility(8);
        return;
    L25:
        this.NB.setVisibility(0);
        this.yiw.setVisibility(0);
        return;
    L20:
        this.icD.setVisibility(8);
        goto L22
    L16:
        r1 = this.NB;
        r4 = uc.pvs(mnm.pvs(), "tt_negtive_txt");
        goto L17
    L12:
        r0 = this.sUS;
        r3 = uc.pvs(mnm.pvs(), "tt_postive_txt");
        goto L13
    L5:
        this.vG.setVisibility(8);
        goto L7
    }

    private int pvs(float r2) {
        return Pj.icD(getContext(), r2);
    }

    private View pvs(Context r17) {
        PAGRelativeLayout r2 = new PAGRelativeLayout(r17);
        r2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        PAGLinearLayout r3 = new PAGLinearLayout(r17);
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(-1, -2);
        r5.addRule(13);
        r3.setMinimumWidth(pvs(260.0f));
        r3.setPadding(0, pvs(32.0f), 0, 0);
        r3.setBackground(so.pvs(r17, "tt_custom_dialog_bg"));
        r3.setOrientation(1);
        r3.setLayoutParams(r5);
        this.vG = new PAGTextView(r17);
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(-2, -2);
        r6.gravity = 17;
        r6.leftMargin = pvs(16.0f);
        r6.rightMargin = pvs(16.0f);
        r6.bottomMargin = pvs(16.0f);
        this.vG.setGravity(17);
        this.vG.setVisibility(0);
        this.vG.setTextColor(Color.parseColor("#333333"));
        this.vG.setTextSize(18.0f);
        this.vG.setLayoutParams(r6);
        this.icD = new PAGImageView(r17);
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-2, -2);
        r7.gravity = 17;
        r7.leftMargin = pvs(16.0f);
        r7.rightMargin = pvs(16.0f);
        r7.bottomMargin = pvs(10.0f);
        this.icD.setMaxHeight(pvs(150.0f));
        this.icD.setMaxWidth(pvs(150.0f));
        this.icD.setVisibility(0);
        this.icD.setLayoutParams(r7);
        this.Jd = new PAGTextView(r17);
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(-1, -2);
        r8.leftMargin = pvs(20.0f);
        r8.rightMargin = pvs(20.0f);
        this.Jd.setGravity(17);
        this.Jd.setLineSpacing(pvs(3.0f), 1.2f);
        this.Jd.setTextSize(18.0f);
        this.Jd.setTextColor(Color.parseColor("#000000"));
        this.Jd.setLayoutParams(r8);
        View r9 = new View(r17);
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams(-1, 1);
        r11.topMargin = pvs(32.0f);
        r9.setBackgroundColor(Color.parseColor("#E4E4E4"));
        r9.setLayoutParams(r11);
        PAGLinearLayout r12 = new PAGLinearLayout(r17);
        LinearLayout.LayoutParams r13 = new LinearLayout.LayoutParams(-1, -2);
        r12.setOrientation(0);
        r12.setLayoutParams(r13);
        PAGButton r14 = new PAGButton(r17);
        this.NB = r14;
        r14.setId(520093718);
        LinearLayout.LayoutParams r15 = new LinearLayout.LayoutParams(0, -2);
        r15.leftMargin = pvs(10.0f);
        r15.weight = 1.0f;
        this.NB.setPadding(0, pvs(16.0f), 0, pvs(16.0f));
        this.NB.setBackground(null);
        this.NB.setGravity(17);
        this.NB.setSingleLine(true);
        this.NB.setTextColor(Color.parseColor("#999999"));
        this.NB.setTextSize(16.0f);
        this.NB.setLayoutParams(r15);
        this.yiw = new View(r17);
        LinearLayout.LayoutParams r10 = new LinearLayout.LayoutParams(1, -1);
        this.yiw.setBackgroundColor(Color.parseColor("#E4E4E4"));
        this.yiw.setLayoutParams(r10);
        this.sUS = new PAGButton(r17);
        this.NB.setId(520093719);
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(0, -2);
        r1.rightMargin = pvs(10.0f);
        r1.weight = 1.0f;
        this.sUS.setPadding(0, pvs(16.0f), 0, pvs(16.0f));
        this.sUS.setBackground(null);
        this.sUS.setGravity(17);
        this.sUS.setSingleLine(true);
        this.sUS.setTextColor(Color.parseColor("#38ADFF"));
        this.sUS.setTextSize(16.0f);
        this.sUS.setLayoutParams(r1);
        r2.addView(r3);
        r3.addView(this.vG);
        r3.addView(this.icD);
        r3.addView(this.Jd);
        r3.addView(r9);
        r3.addView(r12);
        r12.addView(this.NB);
        r12.addView(this.yiw);
        r12.addView(this.sUS);
        return r2;
    }

    private void pvs() {
        this.sUS.setOnClickListener(new AnonymousClass1(this));
        this.NB.setOnClickListener(new AnonymousClass2(this));
    }

    public pvs icD(String r1) {
        this.qh = r1;
        return this;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle r1) {
        super.onCreate(r1);
        setContentView(pvs(this.so));
        setCanceledOnTouchOutside(false);
        icD();
        pvs();
    }

    public pvs pvs(InterfaceC0250pvs r1) {
        this.pvs = r1;
        return this;
    }

    public pvs pvs(String r1) {
        this.Mxy = r1;
        return this;
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        icD();
    }

    public pvs vG(String r1) {
        this.kj = r1;
        return this;
    }
}
