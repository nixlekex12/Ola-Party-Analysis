package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYView h;

    @NonNull
    public final YYRecyclerView i;

    @NonNull
    public final YYConstraintLayout j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final RecycleImageView l;

    @NonNull
    public final YYRecyclerView m;

    @NonNull
    public final YYTextView n;

    private d(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull YYView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYView r6, @NonNull YYView r7, @NonNull YYRecyclerView r8, @NonNull YYConstraintLayout r9, @NonNull YYTextView r10, @NonNull RecycleImageView r11, @NonNull YYRecyclerView r12, @NonNull YYTextView r13) {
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
        this.m = r12;
        this.n = r13;
    }

    @NonNull
    public static d a(@NonNull View r17) {
        int r1 = R.id.bgBottom;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r17, R.id.bgBottom);
        if (r5 == null) goto L29;
        r1 = R.id.bgPanelBottom;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r17, R.id.bgPanelBottom);
        if (r6 == null) goto L29;
        r1 = R.id.bottom_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.bottom_tv);
        if (r7 == null) goto L29;
        r1 = R.id.confirmWordTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.confirmWordTv);
        if (r8 == null) goto L29;
        r1 = R.id.divideLine;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r17, R.id.divideLine);
        if (r9 == null) goto L29;
        r1 = R.id.divideLine1;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r17, R.id.divideLine1);
        if (r10 == null) goto L29;
        r1 = R.id.recy;
        YYRecyclerView r11 = (YYRecyclerView) androidx.viewbinding.b.a(r17, R.id.recy);
        if (r11 == null) goto L29;
        r1 = R.id.selectWordPanel;
        YYConstraintLayout r12 = (YYConstraintLayout) androidx.viewbinding.b.a(r17, R.id.selectWordPanel);
        if (r12 == null) goto L29;
        r1 = R.id.titleTv;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.titleTv);
        if (r13 == null) goto L29;
        r1 = R.id.wordBackIv;
        RecycleImageView r14 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.wordBackIv);
        if (r14 == null) goto L29;
        r1 = R.id.wordListRv;
        YYRecyclerView r15 = (YYRecyclerView) androidx.viewbinding.b.a(r17, R.id.wordListRv);
        if (r15 == null) goto L29;
        r1 = R.id.wordTitleTv;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.wordTitleTv);
        if (r16 == null) goto L29;
        return new d((YYConstraintLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_bomb_setting_panel, r3, false);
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
