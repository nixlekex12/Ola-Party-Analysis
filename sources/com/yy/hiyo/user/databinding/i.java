package com.yy.hiyo.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.user.profile.widget.TwoLinearTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYRelativeLayout b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final TwoLinearTextView i;

    @NonNull
    public final YYLinearLayout j;

    @NonNull
    public final YYLinearLayout k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYImageView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYConstraintLayout q;

    @NonNull
    public final YYRecyclerView r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final YYImageView t;

    @NonNull
    public final YYTextView u;

    @NonNull
    public final YYRelativeLayout v;

    @NonNull
    public final YYImageView w;

    @NonNull
    public final YYTextView x;

    @NonNull
    public final YYTextView y;

    private i(@NonNull YYLinearLayout r3, @NonNull YYRelativeLayout r4, @NonNull YYImageView r5, @NonNull YYLinearLayout r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull TwoLinearTextView r10, @NonNull YYLinearLayout r11, @NonNull YYLinearLayout r12, @NonNull YYTextView r13, @NonNull YYTextView r14, @NonNull YYTextView r15, @NonNull YYImageView r16, @NonNull YYTextView r17, @NonNull YYConstraintLayout r18, @NonNull YYRecyclerView r19, @NonNull YYTextView r20, @NonNull YYImageView r21, @NonNull YYTextView r22, @NonNull YYRelativeLayout r23, @NonNull YYImageView r24, @NonNull YYTextView r25, @NonNull YYTextView r26) {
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
    }

    @NonNull
    public static i a(@NonNull View r28) {
        int r1 = R.id.homeTownLayout;
        YYRelativeLayout r5 = (YYRelativeLayout) androidx.viewbinding.b.a(r28, R.id.homeTownLayout);
        if (r5 == null) goto L51;
        r1 = R.id.ivCityIcon;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r28, R.id.ivCityIcon);
        if (r6 == null) goto L51;
        r1 = R.id.labelLayout;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r28, R.id.labelLayout);
        if (r7 == null) goto L51;
        r1 = R.id.linearTextBirthday;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.linearTextBirthday);
        if (r8 == null) goto L51;
        r1 = R.id.linearTextConstellation;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.linearTextConstellation);
        if (r9 == null) goto L51;
        r1 = R.id.linearTextHome;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.linearTextHome);
        if (r10 == null) goto L51;
        r1 = R.id.linearTextId;
        TwoLinearTextView r11 = (TwoLinearTextView) androidx.viewbinding.b.a(r28, R.id.linearTextId);
        if (r11 == null) goto L51;
        r1 = R.id.lpm_birth_zodiac_layout;
        YYLinearLayout r12 = (YYLinearLayout) androidx.viewbinding.b.a(r28, R.id.lpm_birth_zodiac_layout);
        if (r12 == null) goto L51;
        r1 = R.id.lpm_gender_layout;
        YYLinearLayout r13 = (YYLinearLayout) androidx.viewbinding.b.a(r28, R.id.lpm_gender_layout);
        if (r13 == null) goto L51;
        r1 = R.id.lpm_no_gender_layout;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.lpm_no_gender_layout);
        if (r14 == null) goto L51;
        r1 = R.id.lpm_sex;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.lpm_sex);
        if (r15 == null) goto L51;
        r1 = R.id.noBirthdayLayout;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.noBirthdayLayout);
        if (r16 == null) goto L51;
        r1 = R.id.noSetBtn;
        YYImageView r17 = (YYImageView) androidx.viewbinding.b.a(r28, R.id.noSetBtn);
        if (r17 == null) goto L51;
        r1 = R.id.noSetCityLayout;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.noSetCityLayout);
        if (r18 == null) goto L51;
        r1 = R.id.noSetSignature;
        YYConstraintLayout r19 = (YYConstraintLayout) androidx.viewbinding.b.a(r28, R.id.noSetSignature);
        if (r19 == null) goto L51;
        r1 = R.id.rvLabel;
        YYRecyclerView r20 = (YYRecyclerView) androidx.viewbinding.b.a(r28, R.id.rvLabel);
        if (r20 == null) goto L51;
        r1 = R.id.tvAddBioTips;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.tvAddBioTips);
        if (r21 == null) goto L51;
        r1 = R.id.tvLabel;
        YYImageView r22 = (YYImageView) androidx.viewbinding.b.a(r28, R.id.tvLabel);
        if (r22 == null) goto L51;
        r1 = R.id.tv_label_guide;
        YYTextView r23 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.tv_label_guide);
        if (r23 == null) goto L51;
        r1 = R.id.tvPersonalSignature;
        YYRelativeLayout r24 = (YYRelativeLayout) androidx.viewbinding.b.a(r28, R.id.tvPersonalSignature);
        if (r24 == null) goto L51;
        r1 = R.id.tvSigIconLeft;
        YYImageView r25 = (YYImageView) androidx.viewbinding.b.a(r28, R.id.tvSigIconLeft);
        if (r25 == null) goto L51;
        r1 = R.id.tvSignature;
        YYTextView r26 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.tvSignature);
        if (r26 == null) goto L51;
        r1 = R.id.viewMore;
        YYTextView r27 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.viewMore);
        if (r27 == null) goto L51;
        return new i((YYLinearLayout) r28, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27);
    L51:
        throw new NullPointerException("Missing required view with ID: ".concat(r28.getResources().getResourceName(r1)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_personal_message_v2, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
