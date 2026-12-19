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
public final class e3 implements androidx.viewbinding.a {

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
    public final YYImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final YYRelativeLayout j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    private e3(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull Group r3, @NonNull RecycleImageView r4, @NonNull h2 r5, @NonNull YYImageView r6, @NonNull YYTextView r7, @NonNull YYView r8, @NonNull YYRelativeLayout r9, @NonNull YYTextView r10, @NonNull YYTextView r11) {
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
    public static e3 a(@NonNull View r14) {
        int r0 = R.id.back_iv;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.back_iv);
        if (r4 == null) goto L25;
        r0 = R.id.gp_searchtip;
        Group r5 = (Group) androidx.viewbinding.b.a(r14, R.id.gp_searchtip);
        if (r5 == null) goto L25;
        r0 = R.id.iv_search;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.iv_search);
        if (r6 == null) goto L25;
        r0 = R.id.layout_channel_search_bar;
        View r1 = androidx.viewbinding.b.a(r14, R.id.layout_channel_search_bar);
        if (r1 == null) goto L25;
        h2 r7 = h2.a(r1);
        r0 = R.id.managerImg;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.managerImg);
        if (r8 == null) goto L25;
        r0 = R.id.right_tv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.right_tv);
        if (r9 == null) goto L25;
        r0 = R.id.searchBg;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r14, R.id.searchBg);
        if (r10 == null) goto L25;
        r0 = R.id.title_bar_rl;
        YYRelativeLayout r11 = (YYRelativeLayout) androidx.viewbinding.b.a(r14, R.id.title_bar_rl);
        if (r11 == null) goto L25;
        r0 = R.id.title_tv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.title_tv);
        if (r12 == null) goto L25;
        r0 = R.id.tv_search;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tv_search);
        if (r13 == null) goto L25;
        return new e3((YYConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e3 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_family_search_bar, r3, false);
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
