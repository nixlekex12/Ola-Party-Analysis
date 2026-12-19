package com.yy.hiyo.channel.creator.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Group;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.SwitchButton;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final SwitchButton g;

    @NonNull
    public final Group h;

    @NonNull
    public final Group i;

    @NonNull
    public final YYConstraintLayout j;

    @NonNull
    public final YYConstraintLayout k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final YYTextView t;

    private m(@NonNull YYConstraintLayout r3, @NonNull YYView r4, @NonNull YYView r5, @NonNull YYView r6, @NonNull YYView r7, @NonNull SwitchButton r8, @NonNull Group r9, @NonNull Group r10, @NonNull YYConstraintLayout r11, @NonNull YYConstraintLayout r12, @NonNull YYTextView r13, @NonNull YYTextView r14, @NonNull YYTextView r15, @NonNull YYTextView r16, @NonNull YYTextView r17, @NonNull YYTextView r18, @NonNull YYTextView r19, @NonNull YYTextView r20, @NonNull YYTextView r21) {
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
    }

    @NonNull
    public static m a(@NonNull View r23) {
        int r1 = R.id.bg_active_day;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r23, R.id.bg_active_day);
        if (r5 == null) goto L39;
        r1 = R.id.bg_active_mic;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r23, R.id.bg_active_mic);
        if (r6 == null) goto L39;
        r1 = R.id.bg_duration;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r23, R.id.bg_duration);
        if (r7 == null) goto L39;
        r1 = R.id.bg_weath;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r23, R.id.bg_weath);
        if (r8 == null) goto L39;
        r1 = R.id.familySwitch;
        SwitchButton r9 = (SwitchButton) androidx.viewbinding.b.a(r23, R.id.familySwitch);
        if (r9 == null) goto L39;
        r1 = R.id.gp_durtaion;
        Group r10 = (Group) androidx.viewbinding.b.a(r23, R.id.gp_durtaion);
        if (r10 == null) goto L39;
        r1 = R.id.gp_weath;
        Group r11 = (Group) androidx.viewbinding.b.a(r23, R.id.gp_weath);
        if (r11 == null) goto L39;
        r1 = R.id.layoutFamilySwitch;
        YYConstraintLayout r12 = (YYConstraintLayout) androidx.viewbinding.b.a(r23, R.id.layoutFamilySwitch);
        if (r12 == null) goto L39;
        YYConstraintLayout r13 = (YYConstraintLayout) r23;
        r1 = R.id.tv_active_day;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tv_active_day);
        if (r14 == null) goto L39;
        r1 = R.id.tv_active_mic;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tv_active_mic);
        if (r15 == null) goto L39;
        r1 = R.id.tv_duration;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tv_duration);
        if (r16 == null) goto L39;
        r1 = R.id.tv_tip_active_day;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tv_tip_active_day);
        if (r17 == null) goto L39;
        r1 = R.id.tv_tip_active_mic;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tv_tip_active_mic);
        if (r18 == null) goto L39;
        r1 = R.id.tv_tip_duration;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tv_tip_duration);
        if (r19 == null) goto L39;
        r1 = R.id.tv_tip_family_setting_long;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tv_tip_family_setting_long);
        if (r20 == null) goto L39;
        r1 = R.id.tv_tip_weath;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tv_tip_weath);
        if (r21 == null) goto L39;
        r1 = R.id.tv_weath;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r23, R.id.tv_weath);
        if (r22 == null) goto L39;
        return new m(r13, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
    L39:
        throw new NullPointerException("Missing required view with ID: ".concat(r23.getResources().getResourceName(r1)));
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
