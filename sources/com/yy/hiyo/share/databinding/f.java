package com.yy.hiyo.share.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final Barrier b;

    @NonNull
    public final YYView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final YYEditText f;

    @NonNull
    public final Guideline g;

    @NonNull
    public final RoundConerImageView h;

    @NonNull
    public final RoundConerImageView i;

    @NonNull
    public final YYView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    private f(@NonNull YYConstraintLayout r1, @NonNull Barrier r2, @NonNull YYView r3, @NonNull CircleImageView r4, @NonNull YYEditText r5, @NonNull Guideline r6, @NonNull RoundConerImageView r7, @NonNull RoundConerImageView r8, @NonNull YYView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13, @NonNull YYTextView r14) {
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
        this.o = r14;
    }

    @NonNull
    public static f a(@NonNull View r18) {
        int r1 = R.id.barrier;
        Barrier r5 = (Barrier) androidx.viewbinding.b.a(r18, R.id.barrier);
        if (r5 == null) goto L31;
        r1 = R.id.bottomDivider;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r18, R.id.bottomDivider);
        if (r6 == null) goto L31;
        r1 = R.id.civAvatar;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r18, R.id.civAvatar);
        if (r7 == null) goto L31;
        r1 = R.id.etInput;
        YYEditText r8 = (YYEditText) androidx.viewbinding.b.a(r18, R.id.etInput);
        if (r8 == null) goto L31;
        r1 = R.id.guideline;
        Guideline r9 = (Guideline) androidx.viewbinding.b.a(r18, R.id.guideline);
        if (r9 == null) goto L31;
        r1 = R.id.rcivAvatar;
        RoundConerImageView r10 = (RoundConerImageView) androidx.viewbinding.b.a(r18, R.id.rcivAvatar);
        if (r10 == null) goto L31;
        r1 = R.id.rcivCover;
        RoundConerImageView r11 = (RoundConerImageView) androidx.viewbinding.b.a(r18, R.id.rcivCover);
        if (r11 == null) goto L31;
        r1 = R.id.topDivider;
        YYView r12 = (YYView) androidx.viewbinding.b.a(r18, R.id.topDivider);
        if (r12 == null) goto L31;
        r1 = R.id.tvCancel;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tvCancel);
        if (r13 == null) goto L31;
        r1 = R.id.tvContent;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tvContent);
        if (r14 == null) goto L31;
        r1 = R.id.tvName;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tvName);
        if (r15 == null) goto L31;
        r1 = R.id.tvSend;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tvSend);
        if (r16 == null) goto L31;
        r1 = R.id.tvTitle;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tvTitle);
        if (r17 == null) goto L31;
        return new f((YYConstraintLayout) r18, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    L31:
        throw new NullPointerException("Missing required view with ID: ".concat(r18.getResources().getResourceName(r1)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_dialog_share_to, r3, false);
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
