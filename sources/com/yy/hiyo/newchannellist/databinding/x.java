package com.yy.hiyo.newchannellist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.hiyo.HGRecyclerView;

/* JADX INFO: loaded from: classes8.dex */
public final class x implements androidx.viewbinding.a {

    @NonNull
    private final CommonStatusLayout a;

    @NonNull
    public final HGRecyclerView b;

    @NonNull
    public final SmartRefreshLayout c;

    @NonNull
    public final CommonStatusLayout d;

    private x(@NonNull CommonStatusLayout r1, @NonNull HGRecyclerView r2, @NonNull SmartRefreshLayout r3, @NonNull CommonStatusLayout r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static x a(@NonNull View r3) {
        int r0 = R.id.recyclerView;
        HGRecyclerView r1 = (HGRecyclerView) androidx.viewbinding.b.a(r3, R.id.recyclerView);
        if (r1 == null) goto L9;
        r0 = R.id.refreshLayout;
        SmartRefreshLayout r2 = (SmartRefreshLayout) androidx.viewbinding.b.a(r3, R.id.refreshLayout);
        if (r2 == null) goto L9;
        CommonStatusLayout r4 = (CommonStatusLayout) r3;
        return new x(r4, r1, r2, r4);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static x c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.new_channel_list_tab, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public CommonStatusLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
