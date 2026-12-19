package com.yy.hiyo.channel.plugins.general.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1.OnlineView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.rclayout.RoundedRelativeLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final AppBarLayout c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final CoordinatorLayout f;

    @NonNull
    public final RoundedRelativeLayout g;

    @NonNull
    public final YYFrameLayout h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final CircleImageView j;

    @NonNull
    public final CircleImageView k;

    @NonNull
    public final CircleImageView l;

    @NonNull
    public final OnlineView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYRecyclerView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final RecycleImageView r;

    private n(@NonNull View r3, @NonNull YYTextView r4, @NonNull AppBarLayout r5, @NonNull RecycleImageView r6, @NonNull CoordinatorLayout r7, @NonNull RoundedRelativeLayout r8, @NonNull YYFrameLayout r9, @NonNull YYImageView r10, @NonNull CircleImageView r11, @NonNull CircleImageView r12, @NonNull CircleImageView r13, @NonNull OnlineView r14, @NonNull YYTextView r15, @NonNull YYRecyclerView r16, @NonNull YYTextView r17, @NonNull YYTextView r18, @NonNull RecycleImageView r19) {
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
    public static n a(@NonNull View r19) {
        int r0 = R.id.ancTitle;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.ancTitle);
        if (r2 == null) goto L37;
        r0 = R.id.appbarLayout;
        AppBarLayout r3 = (AppBarLayout) androidx.viewbinding.b.a(r19, R.id.appbarLayout);
        if (r3 == null) goto L37;
        r0 = R.id.closeIv;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r19, R.id.closeIv);
        if (r4 == null) goto L37;
        r0 = R.id.contentLayout;
        CoordinatorLayout r5 = (CoordinatorLayout) androidx.viewbinding.b.a(r19, R.id.contentLayout);
        if (r5 == null) goto L37;
        r0 = R.id.familyEntry;
        RoundedRelativeLayout r6 = (RoundedRelativeLayout) androidx.viewbinding.b.a(r19, R.id.familyEntry);
        if (r6 == null) goto L37;
        r0 = R.id.gameContainer;
        YYFrameLayout r7 = (YYFrameLayout) androidx.viewbinding.b.a(r19, R.id.gameContainer);
        if (r7 == null) goto L37;
        r0 = R.id.imgCreate;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.imgCreate);
        if (r8 == null) goto L37;
        r0 = R.id.ivAvatar1;
        CircleImageView r9 = (CircleImageView) androidx.viewbinding.b.a(r19, R.id.ivAvatar1);
        if (r9 == null) goto L37;
        r0 = R.id.ivAvatar2;
        CircleImageView r10 = (CircleImageView) androidx.viewbinding.b.a(r19, R.id.ivAvatar2);
        if (r10 == null) goto L37;
        r0 = R.id.ivAvatar3;
        CircleImageView r11 = (CircleImageView) androidx.viewbinding.b.a(r19, R.id.ivAvatar3);
        if (r11 == null) goto L37;
        r0 = R.id.onlineView;
        OnlineView r12 = (OnlineView) androidx.viewbinding.b.a(r19, R.id.onlineView);
        if (r12 == null) goto L37;
        r0 = R.id.roomCreateTv;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.roomCreateTv);
        if (r13 == null) goto L37;
        r0 = R.id.roomRv;
        YYRecyclerView r14 = (YYRecyclerView) androidx.viewbinding.b.a(r19, R.id.roomRv);
        if (r14 == null) goto L37;
        r0 = R.id.roomTitleTv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.roomTitleTv);
        if (r15 == null) goto L37;
        r0 = R.id.titltTv;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.titltTv);
        if (r16 == null) goto L37;
        r0 = R.id.topBgIv;
        RecycleImageView r17 = (RecycleImageView) androidx.viewbinding.b.a(r19, R.id.topBgIv);
        if (r17 == null) goto L37;
        return new n(r19, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    L37:
        throw new NullPointerException("Missing required view with ID: ".concat(r19.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_party, r2);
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
