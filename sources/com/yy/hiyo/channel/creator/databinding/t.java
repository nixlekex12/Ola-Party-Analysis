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
public final class t implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final Guideline b;

    @NonNull
    public final Guideline c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYConstraintLayout i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    private t(@NonNull YYConstraintLayout r1, @NonNull Guideline r2, @NonNull Guideline r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull RecycleImageView r6, @NonNull RecycleImageView r7, @NonNull YYConstraintLayout r8, @NonNull YYTextView r9, @NonNull YYTextView r10) {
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
    public static t a(@NonNull View r13) {
        int r0 = R.id.guidelineLeft;
        Guideline r4 = (Guideline) androidx.viewbinding.b.a(r13, R.id.guidelineLeft);
        if (r4 == null) goto L23;
        r0 = R.id.guidelineRight;
        Guideline r5 = (Guideline) androidx.viewbinding.b.a(r13, R.id.guidelineRight);
        if (r5 == null) goto L23;
        r0 = R.id.itemBgOne;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.itemBgOne);
        if (r6 == null) goto L23;
        r0 = R.id.itemBgTwo;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.itemBgTwo);
        if (r7 == null) goto L23;
        r0 = R.id.itemIvOne;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.itemIvOne);
        if (r8 == null) goto L23;
        r0 = R.id.itemIvTwo;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.itemIvTwo);
        if (r9 == null) goto L23;
        r0 = R.id.lySeatContainer;
        YYConstraintLayout r10 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.lySeatContainer);
        if (r10 == null) goto L23;
        r0 = R.id.tenTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tenTv);
        if (r11 == null) goto L23;
        r0 = R.id.twelveTv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.twelveTv);
        if (r12 == null) goto L23;
        return new t((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_seat_has_anchor_page, r3, false);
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
