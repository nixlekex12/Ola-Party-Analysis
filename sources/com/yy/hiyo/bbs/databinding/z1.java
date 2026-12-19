package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.widget.MarqueeTextView;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.view.PostFilterView;

/* JADX INFO: loaded from: classes6.dex */
public final class z1 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final PostFilterView b;

    @NonNull
    public final CommonPostListView c;

    @NonNull
    public final MarqueeTextView d;

    private z1(@NonNull View r1, @NonNull PostFilterView r2, @NonNull CommonPostListView r3, @NonNull MarqueeTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static z1 a(@NonNull View r4) {
        int r0 = R.id.filterLayout;
        PostFilterView r1 = (PostFilterView) androidx.viewbinding.b.a(r4, R.id.filterLayout);
        if (r1 == null) goto L11;
        r0 = R.id.postListView;
        CommonPostListView r2 = (CommonPostListView) androidx.viewbinding.b.a(r4, R.id.postListView);
        if (r2 == null) goto L11;
        r0 = R.id.tipTv;
        MarqueeTextView r3 = (MarqueeTextView) androidx.viewbinding.b.a(r4, R.id.tipTv);
        if (r3 == null) goto L11;
        return new z1(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static z1 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_tag_detail_post_page, r2);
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
