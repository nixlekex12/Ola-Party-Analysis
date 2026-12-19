package com.yy.hiyo.channel.creator.databinding;

import android.view.View;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Group;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class y implements androidx.viewbinding.a {

    @NonNull
    public final YYTextView A;

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final Group d;

    @NonNull
    public final Group f;

    @NonNull
    public final Space g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYEditText i;

    @NonNull
    public final RoundImageView j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final m l;

    @NonNull
    public final YYLinearLayout m;

    @NonNull
    public final RecycleImageView n;

    @NonNull
    public final YYLinearLayout o;

    @NonNull
    public final YYView p;

    @NonNull
    public final YYLinearLayout q;

    @NonNull
    public final SwitchMaterial r;

    @NonNull
    public final YYView s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final YYTextView u;

    @NonNull
    public final YYTextView v;

    @NonNull
    public final YYTextView w;

    @NonNull
    public final YYTextView x;

    @NonNull
    public final TextView y;

    @NonNull
    public final TextView z;

    private y(@NonNull YYConstraintLayout r3, @NonNull YYView r4, @NonNull YYTextView r5, @NonNull Group r6, @NonNull Group r7, @NonNull Space r8, @NonNull YYImageView r9, @NonNull YYEditText r10, @NonNull RoundImageView r11, @NonNull YYImageView r12, @NonNull m r13, @NonNull YYLinearLayout r14, @NonNull RecycleImageView r15, @NonNull YYLinearLayout r16, @NonNull YYView r17, @NonNull YYLinearLayout r18, @NonNull SwitchMaterial r19, @NonNull YYView r20, @NonNull YYTextView r21, @NonNull YYTextView r22, @NonNull YYTextView r23, @NonNull YYTextView r24, @NonNull YYTextView r25, @NonNull TextView r26, @NonNull TextView r27, @NonNull YYTextView r28) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
        this.n = r15;
        this.o = r16;
        this.p = r17;
        this.q = r18;
        this.r = r19;
        this.s = r20;
        this.t = r21;
        this.u = r22;
        this.v = r23;
        this.w = r24;
        this.x = r25;
        this.y = r26;
        this.z = r27;
        this.A = r28;
    }

    @NonNull
    public static y a(@NonNull View r30) {
        int r1 = R.id.cover_layout_bg;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r30, R.id.cover_layout_bg);
        if (r5 == null) goto L55;
        r1 = R.id.create_btn;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r30, R.id.create_btn);
        if (r6 == null) goto L55;
        r1 = R.id.group_select_cover_status;
        Group r7 = (Group) androidx.viewbinding.b.a(r30, R.id.group_select_cover_status);
        if (r7 == null) goto L55;
        r1 = R.id.group_select_finish_status;
        Group r8 = (Group) androidx.viewbinding.b.a(r30, R.id.group_select_finish_status);
        if (r8 == null) goto L55;
        r1 = R.id.guideline_input_et;
        Space r9 = (Space) androidx.viewbinding.b.a(r30, R.id.guideline_input_et);
        if (r9 == null) goto L55;
        r1 = R.id.icon_back_iv;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r30, R.id.icon_back_iv);
        if (r10 == null) goto L55;
        r1 = R.id.input_et;
        YYEditText r11 = (YYEditText) androidx.viewbinding.b.a(r30, R.id.input_et);
        if (r11 == null) goto L55;
        r1 = R.id.iv_select_cover;
        RoundImageView r12 = (RoundImageView) androidx.viewbinding.b.a(r30, R.id.iv_select_cover);
        if (r12 == null) goto L55;
        r1 = R.id.iv_upload_icon;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r30, R.id.iv_upload_icon);
        if (r13 == null) goto L55;
        r1 = R.id.levelGate;
        View r2 = androidx.viewbinding.b.a(r30, R.id.levelGate);
        if (r2 == null) goto L55;
        m r14 = m.a(r2);
        r1 = R.id.ll_type;
        YYLinearLayout r15 = (YYLinearLayout) androidx.viewbinding.b.a(r30, R.id.ll_type);
        if (r15 == null) goto L55;
        r1 = R.id.rv_type;
        RecycleImageView r16 = (RecycleImageView) androidx.viewbinding.b.a(r30, R.id.rv_type);
        if (r16 == null) goto L55;
        r1 = R.id.select_classification;
        YYLinearLayout r17 = (YYLinearLayout) androidx.viewbinding.b.a(r30, R.id.select_classification);
        if (r17 == null) goto L55;
        r1 = R.id.select_cover_finish_bg;
        YYView r18 = (YYView) androidx.viewbinding.b.a(r30, R.id.select_cover_finish_bg);
        if (r18 == null) goto L55;
        r1 = R.id.select_entry_condition;
        YYLinearLayout r19 = (YYLinearLayout) androidx.viewbinding.b.a(r30, R.id.select_entry_condition);
        if (r19 == null) goto L55;
        r1 = R.id.switch_btn;
        SwitchMaterial r20 = (SwitchMaterial) androidx.viewbinding.b.a(r30, R.id.switch_btn);
        if (r20 == null) goto L55;
        r1 = R.id.topBarBg;
        YYView r21 = (YYView) androidx.viewbinding.b.a(r30, R.id.topBarBg);
        if (r21 == null) goto L55;
        r1 = R.id.tv_change_cover;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r30, R.id.tv_change_cover);
        if (r22 == null) goto L55;
        r1 = R.id.tv_change_cover_2;
        YYTextView r23 = (YYTextView) androidx.viewbinding.b.a(r30, R.id.tv_change_cover_2);
        if (r23 == null) goto L55;
        r1 = R.id.tv_classification;
        YYTextView r24 = (YYTextView) androidx.viewbinding.b.a(r30, R.id.tv_classification);
        if (r24 == null) goto L55;
        r1 = R.id.tv_classification_hint;
        YYTextView r25 = (YYTextView) androidx.viewbinding.b.a(r30, R.id.tv_classification_hint);
        if (r25 == null) goto L55;
        r1 = R.id.tv_condition;
        YYTextView r26 = (YYTextView) androidx.viewbinding.b.a(r30, R.id.tv_condition);
        if (r26 == null) goto L55;
        r1 = R.id.tv_desc;
        TextView r27 = (TextView) androidx.viewbinding.b.a(r30, R.id.tv_desc);
        if (r27 == null) goto L55;
        r1 = R.id.tv_title;
        TextView r28 = (TextView) androidx.viewbinding.b.a(r30, R.id.tv_title);
        if (r28 == null) goto L55;
        r1 = R.id.tv_type;
        YYTextView r29 = (YYTextView) androidx.viewbinding.b.a(r30, R.id.tv_type);
        if (r29 == null) goto L55;
        return new y((YYConstraintLayout) r30, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29);
    L55:
        throw new NullPointerException("Missing required view with ID: ".concat(r30.getResources().getResourceName(r1)));
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
