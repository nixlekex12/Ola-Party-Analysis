package com.yy.hiyo.im.session.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Barrier;
import com.live.party.R;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final HagoOfficialLabel b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final CircleImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final CircleImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYImageView n;

    @NonNull
    public final Barrier o;

    @NonNull
    public final YYImageView p;

    @NonNull
    public final YYImageView q;

    private l(@NonNull View r3, @NonNull HagoOfficialLabel r4, @NonNull YYLinearLayout r5, @NonNull YYConstraintLayout r6, @NonNull YYConstraintLayout r7, @NonNull CircleImageView r8, @NonNull YYTextView r9, @NonNull CircleImageView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13, @NonNull YYTextView r14, @NonNull YYImageView r15, @NonNull Barrier r16, @NonNull YYImageView r17, @NonNull YYImageView r18) {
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
    }

    @NonNull
    public static l a(@NonNull View r18) {
        int r0 = R.id.hagoOfficialIv;
        HagoOfficialLabel r2 = (HagoOfficialLabel) androidx.viewbinding.b.a(r18, R.id.hagoOfficialIv);
        if (r2 == null) goto L35;
        r0 = R.id.llmTvName;
        YYLinearLayout r3 = (YYLinearLayout) androidx.viewbinding.b.a(r18, R.id.llmTvName);
        if (r3 == null) goto L35;
        r0 = R.id.mChannelLayout;
        YYConstraintLayout r4 = (YYConstraintLayout) androidx.viewbinding.b.a(r18, R.id.mChannelLayout);
        if (r4 == null) goto L35;
        r0 = R.id.mDiscoverGroupLayout;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r18, R.id.mDiscoverGroupLayout);
        if (r5 == null) goto L35;
        r0 = R.id.mGroupIvIcon;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r18, R.id.mGroupIvIcon);
        if (r6 == null) goto L35;
        r0 = R.id.mGroupTvSubtitle;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.mGroupTvSubtitle);
        if (r7 == null) goto L35;
        r0 = R.id.mIvIcon;
        CircleImageView r8 = (CircleImageView) androidx.viewbinding.b.a(r18, R.id.mIvIcon);
        if (r8 == null) goto L35;
        r0 = R.id.mTvName;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.mTvName);
        if (r9 == null) goto L35;
        r0 = R.id.mTvSubtitle;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.mTvSubtitle);
        if (r10 == null) goto L35;
        r0 = R.id.mTvTag;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.mTvTag);
        if (r11 == null) goto L35;
        r0 = R.id.mTvTitle;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.mTvTitle);
        if (r12 == null) goto L35;
        r0 = R.id.pluginTypeOfRoom;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.pluginTypeOfRoom);
        if (r13 == null) goto L35;
        r0 = R.id.recommendIconBarrier;
        Barrier r14 = (Barrier) androidx.viewbinding.b.a(r18, R.id.recommendIconBarrier);
        if (r14 == null) goto L35;
        r0 = R.id.recommendRoomBigIcon;
        YYImageView r15 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.recommendRoomBigIcon);
        if (r15 == null) goto L35;
        r0 = R.id.recommendRoomSmallIcon;
        YYImageView r16 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.recommendRoomSmallIcon);
        if (r16 == null) goto L35;
        return new l(r18, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L35:
        throw new NullPointerException("Missing required view with ID: ".concat(r18.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.im_channel_group_recommend_component, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
