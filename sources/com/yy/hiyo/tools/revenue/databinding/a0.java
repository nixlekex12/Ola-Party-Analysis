package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class a0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYRecyclerView h;

    @NonNull
    public final CommonStatusLayout i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final YYView k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    private a0(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull YYImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYImageView r6, @NonNull YYRecyclerView r7, @NonNull CommonStatusLayout r8, @NonNull RecycleImageView r9, @NonNull YYView r10, @NonNull YYImageView r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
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
    public static a0 a(@NonNull View r17) {
        int r1 = R.id.avatarImg;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r17, R.id.avatarImg);
        if (r5 == null) goto L29;
        r1 = R.id.bottomBgImg;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.bottomBgImg);
        if (r6 == null) goto L29;
        r1 = R.id.nickTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.nickTv);
        if (r7 == null) goto L29;
        r1 = R.id.peopleNumTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.peopleNumTv);
        if (r8 == null) goto L29;
        r1 = R.id.questionImg;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.questionImg);
        if (r9 == null) goto L29;
        r1 = R.id.rv_rank;
        YYRecyclerView r10 = (YYRecyclerView) androidx.viewbinding.b.a(r17, R.id.rv_rank);
        if (r10 == null) goto L29;
        r1 = R.id.statuslayout;
        CommonStatusLayout r11 = (CommonStatusLayout) androidx.viewbinding.b.a(r17, R.id.statuslayout);
        if (r11 == null) goto L29;
        r1 = R.id.topBgImg;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.topBgImg);
        if (r12 == null) goto L29;
        r1 = R.id.topLine;
        YYView r13 = (YYView) androidx.viewbinding.b.a(r17, R.id.topLine);
        if (r13 == null) goto L29;
        r1 = R.id.totalImg;
        YYImageView r14 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.totalImg);
        if (r14 == null) goto L29;
        r1 = R.id.totalTitleTv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.totalTitleTv);
        if (r15 == null) goto L29;
        r1 = R.id.totalTv;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.totalTv);
        if (r16 == null) goto L29;
        return new a0((YYConstraintLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static a0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_send_num_rank, r3, false);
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
