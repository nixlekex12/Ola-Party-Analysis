package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final SmartRefreshLayout g;

    @NonNull
    public final CommonStatusLayout h;

    @NonNull
    public final YYRecyclerView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    private e(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull RecycleImageView r3, @NonNull YYLinearLayout r4, @NonNull YYLinearLayout r5, @NonNull SmartRefreshLayout r6, @NonNull CommonStatusLayout r7, @NonNull YYRecyclerView r8, @NonNull YYTextView r9, @NonNull YYTextView r10) {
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
    public static e a(@NonNull View r13) {
        int r0 = R.id.iv_left_back;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.iv_left_back);
        if (r4 == null) goto L23;
        r0 = R.id.iv_refresh;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.iv_refresh);
        if (r5 == null) goto L23;
        r0 = R.id.llTipNewPublish;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.llTipNewPublish);
        if (r6 == null) goto L23;
        r0 = R.id.llTitleBar;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.llTitleBar);
        if (r7 == null) goto L23;
        r0 = R.id.lyRefresh;
        SmartRefreshLayout r8 = (SmartRefreshLayout) androidx.viewbinding.b.a(r13, R.id.lyRefresh);
        if (r8 == null) goto L23;
        r0 = R.id.lyStatus;
        CommonStatusLayout r9 = (CommonStatusLayout) androidx.viewbinding.b.a(r13, R.id.lyStatus);
        if (r9 == null) goto L23;
        r0 = R.id.rvList;
        YYRecyclerView r10 = (YYRecyclerView) androidx.viewbinding.b.a(r13, R.id.rvList);
        if (r10 == null) goto L23;
        r0 = R.id.tv_left_title;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_left_title);
        if (r11 == null) goto L23;
        r0 = R.id.tvTipNewPublish;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvTipNewPublish);
        if (r12 == null) goto L23;
        return new e((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_friend_broadcast_more_window, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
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
