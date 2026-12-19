package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final HorizontalScrollView j;

    @NonNull
    public final YYTextView k;

    private f(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYLinearLayout r4, @NonNull YYLinearLayout r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull HorizontalScrollView r9, @NonNull YYTextView r10) {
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
    public static f a(@NonNull View r13) {
        int r0 = R.id.mBtnClose;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.mBtnClose);
        if (r4 == null) goto L23;
        r0 = R.id.mIvRibbonBg;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.mIvRibbonBg);
        if (r5 == null) goto L23;
        r0 = R.id.mNextLevelRewardLayout;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.mNextLevelRewardLayout);
        if (r6 == null) goto L23;
        r0 = R.id.mRewardLayout;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.mRewardLayout);
        if (r7 == null) goto L23;
        r0 = R.id.mTvMessage;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.mTvMessage);
        if (r8 == null) goto L23;
        r0 = R.id.mTvNextLevelTitle;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.mTvNextLevelTitle);
        if (r9 == null) goto L23;
        r0 = R.id.mTvTitle;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.mTvTitle);
        if (r10 == null) goto L23;
        r0 = R.id.rewardScrollLayout;
        HorizontalScrollView r11 = (HorizontalScrollView) androidx.viewbinding.b.a(r13, R.id.rewardScrollLayout);
        if (r11 == null) goto L23;
        r0 = R.id.reward_title;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.reward_title);
        if (r12 == null) goto L23;
        return new f(r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.channel_endpage_star_level_upgrade_page, r2);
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
