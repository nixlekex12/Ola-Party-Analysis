package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.EntranceView;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.bbs.bussiness.post.channelpost.ui.ChannelPostNoticeIcon;
import com.yy.hiyo.channel.base.widget.NoSwipeViewPager;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final ChannelPostNoticeIcon b;

    @NonNull
    public final SlidingTabLayout c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final NoSwipeViewPager f;

    @NonNull
    public final SimpleTitleBar g;

    @NonNull
    public final YYLinearLayout h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYLinearLayout j;

    @NonNull
    public final EntranceView k;

    @NonNull
    public final YYView l;

    private n(@NonNull YYRelativeLayout r1, @NonNull ChannelPostNoticeIcon r2, @NonNull SlidingTabLayout r3, @NonNull YYTextView r4, @NonNull NoSwipeViewPager r5, @NonNull SimpleTitleBar r6, @NonNull YYLinearLayout r7, @NonNull YYImageView r8, @NonNull YYLinearLayout r9, @NonNull EntranceView r10, @NonNull YYView r11) {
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
    }

    @NonNull
    public static n a(@NonNull View r14) {
        int r0 = R.id.channelPostNoticeIcon;
        ChannelPostNoticeIcon r4 = (ChannelPostNoticeIcon) androidx.viewbinding.b.a(r14, R.id.channelPostNoticeIcon);
        if (r4 == null) goto L25;
        r0 = R.id.lyTabs;
        SlidingTabLayout r5 = (SlidingTabLayout) androidx.viewbinding.b.a(r14, R.id.lyTabs);
        if (r5 == null) goto L25;
        r0 = R.id.masterNotice;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.masterNotice);
        if (r6 == null) goto L25;
        r0 = R.id.tabViewpager;
        NoSwipeViewPager r7 = (NoSwipeViewPager) androidx.viewbinding.b.a(r14, R.id.tabViewpager);
        if (r7 == null) goto L25;
        r0 = R.id.titleBar;
        SimpleTitleBar r8 = (SimpleTitleBar) androidx.viewbinding.b.a(r14, R.id.titleBar);
        if (r8 == null) goto L25;
        r0 = R.id.titlebar_container;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r14, R.id.titlebar_container);
        if (r9 == null) goto L25;
        r0 = R.id.titlebarSetting;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.titlebarSetting);
        if (r10 == null) goto L25;
        r0 = R.id.topBarContainer;
        YYLinearLayout r11 = (YYLinearLayout) androidx.viewbinding.b.a(r14, R.id.topBarContainer);
        if (r11 == null) goto L25;
        r0 = R.id.viewEntrance;
        EntranceView r12 = (EntranceView) androidx.viewbinding.b.a(r14, R.id.viewEntrance);
        if (r12 == null) goto L25;
        r0 = R.id.view_titlebar;
        YYView r13 = (YYView) androidx.viewbinding.b.a(r14, R.id.view_titlebar);
        if (r13 == null) goto L25;
        return new n((YYRelativeLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_post_page, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
