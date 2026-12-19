package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.SwitchButton;

/* JADX INFO: loaded from: classes7.dex */
public final class g3 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final SwitchButton b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYConstraintLayout h;

    @NonNull
    public final YYConstraintLayout i;

    @NonNull
    public final YYConstraintLayout j;

    @NonNull
    public final YYRelativeLayout k;

    @NonNull
    public final YYRelativeLayout l;

    @NonNull
    public final SimpleTitleBar m;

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

    private g3(@NonNull YYConstraintLayout r3, @NonNull SwitchButton r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYImageView r8, @NonNull YYConstraintLayout r9, @NonNull YYConstraintLayout r10, @NonNull YYConstraintLayout r11, @NonNull YYRelativeLayout r12, @NonNull YYRelativeLayout r13, @NonNull SimpleTitleBar r14, @NonNull YYTextView r15, @NonNull YYTextView r16, @NonNull YYTextView r17, @NonNull YYTextView r18, @NonNull YYTextView r19) {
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
    }

    @NonNull
    public static g3 a(@NonNull View r21) {
        int r1 = R.id.familySwitch;
        SwitchButton r5 = (SwitchButton) androidx.viewbinding.b.a(r21, R.id.familySwitch);
        if (r5 == null) goto L37;
        r1 = R.id.imgDaysArrow;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r21, R.id.imgDaysArrow);
        if (r6 == null) goto L37;
        r1 = R.id.imgDurationArrow;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r21, R.id.imgDurationArrow);
        if (r7 == null) goto L37;
        r1 = R.id.imgMicArrow;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r21, R.id.imgMicArrow);
        if (r8 == null) goto L37;
        r1 = R.id.imgWeathArrow;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r21, R.id.imgWeathArrow);
        if (r9 == null) goto L37;
        r1 = R.id.layoutChannelDays;
        YYConstraintLayout r10 = (YYConstraintLayout) androidx.viewbinding.b.a(r21, R.id.layoutChannelDays);
        if (r10 == null) goto L37;
        r1 = R.id.layoutChannelDuration;
        YYConstraintLayout r11 = (YYConstraintLayout) androidx.viewbinding.b.a(r21, R.id.layoutChannelDuration);
        if (r11 == null) goto L37;
        r1 = R.id.layoutChannelMic;
        YYConstraintLayout r12 = (YYConstraintLayout) androidx.viewbinding.b.a(r21, R.id.layoutChannelMic);
        if (r12 == null) goto L37;
        r1 = R.id.layoutFamilySwitch;
        YYRelativeLayout r13 = (YYRelativeLayout) androidx.viewbinding.b.a(r21, R.id.layoutFamilySwitch);
        if (r13 == null) goto L37;
        r1 = R.id.layoutWeathLv;
        YYRelativeLayout r14 = (YYRelativeLayout) androidx.viewbinding.b.a(r21, R.id.layoutWeathLv);
        if (r14 == null) goto L37;
        r1 = R.id.title_bar;
        SimpleTitleBar r15 = (SimpleTitleBar) androidx.viewbinding.b.a(r21, R.id.title_bar);
        if (r15 == null) goto L37;
        r1 = R.id.tv_days;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.tv_days);
        if (r16 == null) goto L37;
        r1 = R.id.tv_duration;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.tv_duration);
        if (r17 == null) goto L37;
        r1 = R.id.tv_mic;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.tv_mic);
        if (r18 == null) goto L37;
        r1 = R.id.tv_tip_family_setting_long;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.tv_tip_family_setting_long);
        if (r19 == null) goto L37;
        r1 = R.id.tv_weathLv;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.tv_weathLv);
        if (r20 == null) goto L37;
        return new g3((YYConstraintLayout) r21, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20);
    L37:
        throw new NullPointerException("Missing required view with ID: ".concat(r21.getResources().getResourceName(r1)));
    }

    @NonNull
    public static g3 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_family_setting, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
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
