package com.yy.hiyo.cactivity.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final SmartRefreshLayout f;

    @NonNull
    public final YYRecyclerView g;

    @NonNull
    public final YYTextView h;

    private i(@NonNull View r1, @NonNull YYView r2, @NonNull YYConstraintLayout r3, @NonNull YYImageView r4, @NonNull SmartRefreshLayout r5, @NonNull YYRecyclerView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static i a(@NonNull View r10) {
        int r0 = R.id.btnCreate;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r10, R.id.btnCreate);
        if (r4 == null) goto L17;
        r0 = R.id.createLayout;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r10, R.id.createLayout);
        if (r5 == null) goto L17;
        r0 = R.id.ivCreatePre;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.ivCreatePre);
        if (r6 == null) goto L17;
        r0 = R.id.refreshLayout;
        SmartRefreshLayout r7 = (SmartRefreshLayout) androidx.viewbinding.b.a(r10, R.id.refreshLayout);
        if (r7 == null) goto L17;
        r0 = R.id.rvList;
        YYRecyclerView r8 = (YYRecyclerView) androidx.viewbinding.b.a(r10, R.id.rvList);
        if (r8 == null) goto L17;
        r0 = R.id.tvCreate;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvCreate);
        if (r9 == null) goto L17;
        return new i(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_channel_act_mine_page, r2);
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
