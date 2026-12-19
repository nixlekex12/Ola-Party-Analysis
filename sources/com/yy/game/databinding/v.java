package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes5.dex */
public final class v implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final SmartRefreshLayout c;

    private v(@NonNull YYFrameLayout r1, @NonNull YYRecyclerView r2, @NonNull SmartRefreshLayout r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static v a(@NonNull View r3) {
        int r0 = R.id.recyclerView;
        YYRecyclerView r1 = (YYRecyclerView) androidx.viewbinding.b.a(r3, R.id.recyclerView);
        if (r1 == null) goto L9;
        r0 = R.id.refreshLayout;
        SmartRefreshLayout r2 = (SmartRefreshLayout) androidx.viewbinding.b.a(r3, R.id.refreshLayout);
        if (r2 == null) goto L9;
        return new v((YYFrameLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_group_game_list, r3, false);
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
