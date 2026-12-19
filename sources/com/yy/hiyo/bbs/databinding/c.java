package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final RoundImageView f;

    @NonNull
    public final YYPlaceHolderView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    private c(@NonNull YYConstraintLayout r1, @NonNull RoundImageView r2, @NonNull RoundImageView r3, @NonNull RoundImageView r4, @NonNull RoundImageView r5, @NonNull YYPlaceHolderView r6, @NonNull RecycleImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10) {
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
    public static c a(@NonNull View r13) {
        int r0 = R.id.coverA;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r13, R.id.coverA);
        if (r4 == null) goto L23;
        r0 = R.id.coverB;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r13, R.id.coverB);
        if (r5 == null) goto L23;
        r0 = R.id.coverC;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r13, R.id.coverC);
        if (r6 == null) goto L23;
        r0 = R.id.coverD;
        RoundImageView r7 = (RoundImageView) androidx.viewbinding.b.a(r13, R.id.coverD);
        if (r7 == null) goto L23;
        r0 = R.id.creatorHolder;
        YYPlaceHolderView r8 = (YYPlaceHolderView) androidx.viewbinding.b.a(r13, R.id.creatorHolder);
        if (r8 == null) goto L23;
        r0 = R.id.iconArrow;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.iconArrow);
        if (r9 == null) goto L23;
        r0 = R.id.rankText;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.rankText);
        if (r10 == null) goto L23;
        r0 = R.id.subTitle;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.subTitle);
        if (r11 == null) goto L23;
        r0 = R.id.title;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.title);
        if (r12 == null) goto L23;
        return new c((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.bbs_item_square_tag_rank, r3, false);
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
