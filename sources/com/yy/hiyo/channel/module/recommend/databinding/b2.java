package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYToolBar;

/* JADX INFO: loaded from: classes7.dex */
public final class b2 implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final SmartRefreshLayout d;

    @NonNull
    public final YYToolBar f;

    private b2(@NonNull YYFrameLayout r1, @NonNull YYImageView r2, @NonNull YYRecyclerView r3, @NonNull SmartRefreshLayout r4, @NonNull YYToolBar r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static b2 a(@NonNull View r8) {
        int r0 = R.id.createGroupIv;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.createGroupIv);
        if (r4 == null) goto L13;
        r0 = R.id.recyclerView;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r8, R.id.recyclerView);
        if (r5 == null) goto L13;
        r0 = R.id.refreshLayout;
        SmartRefreshLayout r6 = (SmartRefreshLayout) androidx.viewbinding.b.a(r8, R.id.refreshLayout);
        if (r6 == null) goto L13;
        r0 = R.id.titleBar;
        YYToolBar r7 = (YYToolBar) androidx.viewbinding.b.a(r8, R.id.titleBar);
        if (r7 == null) goto L13;
        return new b2((YYFrameLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_new_channel_more_list_page, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
