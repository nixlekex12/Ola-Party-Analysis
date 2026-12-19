package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.hiyo.bbs.bussiness.post.postdetail.widget.ChildRecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public final class b1 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final SmartRefreshLayout b;

    @NonNull
    public final ChildRecyclerView c;

    private b1(@NonNull View r1, @NonNull SmartRefreshLayout r2, @NonNull ChildRecyclerView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static b1 a(@NonNull View r3) {
        int r0 = R.id.layoutRefresh;
        SmartRefreshLayout r1 = (SmartRefreshLayout) androidx.viewbinding.b.a(r3, R.id.layoutRefresh);
        if (r1 == null) goto L9;
        r0 = R.id.rvList;
        ChildRecyclerView r2 = (ChildRecyclerView) androidx.viewbinding.b.a(r3, R.id.rvList);
        if (r2 == null) goto L9;
        return new b1(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b1 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_like_list_page, r2);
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
