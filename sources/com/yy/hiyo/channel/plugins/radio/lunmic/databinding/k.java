package com.yy.hiyo.channel.plugins.radio.lunmic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYConstraintLayout i;

    @NonNull
    public final YYRecyclerView j;

    @NonNull
    public final YYTextView k;

    private k(@NonNull YYFrameLayout r1, @NonNull YYTextView r2, @NonNull YYConstraintLayout r3, @NonNull YYTextView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYConstraintLayout r8, @NonNull YYRecyclerView r9, @NonNull YYTextView r10) {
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
    public static k a(@NonNull View r13) {
        int r0 = R.id.btnSelect;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.btnSelect);
        if (r4 == null) goto L23;
        r0 = R.id.dateContainer;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.dateContainer);
        if (r5 == null) goto L23;
        r0 = R.id.dateTxt;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.dateTxt);
        if (r6 == null) goto L23;
        r0 = R.id.iconClose;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.iconClose);
        if (r7 == null) goto L23;
        r0 = R.id.iconNext;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.iconNext);
        if (r8 == null) goto L23;
        r0 = R.id.iconPre;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.iconPre);
        if (r9 == null) goto L23;
        r0 = R.id.selectorRootView;
        YYConstraintLayout r10 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.selectorRootView);
        if (r10 == null) goto L23;
        r0 = R.id.timeListView;
        YYRecyclerView r11 = (YYRecyclerView) androidx.viewbinding.b.a(r13, R.id.timeListView);
        if (r11 == null) goto L23;
        r0 = R.id.title;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.title);
        if (r12 == null) goto L23;
        return new k((YYFrameLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_time_selector_panel, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
