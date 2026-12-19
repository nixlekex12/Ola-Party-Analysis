package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;

/* JADX INFO: loaded from: classes6.dex */
public final class r1 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final CommonPostListView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final YYView d;

    private r1(@NonNull YYLinearLayout r1, @NonNull CommonPostListView r2, @NonNull YYRecyclerView r3, @NonNull YYView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static r1 a(@NonNull View r4) {
        int r0 = R.id.postListView;
        CommonPostListView r1 = (CommonPostListView) androidx.viewbinding.b.a(r4, R.id.postListView);
        if (r1 == null) goto L11;
        r0 = R.id.rvTypeList;
        YYRecyclerView r2 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.rvTypeList);
        if (r2 == null) goto L11;
        r0 = R.id.viewLine;
        YYView r3 = (YYView) androidx.viewbinding.b.a(r4, R.id.viewLine);
        if (r3 == null) goto L11;
        return new r1((YYLinearLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_square_page, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
