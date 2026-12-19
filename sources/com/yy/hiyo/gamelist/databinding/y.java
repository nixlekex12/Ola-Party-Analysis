package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class y implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CommonStatusLayout b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final YYTextView d;

    private y(@NonNull View r1, @NonNull CommonStatusLayout r2, @NonNull YYRecyclerView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static y a(@NonNull View r4) {
        int r0 = R.id.csl_status;
        CommonStatusLayout r1 = (CommonStatusLayout) androidx.viewbinding.b.a(r4, R.id.csl_status);
        if (r1 == null) goto L11;
        r0 = R.id.mTrendinglListView;
        YYRecyclerView r2 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.mTrendinglListView);
        if (r2 == null) goto L11;
        r0 = R.id.mTvRankTips;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.mTvRankTips);
        if (r3 == null) goto L11;
        return new y(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static y b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_home_page_top_charts_trending_list, r2);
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
