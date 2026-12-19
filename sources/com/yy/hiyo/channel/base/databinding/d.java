package com.yy.hiyo.channel.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    private d(@NonNull View r1, @NonNull YYConstraintLayout r2, @NonNull YYView r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull RoundImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12) {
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
    }

    @NonNull
    public static d a(@NonNull View r15) {
        int r0 = R.id.activity_info;
        YYConstraintLayout r4 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.activity_info);
        if (r4 == null) goto L27;
        r0 = R.id.divider;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r15, R.id.divider);
        if (r5 == null) goto L27;
        r0 = R.id.ivClose;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.ivClose);
        if (r6 == null) goto L27;
        r0 = R.id.mIvBtnReport;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.mIvBtnReport);
        if (r7 == null) goto L27;
        r0 = R.id.mIvFamilyIcon;
        RoundImageView r8 = (RoundImageView) androidx.viewbinding.b.a(r15, R.id.mIvFamilyIcon);
        if (r8 == null) goto L27;
        r0 = R.id.mTvActId;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.mTvActId);
        if (r9 == null) goto L27;
        r0 = R.id.mTvActivityDesc;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.mTvActivityDesc);
        if (r10 == null) goto L27;
        r0 = R.id.mTvActivityTitle;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.mTvActivityTitle);
        if (r11 == null) goto L27;
        r0 = R.id.mTvBtnJoin;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.mTvBtnJoin);
        if (r12 == null) goto L27;
        r0 = R.id.mTvBtnMore;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.mTvBtnMore);
        if (r13 == null) goto L27;
        r0 = R.id.mTvPartyTime;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.mTvPartyTime);
        if (r14 == null) goto L27;
        return new d(r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.family_party_activity_join_layout, r2);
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
