package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes6.dex */
public final class y1 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYView f;

    private y1(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static y1 a(@NonNull View r8) {
        int r0 = R.id.filterIconIv;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.filterIconIv);
        if (r4 == null) goto L13;
        r0 = R.id.filterInfoTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.filterInfoTv);
        if (r5 == null) goto L13;
        r0 = R.id.filterTitleTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.filterTitleTv);
        if (r6 == null) goto L13;
        r0 = R.id.tabDivider;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r8, R.id.tabDivider);
        if (r7 == null) goto L13;
        return new y1(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static y1 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_tag_detail_post_filter, r2);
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
