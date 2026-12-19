package com.yy.hiyo.channel.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class p0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYFrameLayout g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final HagoOfficialLabel i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYLinearLayout l;

    @NonNull
    public final YYImageView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    private p0(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull CircleImageView r3, @NonNull YYTextView r4, @NonNull YYImageView r5, @NonNull YYFrameLayout r6, @NonNull YYImageView r7, @NonNull HagoOfficialLabel r8, @NonNull YYImageView r9, @NonNull YYTextView r10, @NonNull YYLinearLayout r11, @NonNull YYImageView r12, @NonNull YYTextView r13, @NonNull YYTextView r14) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
        this.l = r11;
        this.m = r12;
        this.n = r13;
        this.o = r14;
    }

    @NonNull
    public static p0 a(@NonNull View r18) {
        int r1 = R.id.age_local_tv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.age_local_tv);
        if (r5 == null) goto L31;
        r1 = R.id.avatar_img;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r18, R.id.avatar_img);
        if (r6 == null) goto L31;
        r1 = R.id.channelnick_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.channelnick_tv);
        if (r7 == null) goto L31;
        r1 = R.id.edit_member_img;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.edit_member_img);
        if (r8 == null) goto L31;
        r1 = R.id.fl_channel_title;
        YYFrameLayout r9 = (YYFrameLayout) androidx.viewbinding.b.a(r18, R.id.fl_channel_title);
        if (r9 == null) goto L31;
        r1 = R.id.gender_img;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.gender_img);
        if (r10 == null) goto L31;
        r1 = R.id.hagoOfficialIv;
        HagoOfficialLabel r11 = (HagoOfficialLabel) androidx.viewbinding.b.a(r18, R.id.hagoOfficialIv);
        if (r11 == null) goto L31;
        r1 = R.id.identity_img;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.identity_img);
        if (r12 == null) goto L31;
        r1 = R.id.invite_btn;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.invite_btn);
        if (r13 == null) goto L31;
        r1 = R.id.ll_name;
        YYLinearLayout r14 = (YYLinearLayout) androidx.viewbinding.b.a(r18, R.id.ll_name);
        if (r14 == null) goto L31;
        r1 = R.id.online_state_img;
        YYImageView r15 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.online_state_img);
        if (r15 == null) goto L31;
        r1 = R.id.tv_channel_title;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tv_channel_title);
        if (r16 == null) goto L31;
        r1 = R.id.username_tv;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.username_tv);
        if (r17 == null) goto L31;
        return new p0((YYConstraintLayout) r18, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    L31:
        throw new NullPointerException("Missing required view with ID: ".concat(r18.getResources().getResourceName(r1)));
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
