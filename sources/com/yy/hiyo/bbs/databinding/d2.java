package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public final class d2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final SmartRefreshLayout b;

    @NonNull
    public final CommonStatusLayout c;

    @NonNull
    public final YYRecyclerView d;

    private d2(@NonNull View r1, @NonNull SmartRefreshLayout r2, @NonNull CommonStatusLayout r3, @NonNull YYRecyclerView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static d2 a(@NonNull View r4) {
        int r0 = R.id.lyRefreshLayout;
        SmartRefreshLayout r1 = (SmartRefreshLayout) androidx.viewbinding.b.a(r4, R.id.lyRefreshLayout);
        if (r1 == null) goto L11;
        r0 = R.id.lyStatusLayout;
        CommonStatusLayout r2 = (CommonStatusLayout) androidx.viewbinding.b.a(r4, R.id.lyStatusLayout);
        if (r2 == null) goto L11;
        r0 = R.id.recyclerView;
        YYRecyclerView r3 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.recyclerView);
        if (r3 == null) goto L11;
        return new d2(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_top_contribution_tab, r2);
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
