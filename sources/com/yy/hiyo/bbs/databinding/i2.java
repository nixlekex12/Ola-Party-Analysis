package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.EntranceView;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.appbase.widget.NetworkUnavailableLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.bbs.home.ui.DiscoveryNoticeIcon;
import com.yy.hiyo.bbs.home.ui.SecretCallEntranceView;
import com.yy.hiyo.channel.base.widget.NoSwipeViewPager;

/* JADX INFO: loaded from: classes6.dex */
public final class i2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final DiscoveryNoticeIcon b;

    @NonNull
    public final SlidingTabLayout c;

    @NonNull
    public final NetworkUnavailableLayout d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final SecretCallEntranceView g;

    @NonNull
    public final NoSwipeViewPager h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final YYFrameLayout j;

    @NonNull
    public final YYView k;

    @NonNull
    public final YYSvgaImageView l;

    @NonNull
    public final YYLinearLayout m;

    @NonNull
    public final EntranceView n;

    private i2(@NonNull View r1, @NonNull DiscoveryNoticeIcon r2, @NonNull SlidingTabLayout r3, @NonNull NetworkUnavailableLayout r4, @NonNull RecycleImageView r5, @NonNull SecretCallEntranceView r6, @NonNull NoSwipeViewPager r7, @NonNull RecycleImageView r8, @NonNull YYFrameLayout r9, @NonNull YYView r10, @NonNull YYSvgaImageView r11, @NonNull YYLinearLayout r12, @NonNull EntranceView r13) {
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
    }

    @NonNull
    public static i2 a(@NonNull View r15) {
        int r0 = R.id.bbsNoticeIcon;
        DiscoveryNoticeIcon r2 = (DiscoveryNoticeIcon) androidx.viewbinding.b.a(r15, R.id.bbsNoticeIcon);
        if (r2 == null) goto L29;
        r0 = R.id.lyTabs;
        SlidingTabLayout r3 = (SlidingTabLayout) androidx.viewbinding.b.a(r15, R.id.lyTabs);
        if (r3 == null) goto L29;
        r0 = R.id.network_warning_unavailable;
        NetworkUnavailableLayout r4 = (NetworkUnavailableLayout) androidx.viewbinding.b.a(r15, R.id.network_warning_unavailable);
        if (r4 == null) goto L29;
        r0 = R.id.searchBtn;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.searchBtn);
        if (r5 == null) goto L29;
        r0 = R.id.secretCallEntranceView;
        SecretCallEntranceView r6 = (SecretCallEntranceView) androidx.viewbinding.b.a(r15, R.id.secretCallEntranceView);
        if (r6 == null) goto L29;
        r0 = R.id.tabViewpager;
        NoSwipeViewPager r7 = (NoSwipeViewPager) androidx.viewbinding.b.a(r15, R.id.tabViewpager);
        if (r7 == null) goto L29;
        r0 = R.id.tagBtn;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.tagBtn);
        if (r8 == null) goto L29;
        r0 = R.id.tagEntranceContainer;
        YYFrameLayout r9 = (YYFrameLayout) androidx.viewbinding.b.a(r15, R.id.tagEntranceContainer);
        if (r9 == null) goto L29;
        r0 = R.id.tagRedDot;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r15, R.id.tagRedDot);
        if (r10 == null) goto L29;
        r0 = R.id.tagSvga;
        YYSvgaImageView r11 = (YYSvgaImageView) androidx.viewbinding.b.a(r15, R.id.tagSvga);
        if (r11 == null) goto L29;
        r0 = R.id.topBarContainer;
        YYLinearLayout r12 = (YYLinearLayout) androidx.viewbinding.b.a(r15, R.id.topBarContainer);
        if (r12 == null) goto L29;
        r0 = R.id.viewEntrance;
        EntranceView r13 = (EntranceView) androidx.viewbinding.b.a(r15, R.id.viewEntrance);
        if (r13 == null) goto L29;
        return new i2(r15, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.main_discovery, r2);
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
