package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public final class v0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final SmartRefreshLayout c;

    private v0(@NonNull YYConstraintLayout r1, @NonNull YYRecyclerView r2, @NonNull SmartRefreshLayout r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static v0 a(@NonNull View r3) {
        int r0 = R.id.recyclerView;
        YYRecyclerView r1 = (YYRecyclerView) androidx.viewbinding.b.a(r3, R.id.recyclerView);
        if (r1 == null) goto L9;
        r0 = R.id.refreshLayout;
        SmartRefreshLayout r2 = (SmartRefreshLayout) androidx.viewbinding.b.a(r3, R.id.refreshLayout);
        if (r2 == null) goto L9;
        return new v0((YYConstraintLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_group_list, r3, false);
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
