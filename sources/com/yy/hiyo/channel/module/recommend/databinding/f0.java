package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.channel.module.recommend.v2.main.MultiVideoQuickJoinPanel;

/* JADX INFO: loaded from: classes7.dex */
public final class f0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final SmartRefreshLayout b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final MultiVideoQuickJoinPanel d;

    private f0(@NonNull View r1, @NonNull SmartRefreshLayout r2, @NonNull YYRecyclerView r3, @NonNull MultiVideoQuickJoinPanel r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static f0 a(@NonNull View r4) {
        int r0 = R.id.lyRefresh;
        SmartRefreshLayout r1 = (SmartRefreshLayout) androidx.viewbinding.b.a(r4, R.id.lyRefresh);
        if (r1 == null) goto L11;
        r0 = R.id.rvList;
        YYRecyclerView r2 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.rvList);
        if (r2 == null) goto L11;
        r0 = R.id.view_quick_join_panel;
        MultiVideoQuickJoinPanel r3 = (MultiVideoQuickJoinPanel) androidx.viewbinding.b.a(r4, R.id.view_quick_join_panel);
        if (r3 == null) goto L11;
        return new f0(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.channel_list_tab_page, r2);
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
