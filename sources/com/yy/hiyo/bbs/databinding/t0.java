package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class t0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final Barrier c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final CircleImageView g;

    @NonNull
    public final YYConstraintLayout h;

    @NonNull
    public final YYRecyclerView i;

    @NonNull
    public final YYTextView j;

    private t0(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull Barrier r3, @NonNull CircleImageView r4, @NonNull CircleImageView r5, @NonNull CircleImageView r6, @NonNull YYConstraintLayout r7, @NonNull YYRecyclerView r8, @NonNull YYTextView r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static t0 a(@NonNull View r12) {
        int r0 = R.id.commentArrow;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.commentArrow);
        if (r4 == null) goto L21;
        r0 = R.id.commentBarrier;
        Barrier r5 = (Barrier) androidx.viewbinding.b.a(r12, R.id.commentBarrier);
        if (r5 == null) goto L21;
        r0 = R.id.commentHeaderFirst;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.commentHeaderFirst);
        if (r6 == null) goto L21;
        r0 = R.id.commentHeaderSecond;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.commentHeaderSecond);
        if (r7 == null) goto L21;
        r0 = R.id.commentHeaderThird;
        CircleImageView r8 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.commentHeaderThird);
        if (r8 == null) goto L21;
        r0 = R.id.llCommentCount;
        YYConstraintLayout r9 = (YYConstraintLayout) androidx.viewbinding.b.a(r12, R.id.llCommentCount);
        if (r9 == null) goto L21;
        r0 = R.id.rvCommentList;
        YYRecyclerView r10 = (YYRecyclerView) androidx.viewbinding.b.a(r12, R.id.rvCommentList);
        if (r10 == null) goto L21;
        r0 = R.id.tvCommentCount;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvCommentCount);
        if (r11 == null) goto L21;
        return new t0((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_explicit_comment_list, r3, false);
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
