package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public final class l0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final SmartRefreshLayout c;

    @NonNull
    public final CommonStatusLayout d;

    private l0(@NonNull View r1, @NonNull YYRecyclerView r2, @NonNull SmartRefreshLayout r3, @NonNull CommonStatusLayout r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static l0 a(@NonNull View r4) {
        int r0 = R.id.recyclerView;
        YYRecyclerView r1 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.recyclerView);
        if (r1 == null) goto L11;
        r0 = R.id.refreshLayout;
        SmartRefreshLayout r2 = (SmartRefreshLayout) androidx.viewbinding.b.a(r4, R.id.refreshLayout);
        if (r2 == null) goto L11;
        r0 = R.id.statusLayout;
        CommonStatusLayout r3 = (CommonStatusLayout) androidx.viewbinding.b.a(r4, R.id.statusLayout);
        if (r3 == null) goto L11;
        return new l0(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_dress_coupon_history_tab_page, r2);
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
