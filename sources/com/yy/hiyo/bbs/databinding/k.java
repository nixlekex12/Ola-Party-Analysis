package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final YYTextView d;

    private k(@NonNull YYRelativeLayout r1, @NonNull YYImageView r2, @NonNull YYRecyclerView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static k a(@NonNull View r4) {
        int r0 = R.id.bbsTagSearchClearBtn;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.bbsTagSearchClearBtn);
        if (r1 == null) goto L11;
        r0 = R.id.bbsTagSearchHistoryList;
        YYRecyclerView r2 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.bbsTagSearchHistoryList);
        if (r2 == null) goto L11;
        r0 = R.id.bbsTagSearchHistoryTitle;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.bbsTagSearchHistoryTitle);
        if (r3 == null) goto L11;
        return new k((YYRelativeLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static k d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.bbs_tag_search_history_state, r3, false);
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
