package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public final class s0 implements androidx.viewbinding.a {

    @NonNull
    private final SmartRefreshLayout a;

    @NonNull
    public final SmartRefreshLayout b;

    @NonNull
    public final YYRecyclerView c;

    private s0(@NonNull SmartRefreshLayout r1, @NonNull SmartRefreshLayout r2, @NonNull YYRecyclerView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static s0 a(@NonNull View r3) {
        SmartRefreshLayout r0 = (SmartRefreshLayout) r3;
        YYRecyclerView r2 = (YYRecyclerView) androidx.viewbinding.b.a(r3, R.id.peopleRecycleView);
        if (r2 == null) goto L7;
        return new s0(r0, r0, r2);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(R.id.peopleRecycleView)));
    }

    @NonNull
    public static s0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_discovery_people_page, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public SmartRefreshLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
