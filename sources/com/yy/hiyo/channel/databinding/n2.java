package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class n2 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final Group c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final h2 f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYRelativeLayout i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    private n2(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull Group r3, @NonNull RecycleImageView r4, @NonNull h2 r5, @NonNull YYView r6, @NonNull YYTextView r7, @NonNull YYRelativeLayout r8, @NonNull YYTextView r9, @NonNull YYTextView r10) {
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
    public static n2 a(@NonNull View r13) {
        int r0 = R.id.back_iv;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.back_iv);
        if (r4 == null) goto L23;
        r0 = R.id.gp_searchtip;
        Group r5 = (Group) androidx.viewbinding.b.a(r13, R.id.gp_searchtip);
        if (r5 == null) goto L23;
        r0 = R.id.iv_search;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.iv_search);
        if (r6 == null) goto L23;
        r0 = R.id.layout_channel_search_bar;
        View r1 = androidx.viewbinding.b.a(r13, R.id.layout_channel_search_bar);
        if (r1 == null) goto L23;
        h2 r7 = h2.a(r1);
        r0 = R.id.placeholder_view;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r13, R.id.placeholder_view);
        if (r8 == null) goto L23;
        r0 = R.id.right_tv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.right_tv);
        if (r9 == null) goto L23;
        r0 = R.id.title_bar_rl;
        YYRelativeLayout r10 = (YYRelativeLayout) androidx.viewbinding.b.a(r13, R.id.title_bar_rl);
        if (r10 == null) goto L23;
        r0 = R.id.title_tv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.title_tv);
        if (r11 == null) goto L23;
        r0 = R.id.tv_search;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_search);
        if (r12 == null) goto L23;
        return new n2((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_view_member_list_topbar, r3, false);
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
