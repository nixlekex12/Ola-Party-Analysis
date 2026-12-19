package com.yy.hiyo.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.user.profile.widget.ProfileTabLayout;
import com.yy.hiyo.user.profile.widget.ProfileViewPager;

/* JADX INFO: loaded from: classes9.dex */
public final class s implements androidx.viewbinding.a {

    @NonNull
    private final CoordinatorLayout a;

    @NonNull
    public final AppBarLayout b;

    @NonNull
    public final k c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final LoadingStatusLayout g;

    @NonNull
    public final ProfileTabLayout h;

    @NonNull
    public final ProfileViewPager i;

    @NonNull
    public final ViewStub j;

    @NonNull
    public final ViewStub k;

    private s(@NonNull CoordinatorLayout r1, @NonNull AppBarLayout r2, @NonNull k r3, @NonNull YYImageView r4, @NonNull YYLinearLayout r5, @NonNull LoadingStatusLayout r6, @NonNull ProfileTabLayout r7, @NonNull ProfileViewPager r8, @NonNull ViewStub r9, @NonNull ViewStub r10) {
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
    }

    @NonNull
    public static s a(@NonNull View r13) {
        int r0 = R.id.appbarLayout;
        AppBarLayout r4 = (AppBarLayout) androidx.viewbinding.b.a(r13, R.id.appbarLayout);
        if (r4 == null) goto L23;
        r0 = R.id.header;
        View r1 = androidx.viewbinding.b.a(r13, R.id.header);
        if (r1 == null) goto L23;
        k r5 = k.a(r1);
        r0 = R.id.imRefresh;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.imRefresh);
        if (r6 == null) goto L23;
        r0 = R.id.ll_bottom_layout;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.ll_bottom_layout);
        if (r7 == null) goto L23;
        r0 = R.id.lsl_loading;
        LoadingStatusLayout r8 = (LoadingStatusLayout) androidx.viewbinding.b.a(r13, R.id.lsl_loading);
        if (r8 == null) goto L23;
        r0 = R.id.newProfileTabs;
        ProfileTabLayout r9 = (ProfileTabLayout) androidx.viewbinding.b.a(r13, R.id.newProfileTabs);
        if (r9 == null) goto L23;
        r0 = R.id.newProfileViewPage;
        ProfileViewPager r10 = (ProfileViewPager) androidx.viewbinding.b.a(r13, R.id.newProfileViewPage);
        if (r10 == null) goto L23;
        r0 = R.id.profile_post_stub;
        ViewStub r11 = (ViewStub) androidx.viewbinding.b.a(r13, R.id.profile_post_stub);
        if (r11 == null) goto L23;
        r0 = R.id.stubGuestBottom;
        ViewStub r12 = (ViewStub) androidx.viewbinding.b.a(r13, R.id.stubGuestBottom);
        if (r12 == null) goto L23;
        return new s((CoordinatorLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_new_profile_info_v2, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public CoordinatorLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
