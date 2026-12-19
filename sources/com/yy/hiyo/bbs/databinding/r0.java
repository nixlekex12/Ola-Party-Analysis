package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.bbs.bussiness.discovery.DiscoverNearByAuthView;

/* JADX INFO: loaded from: classes6.dex */
public final class r0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final DiscoverNearByAuthView b;

    @NonNull
    public final SmartRefreshLayout c;

    @NonNull
    public final YYRecyclerView d;

    private r0(@NonNull View r1, @NonNull DiscoverNearByAuthView r2, @NonNull SmartRefreshLayout r3, @NonNull YYRecyclerView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static r0 a(@NonNull View r4) {
        int r0 = R.id.ldpnp_auth;
        DiscoverNearByAuthView r1 = (DiscoverNearByAuthView) androidx.viewbinding.b.a(r4, R.id.ldpnp_auth);
        if (r1 == null) goto L11;
        r0 = R.id.lyRefresh;
        SmartRefreshLayout r2 = (SmartRefreshLayout) androidx.viewbinding.b.a(r4, R.id.lyRefresh);
        if (r2 == null) goto L11;
        r0 = R.id.peopleRecycleView;
        YYRecyclerView r3 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.peopleRecycleView);
        if (r3 == null) goto L11;
        return new r0(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_discovery_people_nearby_page, r2);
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
