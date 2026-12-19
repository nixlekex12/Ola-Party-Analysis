package com.yy.hiyo.pk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.pk.video.business.invite.ui.view.PkLevelInfoView;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes8.dex */
public final class q implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final AdaptiveSlidingTabLayout h;

    @NonNull
    public final YYConstraintLayout i;

    @NonNull
    public final PkLevelInfoView j;

    @NonNull
    public final YYViewPager k;

    private q(@NonNull View r1, @NonNull YYView r2, @NonNull YYImageView r3, @NonNull YYConstraintLayout r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull AdaptiveSlidingTabLayout r7, @NonNull YYConstraintLayout r8, @NonNull PkLevelInfoView r9, @NonNull YYViewPager r10) {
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
    public static q a(@NonNull View r13) {
        int r0 = R.id.level_award_divider;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r13, R.id.level_award_divider);
        if (r4 == null) goto L23;
        r0 = R.id.level_award_nav_back_iv;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.level_award_nav_back_iv);
        if (r5 == null) goto L23;
        r0 = R.id.level_award_nav_title_ly;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.level_award_nav_title_ly);
        if (r6 == null) goto L23;
        r0 = R.id.level_award_nav_title_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.level_award_nav_title_tv);
        if (r7 == null) goto L23;
        r0 = R.id.level_award_progress_countdown_tv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.level_award_progress_countdown_tv);
        if (r8 == null) goto L23;
        r0 = R.id.level_award_tab;
        AdaptiveSlidingTabLayout r9 = (AdaptiveSlidingTabLayout) androidx.viewbinding.b.a(r13, R.id.level_award_tab);
        if (r9 == null) goto L23;
        r0 = R.id.level_award_tab_ly;
        YYConstraintLayout r10 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.level_award_tab_ly);
        if (r10 == null) goto L23;
        r0 = R.id.level_award_user_info_v;
        PkLevelInfoView r11 = (PkLevelInfoView) androidx.viewbinding.b.a(r13, R.id.level_award_user_info_v);
        if (r11 == null) goto L23;
        r0 = R.id.level_award_vp_list;
        YYViewPager r12 = (YYViewPager) androidx.viewbinding.b.a(r13, R.id.level_award_vp_list);
        if (r12 == null) goto L23;
        return new q(r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_pk_level_award_pager_view, r2);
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
