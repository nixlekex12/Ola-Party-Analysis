package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class y implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final SmartRefreshLayout c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final CommonStatusLayout f;

    @NonNull
    public final YYTextView g;

    private y(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull SmartRefreshLayout r3, @NonNull YYRecyclerView r4, @NonNull CommonStatusLayout r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static y a(@NonNull View r9) {
        int r0 = R.id.closeImg;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.closeImg);
        if (r4 == null) goto L15;
        r0 = R.id.refreshLayout;
        SmartRefreshLayout r5 = (SmartRefreshLayout) androidx.viewbinding.b.a(r9, R.id.refreshLayout);
        if (r5 == null) goto L15;
        r0 = R.id.selectRecy;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.selectRecy);
        if (r6 == null) goto L15;
        r0 = R.id.statusLayout;
        CommonStatusLayout r7 = (CommonStatusLayout) androidx.viewbinding.b.a(r9, R.id.statusLayout);
        if (r7 == null) goto L15;
        r0 = R.id.titleTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.titleTv);
        if (r8 == null) goto L15;
        return new y((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static y c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_diy_materials_panel, r3, false);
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
