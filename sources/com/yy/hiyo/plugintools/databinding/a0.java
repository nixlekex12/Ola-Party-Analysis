package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class a0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYConstraintLayout h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYConstraintLayout k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final YYConstraintLayout m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    private a0(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYView r3, @NonNull YYTextView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYConstraintLayout r7, @NonNull YYImageView r8, @NonNull YYImageView r9, @NonNull YYConstraintLayout r10, @NonNull YYImageView r11, @NonNull YYConstraintLayout r12, @NonNull YYTextView r13, @NonNull YYTextView r14) {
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
    public static a0 a(@NonNull View r16) {
        int r0 = R.id.typeBackIv;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r16, R.id.typeBackIv);
        if (r2 == null) goto L31;
        r0 = R.id.typeBgBottom;
        YYView r3 = (YYView) androidx.viewbinding.b.a(r16, R.id.typeBgBottom);
        if (r3 == null) goto L31;
        r0 = R.id.typeBottomTv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.typeBottomTv);
        if (r4 == null) goto L31;
        r0 = R.id.typeCristalIv;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r16, R.id.typeCristalIv);
        if (r5 == null) goto L31;
        r0 = R.id.typeCristalLogoIv;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r16, R.id.typeCristalLogoIv);
        if (r6 == null) goto L31;
        r0 = R.id.typeCristalLy;
        YYConstraintLayout r7 = (YYConstraintLayout) androidx.viewbinding.b.a(r16, R.id.typeCristalLy);
        if (r7 == null) goto L31;
        r0 = R.id.typeGiftIv;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r16, R.id.typeGiftIv);
        if (r8 == null) goto L31;
        r0 = R.id.typeGiftLogoIv;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r16, R.id.typeGiftLogoIv);
        if (r9 == null) goto L31;
        r0 = R.id.typeGiftLy;
        YYConstraintLayout r10 = (YYConstraintLayout) androidx.viewbinding.b.a(r16, R.id.typeGiftLy);
        if (r10 == null) goto L31;
        r0 = R.id.typeNormalIv;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r16, R.id.typeNormalIv);
        if (r11 == null) goto L31;
        r0 = R.id.typeNormalLy;
        YYConstraintLayout r12 = (YYConstraintLayout) androidx.viewbinding.b.a(r16, R.id.typeNormalLy);
        if (r12 == null) goto L31;
        r0 = R.id.typeTipsTv;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.typeTipsTv);
        if (r13 == null) goto L31;
        r0 = R.id.typeTitleTv;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r16, R.id.typeTitleTv);
        if (r14 == null) goto L31;
        return new a0(r16, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L31:
        throw new NullPointerException("Missing required view with ID: ".concat(r16.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_vote_intro_type, r2);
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
