package com.yy.hiyo.im.session.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class h1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYRecyclerView f;

    @NonNull
    public final YYConstraintLayout g;

    @NonNull
    public final YYView h;

    private h1(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull RoundImageView r3, @NonNull YYTextView r4, @NonNull YYRecyclerView r5, @NonNull YYConstraintLayout r6, @NonNull YYView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static h1 a(@NonNull View r10) {
        int r0 = R.id.backIcon;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.backIcon);
        if (r4 == null) goto L17;
        r0 = R.id.headerIcon;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r10, R.id.headerIcon);
        if (r5 == null) goto L17;
        r0 = R.id.headerName;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.headerName);
        if (r6 == null) goto L17;
        r0 = R.id.recyclerView;
        YYRecyclerView r7 = (YYRecyclerView) androidx.viewbinding.b.a(r10, R.id.recyclerView);
        if (r7 == null) goto L17;
        r0 = R.id.title_bar;
        YYConstraintLayout r8 = (YYConstraintLayout) androidx.viewbinding.b.a(r10, R.id.title_bar);
        if (r8 == null) goto L17;
        r0 = R.id.titleBg;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r10, R.id.titleBg);
        if (r9 == null) goto L17;
        return new h1((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_official_account, r3, false);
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
