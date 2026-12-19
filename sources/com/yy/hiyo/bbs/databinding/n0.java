package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.hiyo.bbs.bussiness.common.PostRecyclerView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes6.dex */
public final class n0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CommonStatusLayout b;

    @NonNull
    public final SmartRefreshLayout c;

    @NonNull
    public final YYPlaceHolderView d;

    @NonNull
    public final PostRecyclerView f;

    private n0(@NonNull View r1, @NonNull CommonStatusLayout r2, @NonNull SmartRefreshLayout r3, @NonNull YYPlaceHolderView r4, @NonNull PostRecyclerView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static n0 a(@NonNull View r8) {
        int r0 = R.id.commonStatusLayout;
        CommonStatusLayout r4 = (CommonStatusLayout) androidx.viewbinding.b.a(r8, R.id.commonStatusLayout);
        if (r4 == null) goto L13;
        r0 = R.id.lyRefresh;
        SmartRefreshLayout r5 = (SmartRefreshLayout) androidx.viewbinding.b.a(r8, R.id.lyRefresh);
        if (r5 == null) goto L13;
        r0 = R.id.progressView;
        YYPlaceHolderView r6 = (YYPlaceHolderView) androidx.viewbinding.b.a(r8, R.id.progressView);
        if (r6 == null) goto L13;
        r0 = R.id.rvList;
        PostRecyclerView r7 = (PostRecyclerView) androidx.viewbinding.b.a(r8, R.id.rvList);
        if (r7 == null) goto L13;
        return new n0(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_common_list_view, r2);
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
