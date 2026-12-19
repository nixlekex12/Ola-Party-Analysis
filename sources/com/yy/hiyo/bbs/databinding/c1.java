package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes6.dex */
public final class c1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final CommonStatusLayout c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYRecyclerView f;

    @NonNull
    public final SmartRefreshLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final YYConstraintLayout j;

    private c1(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull CommonStatusLayout r3, @NonNull RecycleImageView r4, @NonNull YYRecyclerView r5, @NonNull SmartRefreshLayout r6, @NonNull YYTextView r7, @NonNull YYView r8, @NonNull YYConstraintLayout r9) {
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
    public static c1 a(@NonNull View r12) {
        int r0 = R.id.backIv;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.backIv);
        if (r4 == null) goto L21;
        r0 = R.id.ly_status;
        CommonStatusLayout r5 = (CommonStatusLayout) androidx.viewbinding.b.a(r12, R.id.ly_status);
        if (r5 == null) goto L21;
        r0 = R.id.moreIv;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.moreIv);
        if (r6 == null) goto L21;
        r0 = R.id.rv_content;
        YYRecyclerView r7 = (YYRecyclerView) androidx.viewbinding.b.a(r12, R.id.rv_content);
        if (r7 == null) goto L21;
        r0 = R.id.srl_content;
        SmartRefreshLayout r8 = (SmartRefreshLayout) androidx.viewbinding.b.a(r12, R.id.srl_content);
        if (r8 == null) goto L21;
        r0 = R.id.title;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.title);
        if (r9 == null) goto L21;
        r0 = R.id.topDivider;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r12, R.id.topDivider);
        if (r10 == null) goto L21;
        r0 = R.id.topLayout;
        YYConstraintLayout r11 = (YYConstraintLayout) androidx.viewbinding.b.a(r12, R.id.topLayout);
        if (r11 == null) goto L21;
        return new c1((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c1 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static c1 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_location_more, r3, false);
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
