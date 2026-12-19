package com.yy.hiyo.ktvtool.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYRelativeLayout b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final SmartRefreshLayout d;

    @NonNull
    public final CommonStatusLayout f;

    private n(@NonNull YYRelativeLayout r1, @NonNull YYRelativeLayout r2, @NonNull YYRecyclerView r3, @NonNull SmartRefreshLayout r4, @NonNull CommonStatusLayout r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static n a(@NonNull View r6) {
        YYRelativeLayout r2 = (YYRelativeLayout) r6;
        int r0 = R.id.rv_list;
        YYRecyclerView r3 = (YYRecyclerView) androidx.viewbinding.b.a(r6, R.id.rv_list);
        if (r3 == null) goto L11;
        r0 = R.id.srl_refresh;
        SmartRefreshLayout r4 = (SmartRefreshLayout) androidx.viewbinding.b.a(r6, R.id.srl_refresh);
        if (r4 == null) goto L11;
        r0 = R.id.statuslayout;
        CommonStatusLayout r5 = (CommonStatusLayout) androidx.viewbinding.b.a(r6, R.id.statuslayout);
        if (r5 == null) goto L11;
        return new n(r2, r2, r3, r4, r5);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r6.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_ranking_page_channel, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
