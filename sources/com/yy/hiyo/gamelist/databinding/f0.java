package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYToolBar;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYButton c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final SmartRefreshLayout f;

    @NonNull
    public final CommonStatusLayout g;

    @NonNull
    public final YYToolBar h;

    private f0(@NonNull YYLinearLayout r1, @NonNull YYImageView r2, @NonNull YYButton r3, @NonNull YYRecyclerView r4, @NonNull SmartRefreshLayout r5, @NonNull CommonStatusLayout r6, @NonNull YYToolBar r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static f0 a(@NonNull View r10) {
        int r0 = R.id.filter;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.filter);
        if (r4 == null) goto L17;
        r0 = R.id.quickJoin;
        YYButton r5 = (YYButton) androidx.viewbinding.b.a(r10, R.id.quickJoin);
        if (r5 == null) goto L17;
        r0 = R.id.recyclerView;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r10, R.id.recyclerView);
        if (r6 == null) goto L17;
        r0 = R.id.refreshLayout;
        SmartRefreshLayout r7 = (SmartRefreshLayout) androidx.viewbinding.b.a(r10, R.id.refreshLayout);
        if (r7 == null) goto L17;
        r0 = R.id.statusLayout;
        CommonStatusLayout r8 = (CommonStatusLayout) androidx.viewbinding.b.a(r10, R.id.statusLayout);
        if (r8 == null) goto L17;
        r0 = R.id.toolbar;
        YYToolBar r9 = (YYToolBar) androidx.viewbinding.b.a(r10, R.id.toolbar);
        if (r9 == null) goto L17;
        return new f0((YYLinearLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_room_game_match, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
