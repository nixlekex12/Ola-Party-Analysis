package com.yy.hiyo.user.databinding;

import android.view.View;
import android.widget.Space;
import androidx.annotation.NonNull;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.user.profile.ProfileNewHeader;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final CollapsingToolbarLayout a;

    @NonNull
    public final CollapsingToolbarLayout b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYConstraintLayout g;

    @NonNull
    public final ProfileNewHeader h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYRelativeLayout j;

    @NonNull
    public final YYFrameLayout k;

    @NonNull
    public final YYPlaceHolderView l;

    @NonNull
    public final CircleImageView m;

    @NonNull
    public final Space n;

    @NonNull
    public final YYToolBar o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYView r;

    private k(@NonNull CollapsingToolbarLayout r3, @NonNull CollapsingToolbarLayout r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYConstraintLayout r8, @NonNull ProfileNewHeader r9, @NonNull YYImageView r10, @NonNull YYRelativeLayout r11, @NonNull YYFrameLayout r12, @NonNull YYPlaceHolderView r13, @NonNull CircleImageView r14, @NonNull Space r15, @NonNull YYToolBar r16, @NonNull YYTextView r17, @NonNull YYTextView r18, @NonNull YYView r19) {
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
    public static k a(@NonNull View r19) {
        CollapsingToolbarLayout r2 = (CollapsingToolbarLayout) r19;
        int r1 = R.id.iv_back;
        YYImageView r3 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.iv_back);
        if (r3 == null) goto L35;
        r1 = R.id.ivGuestShare;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.ivGuestShare);
        if (r4 == null) goto L35;
        r1 = R.id.ivMore;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.ivMore);
        if (r5 == null) goto L35;
        r1 = R.id.ll_top;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r19, R.id.ll_top);
        if (r6 == null) goto L35;
        r1 = R.id.profileHeader;
        ProfileNewHeader r7 = (ProfileNewHeader) androidx.viewbinding.b.a(r19, R.id.profileHeader);
        if (r7 == null) goto L35;
        r1 = R.id.profileSetting;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.profileSetting);
        if (r8 == null) goto L35;
        r1 = R.id.reHeader;
        YYRelativeLayout r9 = (YYRelativeLayout) androidx.viewbinding.b.a(r19, R.id.reHeader);
        if (r9 == null) goto L35;
        r1 = R.id.rlytContainer;
        YYFrameLayout r10 = (YYFrameLayout) androidx.viewbinding.b.a(r19, R.id.rlytContainer);
        if (r10 == null) goto L35;
        r1 = R.id.rlytPlaceholder;
        YYPlaceHolderView r11 = (YYPlaceHolderView) androidx.viewbinding.b.a(r19, R.id.rlytPlaceholder);
        if (r11 == null) goto L35;
        r1 = R.id.titleAvatar;
        CircleImageView r12 = (CircleImageView) androidx.viewbinding.b.a(r19, R.id.titleAvatar);
        if (r12 == null) goto L35;
        r1 = R.id.tmpSpace;
        Space r13 = (Space) androidx.viewbinding.b.a(r19, R.id.tmpSpace);
        if (r13 == null) goto L35;
        r1 = R.id.toolBar;
        YYToolBar r14 = (YYToolBar) androidx.viewbinding.b.a(r19, R.id.toolBar);
        if (r14 == null) goto L35;
        r1 = R.id.tvTestInfo;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tvTestInfo);
        if (r15 == null) goto L35;
        r1 = R.id.tv_top_title;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tv_top_title);
        if (r16 == null) goto L35;
        r1 = R.id.viewBg;
        YYView r17 = (YYView) androidx.viewbinding.b.a(r19, R.id.viewBg);
        if (r17 == null) goto L35;
        return new k(r2, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    L35:
        throw new NullPointerException("Missing required view with ID: ".concat(r19.getResources().getResourceName(r1)));
    }

    @NonNull
    public CollapsingToolbarLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
