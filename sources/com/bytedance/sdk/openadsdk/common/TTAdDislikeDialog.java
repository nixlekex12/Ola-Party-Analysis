package com.bytedance.sdk.openadsdk.common;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.dislike.TTDislikeListView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class TTAdDislikeDialog extends PAGFrameLayout {
    private RelativeLayout Jd;
    private com.bytedance.sdk.openadsdk.dislike.NB Ju;
    private pvs Mxy;
    private View NB;
    private Context Wyp;
    private TTDislikeListView icD;
    private boolean kj;
    private View pvs;
    private String qh;
    private com.bytedance.sdk.openadsdk.dislike.vG.icD sUS;
    private cR so;
    private TTDislikeListView vG;
    private com.bytedance.sdk.openadsdk.dislike.vG.icD yiw;

    public interface pvs {
        void icD(View r1);

        void pvs(int r1, FilterWord r2);

        void pvs(View r1);
    }

    public TTAdDislikeDialog(@NonNull Context r2) {
        this(r2, null);
    }

    public TTAdDislikeDialog(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public TTAdDislikeDialog(@NonNull Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        pvs(r1, r2);
    }

    public TTAdDislikeDialog(@NonNull Context r2, @NonNull cR r3) {
        this(r2.getApplicationContext());
        this.Wyp = r2;
        this.so = r3;
        Jd();
    }

    private void Jd() {
        if (this.so != null) goto L5;
        return;
    L5:
        LayoutInflater r0 = LayoutInflater.from(getContext());
        com.bytedance.sdk.openadsdk.dislike.vG.icD r1 = new com.bytedance.sdk.openadsdk.dislike.vG.icD(r0, this.so.Ayu());
        this.sUS = r1;
        this.icD.setAdapter(r1);
        com.bytedance.sdk.openadsdk.dislike.vG.icD r2 = new com.bytedance.sdk.openadsdk.dislike.vG.icD(r0, new ArrayList());
        this.yiw = r2;
        r2.pvs(false);
        this.vG.setAdapter(this.yiw);
        this.icD.setMaterialMeta(this.so.HWd());
        this.vG.setMaterialMeta(this.so.HWd());
    }

    private void NB() {
        this.Jd = (RelativeLayout) this.pvs.findViewById(kj.VR);
        this.NB = this.pvs.findViewById(kj.gOj);
        PAGTextView r0 = (PAGTextView) this.pvs.findViewById(kj.Es);
        TextView r1 = (TextView) this.pvs.findViewById(kj.bGM);
        TextView r2 = (TextView) this.pvs.findViewById(kj.Uv);
        r1.setText(uc.pvs(getContext(), "tt_dislike_header_tv_back"));
        r2.setText(uc.pvs(getContext(), "tt_dislike_header_tv_title"));
        r1.setOnClickListener(new AnonymousClass2(this));
        if (r0 == null) goto L5;
        r0.setOnClickListener(new AnonymousClass3(this));
    L5:
        TTDislikeListView r3 = (TTDislikeListView) this.pvs.findViewById(kj.fl);
        this.icD = r3;
        r3.setOnItemClickListener(new AnonymousClass4(this));
        TTDislikeListView r4 = (TTDislikeListView) this.pvs.findViewById(kj.AMP);
        this.vG = r4;
        r4.setOnItemClickListener(new AnonymousClass5(this));
    }

    static /* synthetic */ pvs icD(TTAdDislikeDialog r0) {
        return r0.Mxy;
    }

    private void pvs(Context r3, AttributeSet r4) {
        setClickable(true);
        setOnClickListener(new AnonymousClass1(this));
        setBackgroundColor(Color.parseColor("#80000000"));
        this.pvs = new com.bytedance.sdk.openadsdk.dislike.Jd().pvs(r3);
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(-1, -2);
        r5.gravity = 17;
        r5.leftMargin = Pj.icD(getContext(), 20.0f);
        r5.rightMargin = Pj.icD(getContext(), 20.0f);
        this.pvs.setLayoutParams(r5);
        this.pvs.setClickable(true);
        NB();
        Jd();
    }

    private void pvs(FilterWord r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        com.bytedance.sdk.openadsdk.dislike.vG.icD r0 = this.yiw;
        if (r0 == null) goto L7;
        r0.pvs(r3.getOptions());
    L7:
        RelativeLayout r4 = this.Jd;
        if (r4 == null) goto L10;
        r4.setVisibility(0);
    L10:
        View r5 = this.NB;
        if (r5 == null) goto L13;
        r5.setVisibility(0);
    L13:
        TTDislikeListView r6 = this.icD;
        if (r6 == null) goto L16;
        r6.setVisibility(8);
    L16:
        TTDislikeListView r7 = this.vG;
        if (r7 == null) goto L20;
        r7.setVisibility(0);
        return;
    }

    static /* synthetic */ void pvs(TTAdDislikeDialog r0) {
        r0.sUS();
    }

    static /* synthetic */ void pvs(TTAdDislikeDialog r0, FilterWord r1) {
        r0.pvs(r1);
    }

    private void sUS() {
        RelativeLayout r0 = this.Jd;
        if (r0 == null) goto L5;
        r0.setVisibility(8);
    L5:
        View r1 = this.NB;
        if (r1 == null) goto L8;
        r1.setVisibility(8);
    L8:
        TTDislikeListView r2 = this.icD;
        if (r2 == null) goto L11;
        r2.setVisibility(0);
    L11:
        com.bytedance.sdk.openadsdk.dislike.vG.icD r3 = this.yiw;
        if (r3 == null) goto L14;
        r3.pvs();
    L14:
        TTDislikeListView r4 = this.vG;
        if (r4 == null) goto L18;
        r4.setVisibility(8);
        return;
    }

    static /* synthetic */ cR vG(TTAdDislikeDialog r0) {
        return r0.so;
    }

    private com.bytedance.sdk.openadsdk.dislike.NB.pvs yiw() {
        return new AnonymousClass6(this);
    }

    public void icD() {
        setVisibility(8);
        this.kj = false;
        pvs r0 = this.Mxy;
        if (r0 == null) goto L6;
        r0.icD(this);
        return;
    }

    public void pvs() {
        if (this.pvs.getParent() != null) goto L5;
        addView(this.pvs);
    L5:
        sUS();
        setVisibility(0);
        this.kj = true;
        pvs r0 = this.Mxy;
        if (r0 == null) goto L9;
        r0.pvs(this);
        return;
    }

    public void setCallback(pvs r1) {
        this.Mxy = r1;
    }

    public void setDislikeSource(String r2) {
        this.qh = r2;
        this.icD.setDislikeSource(r2);
        this.vG.setDislikeSource(this.qh);
    }

    public void vG() {
        Context r0 = this.Wyp;
        if ((r0 instanceof Activity) == true) goto L5;
        return;
    L5:
        boolean r1 = !((Activity) r0).isFinishing();
        com.bytedance.sdk.openadsdk.dislike.NB r2 = new com.bytedance.sdk.openadsdk.dislike.NB(this.Wyp);
        this.Ju = r2;
        r2.pvs(yiw());
        this.Ju.pvs(this.so.HWd(), this.so.wjr().toString());
        this.Ju.pvs(this.qh);
        if (r1 == true) goto L8;
        return;
    L8:
        if (this.Ju.isShowing() == true) goto L12;
        this.Ju.show();
        return;
    }
}
