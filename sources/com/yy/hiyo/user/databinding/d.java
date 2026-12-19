package com.yy.hiyo.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.user.profile.widget.NewEditProfileItemView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final NewEditProfileItemView f;

    @NonNull
    public final CheckBox g;

    @NonNull
    public final NewEditProfileItemView h;

    @NonNull
    public final NewEditProfileItemView i;

    @NonNull
    public final NewEditProfileItemView j;

    @NonNull
    public final NewEditProfileItemView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final CircleImageView m;

    @NonNull
    public final YYImageView n;

    @NonNull
    public final YYLinearLayout o;

    @NonNull
    public final YYLinearLayout p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYLinearLayout r;

    @NonNull
    public final LoadingStatusLayout s;

    @NonNull
    public final YYRecyclerView t;

    @NonNull
    public final YYTextView u;

    @NonNull
    public final YYFrameLayout v;

    @NonNull
    public final YYTextView w;

    @NonNull
    public final YYTextView x;

    @NonNull
    public final YYTextView y;

    private d(@NonNull YYLinearLayout r3, @NonNull YYConstraintLayout r4, @NonNull CircleImageView r5, @NonNull RecycleImageView r6, @NonNull NewEditProfileItemView r7, @NonNull CheckBox r8, @NonNull NewEditProfileItemView r9, @NonNull NewEditProfileItemView r10, @NonNull NewEditProfileItemView r11, @NonNull NewEditProfileItemView r12, @NonNull YYTextView r13, @NonNull CircleImageView r14, @NonNull YYImageView r15, @NonNull YYLinearLayout r16, @NonNull YYLinearLayout r17, @NonNull YYTextView r18, @NonNull YYLinearLayout r19, @NonNull LoadingStatusLayout r20, @NonNull YYRecyclerView r21, @NonNull YYTextView r22, @NonNull YYFrameLayout r23, @NonNull YYTextView r24, @NonNull YYTextView r25, @NonNull YYTextView r26) {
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
    public static d a(@NonNull View r28) {
        int r1 = R.id.clPrivacySetting;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r28, R.id.clPrivacySetting);
        if (r5 == null) goto L51;
        r1 = R.id.defaultAvatarShade;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r28, R.id.defaultAvatarShade);
        if (r6 == null) goto L51;
        r1 = R.id.default_head_icon;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r28, R.id.default_head_icon);
        if (r7 == null) goto L51;
        r1 = R.id.editBirthday;
        NewEditProfileItemView r8 = (NewEditProfileItemView) androidx.viewbinding.b.a(r28, R.id.editBirthday);
        if (r8 == null) goto L51;
        r1 = R.id.editCheckBox;
        CheckBox r9 = (CheckBox) androidx.viewbinding.b.a(r28, R.id.editCheckBox);
        if (r9 == null) goto L51;
        r1 = R.id.editGender;
        NewEditProfileItemView r10 = (NewEditProfileItemView) androidx.viewbinding.b.a(r28, R.id.editGender);
        if (r10 == null) goto L51;
        r1 = R.id.editHomeDown;
        NewEditProfileItemView r11 = (NewEditProfileItemView) androidx.viewbinding.b.a(r28, R.id.editHomeDown);
        if (r11 == null) goto L51;
        r1 = R.id.editLabel;
        NewEditProfileItemView r12 = (NewEditProfileItemView) androidx.viewbinding.b.a(r28, R.id.editLabel);
        if (r12 == null) goto L51;
        r1 = R.id.editNickName;
        NewEditProfileItemView r13 = (NewEditProfileItemView) androidx.viewbinding.b.a(r28, R.id.editNickName);
        if (r13 == null) goto L51;
        r1 = R.id.gotoPrivacyBtn;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.gotoPrivacyBtn);
        if (r14 == null) goto L51;
        r1 = R.id.imAvatar;
        CircleImageView r15 = (CircleImageView) androidx.viewbinding.b.a(r28, R.id.imAvatar);
        if (r15 == null) goto L51;
        r1 = R.id.imBack;
        YYImageView r16 = (YYImageView) androidx.viewbinding.b.a(r28, R.id.imBack);
        if (r16 == null) goto L51;
        r1 = R.id.layoutAutobox;
        YYLinearLayout r17 = (YYLinearLayout) androidx.viewbinding.b.a(r28, R.id.layoutAutobox);
        if (r17 == null) goto L51;
        r1 = R.id.layoutAvatar;
        YYLinearLayout r18 = (YYLinearLayout) androidx.viewbinding.b.a(r28, R.id.layoutAvatar);
        if (r18 == null) goto L51;
        r1 = R.id.lepw_tips;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.lepw_tips);
        if (r19 == null) goto L51;
        r1 = R.id.llTopBar;
        YYLinearLayout r20 = (YYLinearLayout) androidx.viewbinding.b.a(r28, R.id.llTopBar);
        if (r20 == null) goto L51;
        r1 = R.id.lsl_loading;
        LoadingStatusLayout r21 = (LoadingStatusLayout) androidx.viewbinding.b.a(r28, R.id.lsl_loading);
        if (r21 == null) goto L51;
        r1 = R.id.rvPhoto;
        YYRecyclerView r22 = (YYRecyclerView) androidx.viewbinding.b.a(r28, R.id.rvPhoto);
        if (r22 == null) goto L51;
        r1 = R.id.tvBio;
        YYTextView r23 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.tvBio);
        if (r23 == null) goto L51;
        r1 = R.id.tvBioTitle;
        YYFrameLayout r24 = (YYFrameLayout) androidx.viewbinding.b.a(r28, R.id.tvBioTitle);
        if (r24 == null) goto L51;
        r1 = R.id.tvOk;
        YYTextView r25 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.tvOk);
        if (r25 == null) goto L51;
        r1 = R.id.tvSelectCount;
        YYTextView r26 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.tvSelectCount);
        if (r26 == null) goto L51;
        r1 = R.id.tvTitle;
        YYTextView r27 = (YYTextView) androidx.viewbinding.b.a(r28, R.id.tvTitle);
        if (r27 == null) goto L51;
        return new d((YYLinearLayout) r28, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27);
    L51:
        throw new NullPointerException("Missing required view with ID: ".concat(r28.getResources().getResourceName(r1)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_edit_profile_window, r3, false);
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
