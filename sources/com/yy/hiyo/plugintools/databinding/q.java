package com.yy.hiyo.plugintools.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class q implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final ConstraintLayout b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final HeadFrameImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYLinearLayout h;

    @NonNull
    public final ConstraintLayout i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final HeadFrameImageView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYLinearLayout n;

    private q(@NonNull ConstraintLayout r1, @NonNull ConstraintLayout r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull HeadFrameImageView r5, @NonNull YYTextView r6, @NonNull YYLinearLayout r7, @NonNull ConstraintLayout r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull HeadFrameImageView r11, @NonNull YYTextView r12, @NonNull YYLinearLayout r13) {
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
    public static q a(@NonNull View r17) {
        int r1 = R.id.rankUserFirstLy;
        ConstraintLayout r5 = (ConstraintLayout) androidx.viewbinding.b.a(r17, R.id.rankUserFirstLy);
        if (r5 == null) goto L29;
        r1 = R.id.rankUserOneCharmTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.rankUserOneCharmTv);
        if (r6 == null) goto L29;
        r1 = R.id.rankUserOneDefaultTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.rankUserOneDefaultTv);
        if (r7 == null) goto L29;
        r1 = R.id.rankUserOneHeadImg;
        HeadFrameImageView r8 = (HeadFrameImageView) androidx.viewbinding.b.a(r17, R.id.rankUserOneHeadImg);
        if (r8 == null) goto L29;
        r1 = R.id.rankUserOneNickTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.rankUserOneNickTv);
        if (r9 == null) goto L29;
        r1 = R.id.rankUserOneValueTv;
        YYLinearLayout r10 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.rankUserOneValueTv);
        if (r10 == null) goto L29;
        r1 = R.id.rankUserSecondLy;
        ConstraintLayout r11 = (ConstraintLayout) androidx.viewbinding.b.a(r17, R.id.rankUserSecondLy);
        if (r11 == null) goto L29;
        r1 = R.id.rankUserTwoCharmTv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.rankUserTwoCharmTv);
        if (r12 == null) goto L29;
        r1 = R.id.rankUserTwoDefaultTv;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.rankUserTwoDefaultTv);
        if (r13 == null) goto L29;
        r1 = R.id.rankUserTwoHeadImg;
        HeadFrameImageView r14 = (HeadFrameImageView) androidx.viewbinding.b.a(r17, R.id.rankUserTwoHeadImg);
        if (r14 == null) goto L29;
        r1 = R.id.rankUserTwoNickTv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.rankUserTwoNickTv);
        if (r15 == null) goto L29;
        r1 = R.id.rankUserTwoValueTv;
        YYLinearLayout r16 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.rankUserTwoValueTv);
        if (r16 == null) goto L29;
        return new q((ConstraintLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
