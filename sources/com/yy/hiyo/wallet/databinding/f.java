package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final Guideline g;

    @NonNull
    public final CircleImageView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final CircleImageView k;

    @NonNull
    public final YYView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYRecyclerView o;

    @NonNull
    public final YYTextView p;

    private f(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYView r4, @NonNull YYView r5, @NonNull Guideline r6, @NonNull CircleImageView r7, @NonNull YYView r8, @NonNull YYImageView r9, @NonNull CircleImageView r10, @NonNull YYView r11, @NonNull YYTextView r12, @NonNull YYTextView r13, @NonNull YYRecyclerView r14, @NonNull YYTextView r15) {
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
        this.p = r15;
    }

    @NonNull
    public static f a(@NonNull View r17) {
        int r0 = R.id.avatarBorderLeftImg;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.avatarBorderLeftImg);
        if (r2 == null) goto L33;
        r0 = R.id.avatarBorderRightImg;
        YYImageView r3 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.avatarBorderRightImg);
        if (r3 == null) goto L33;
        r0 = R.id.bgView;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r17, R.id.bgView);
        if (r4 == null) goto L33;
        r0 = R.id.divideLine;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r17, R.id.divideLine);
        if (r5 == null) goto L33;
        r0 = R.id.guideline;
        Guideline r6 = (Guideline) androidx.viewbinding.b.a(r17, R.id.guideline);
        if (r6 == null) goto L33;
        r0 = R.id.leftAvatar;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r17, R.id.leftAvatar);
        if (r7 == null) goto L33;
        r0 = R.id.leftLine;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r17, R.id.leftLine);
        if (r8 == null) goto L33;
        r0 = R.id.questionImg;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.questionImg);
        if (r9 == null) goto L33;
        r0 = R.id.rightAvatar;
        CircleImageView r10 = (CircleImageView) androidx.viewbinding.b.a(r17, R.id.rightAvatar);
        if (r10 == null) goto L33;
        r0 = R.id.rightLine;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r17, R.id.rightLine);
        if (r11 == null) goto L33;
        r0 = R.id.tvAgree;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvAgree);
        if (r12 == null) goto L33;
        r0 = R.id.tvContent;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvContent);
        if (r13 == null) goto L33;
        r0 = R.id.tvRecy;
        YYRecyclerView r14 = (YYRecyclerView) androidx.viewbinding.b.a(r17, R.id.tvRecy);
        if (r14 == null) goto L33;
        r0 = R.id.tvTittle;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvTittle);
        if (r15 == null) goto L33;
        return new f(r17, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15);
    L33:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_ai_cim_pack_dialog, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
