package com.yy.hiyo.plugintools.databinding;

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

/* JADX INFO: loaded from: classes9.dex */
public final class y implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYRecyclerView k;

    @NonNull
    public final SmartRefreshLayout l;

    private y(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYView r3, @NonNull YYImageView r4, @NonNull YYConstraintLayout r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYImageView r8, @NonNull YYTextView r9, @NonNull YYRecyclerView r10, @NonNull SmartRefreshLayout r11) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
        this.l = r11;
    }

    @NonNull
    public static y a(@NonNull View r14) {
        int r0 = R.id.searchBackIv;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.searchBackIv);
        if (r4 == null) goto L25;
        r0 = R.id.searchBgBottom;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r14, R.id.searchBgBottom);
        if (r5 == null) goto L25;
        r0 = R.id.searchInputIv;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.searchInputIv);
        if (r6 == null) goto L25;
        r0 = R.id.searchInputTv;
        YYConstraintLayout r7 = (YYConstraintLayout) androidx.viewbinding.b.a(r14, R.id.searchInputTv);
        if (r7 == null) goto L25;
        r0 = R.id.searchOkTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.searchOkTv);
        if (r8 == null) goto L25;
        r0 = R.id.searchSelectMicTipsTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.searchSelectMicTipsTv);
        if (r9 == null) goto L25;
        r0 = R.id.searchSelectMicUserIv;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.searchSelectMicUserIv);
        if (r10 == null) goto L25;
        r0 = R.id.searchTitleTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.searchTitleTv);
        if (r11 == null) goto L25;
        r0 = R.id.searchUserListRv;
        YYRecyclerView r12 = (YYRecyclerView) androidx.viewbinding.b.a(r14, R.id.searchUserListRv);
        if (r12 == null) goto L25;
        r0 = R.id.searchUserListSRL;
        SmartRefreshLayout r13 = (SmartRefreshLayout) androidx.viewbinding.b.a(r14, R.id.searchUserListSRL);
        if (r13 == null) goto L25;
        return new y(r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static y b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_vote_intro_select_people, r2);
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
