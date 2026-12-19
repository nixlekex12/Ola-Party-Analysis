package com.yy.hiyo.channel.creator.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class u implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final Guideline c;

    @NonNull
    public final Guideline d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final RecycleImageView k;

    @NonNull
    public final YYConstraintLayout l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    private u(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull Guideline r3, @NonNull Guideline r4, @NonNull RecycleImageView r5, @NonNull RecycleImageView r6, @NonNull RecycleImageView r7, @NonNull RecycleImageView r8, @NonNull RecycleImageView r9, @NonNull RecycleImageView r10, @NonNull YYConstraintLayout r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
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
    public static u a(@NonNull View r17) {
        int r1 = R.id.eightTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.eightTv);
        if (r5 == null) goto L29;
        r1 = R.id.guidelineLeft;
        Guideline r6 = (Guideline) androidx.viewbinding.b.a(r17, R.id.guidelineLeft);
        if (r6 == null) goto L29;
        r1 = R.id.guidelineRight;
        Guideline r7 = (Guideline) androidx.viewbinding.b.a(r17, R.id.guidelineRight);
        if (r7 == null) goto L29;
        r1 = R.id.itemBgOne;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.itemBgOne);
        if (r8 == null) goto L29;
        r1 = R.id.itemBgThree;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.itemBgThree);
        if (r9 == null) goto L29;
        r1 = R.id.itemBgTwo;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.itemBgTwo);
        if (r10 == null) goto L29;
        r1 = R.id.itemIvOne;
        RecycleImageView r11 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.itemIvOne);
        if (r11 == null) goto L29;
        r1 = R.id.itemIvThree;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.itemIvThree);
        if (r12 == null) goto L29;
        r1 = R.id.itemIvTwo;
        RecycleImageView r13 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.itemIvTwo);
        if (r13 == null) goto L29;
        r1 = R.id.lySeatContainer;
        YYConstraintLayout r14 = (YYConstraintLayout) androidx.viewbinding.b.a(r17, R.id.lySeatContainer);
        if (r14 == null) goto L29;
        r1 = R.id.tenTv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tenTv);
        if (r15 == null) goto L29;
        r1 = R.id.twelveTv;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.twelveTv);
        if (r16 == null) goto L29;
        return new u((YYConstraintLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static u c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_seat_no_anchor_page, r3, false);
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
