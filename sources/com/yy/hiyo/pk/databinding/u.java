package com.yy.hiyo.pk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes8.dex */
public final class u implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYEditText b;

    @NonNull
    public final SmartRefreshLayout c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYRecyclerView g;

    @NonNull
    public final CommonStatusLayout h;

    @NonNull
    public final YYView i;

    @NonNull
    public final YYView j;

    private u(@NonNull YYConstraintLayout r1, @NonNull YYEditText r2, @NonNull SmartRefreshLayout r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYRecyclerView r6, @NonNull CommonStatusLayout r7, @NonNull YYView r8, @NonNull YYView r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static u a(@NonNull View r12) {
        int r0 = R.id.et_input;
        YYEditText r4 = (YYEditText) androidx.viewbinding.b.a(r12, R.id.et_input);
        if (r4 == null) goto L21;
        r0 = R.id.inviteListSRL;
        SmartRefreshLayout r5 = (SmartRefreshLayout) androidx.viewbinding.b.a(r12, R.id.inviteListSRL);
        if (r5 == null) goto L21;
        r0 = R.id.iv_back;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.iv_back);
        if (r6 == null) goto L21;
        r0 = R.id.iv_clear;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.iv_clear);
        if (r7 == null) goto L21;
        r0 = R.id.recyclerView;
        YYRecyclerView r8 = (YYRecyclerView) androidx.viewbinding.b.a(r12, R.id.recyclerView);
        if (r8 == null) goto L21;
        r0 = R.id.searchStatusLayout;
        CommonStatusLayout r9 = (CommonStatusLayout) androidx.viewbinding.b.a(r12, R.id.searchStatusLayout);
        if (r9 == null) goto L21;
        r0 = R.id.status_bar;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r12, R.id.status_bar);
        if (r10 == null) goto L21;
        r0 = R.id.titleBg;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r12, R.id.titleBg);
        if (r11 == null) goto L21;
        return new u((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static u c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_pk_search_panel, r3, false);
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
