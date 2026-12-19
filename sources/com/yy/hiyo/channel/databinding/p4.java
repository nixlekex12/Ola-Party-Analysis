package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.component.youtubeshare.search.SearchWebViewPage;

/* JADX INFO: loaded from: classes7.dex */
public final class p4 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYToolBar h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYView j;

    @NonNull
    public final SearchWebViewPage k;

    private p4(@NonNull YYConstraintLayout r1, @NonNull YYFrameLayout r2, @NonNull YYImageView r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYToolBar r7, @NonNull YYTextView r8, @NonNull YYView r9, @NonNull SearchWebViewPage r10) {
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
    }

    @NonNull
    public static p4 a(@NonNull View r13) {
        int r0 = R.id.fl_container;
        YYFrameLayout r4 = (YYFrameLayout) androidx.viewbinding.b.a(r13, R.id.fl_container);
        if (r4 == null) goto L23;
        r0 = R.id.img_arrow_left;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.img_arrow_left);
        if (r5 == null) goto L23;
        r0 = R.id.img_arrow_refresh;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.img_arrow_refresh);
        if (r6 == null) goto L23;
        r0 = R.id.img_arrow_right;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.img_arrow_right);
        if (r7 == null) goto L23;
        r0 = R.id.img_web_more;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.img_web_more);
        if (r8 == null) goto L23;
        r0 = R.id.toolBar;
        YYToolBar r9 = (YYToolBar) androidx.viewbinding.b.a(r13, R.id.toolBar);
        if (r9 == null) goto L23;
        r0 = R.id.tv_confirm;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_confirm);
        if (r10 == null) goto L23;
        r0 = R.id.view_line;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r13, R.id.view_line);
        if (r11 == null) goto L23;
        r0 = R.id.wv_share_search;
        SearchWebViewPage r12 = (SearchWebViewPage) androidx.viewbinding.b.a(r13, R.id.wv_share_search);
        if (r12 == null) goto L23;
        return new p4((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static p4 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_share_link_search_page, r3, false);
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
