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
public final class t2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final SmartRefreshLayout c;

    @NonNull
    public final CommonStatusLayout d;

    private t2(@NonNull View r1, @NonNull YYRecyclerView r2, @NonNull SmartRefreshLayout r3, @NonNull CommonStatusLayout r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static t2 a(@NonNull View r4) {
        int r0 = R.id.contentList;
        YYRecyclerView r1 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.contentList);
        if (r1 == null) goto L11;
        r0 = R.id.loadMoreLayout;
        SmartRefreshLayout r2 = (SmartRefreshLayout) androidx.viewbinding.b.a(r4, R.id.loadMoreLayout);
        if (r2 == null) goto L11;
        r0 = R.id.statusLayout;
        CommonStatusLayout r3 = (CommonStatusLayout) androidx.viewbinding.b.a(r4, R.id.statusLayout);
        if (r3 == null) goto L11;
        return new t2(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.topic_square_tag_list, r2);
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
