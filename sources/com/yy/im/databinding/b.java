package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYConstraintLayout k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYLinearLayout m;

    @NonNull
    public final YYTextView n;

    private b(@NonNull YYConstraintLayout r1, @NonNull YYLinearLayout r2, @NonNull YYConstraintLayout r3, @NonNull RoundImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull RecycleImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYConstraintLayout r10, @NonNull YYTextView r11, @NonNull YYLinearLayout r12, @NonNull YYTextView r13) {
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
    public static b a(@NonNull View r17) {
        int r1 = R.id.contributionLayout;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.contributionLayout);
        if (r5 == null) goto L29;
        r1 = R.id.im_family_content;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r17, R.id.im_family_content);
        if (r6 == null) goto L29;
        r1 = R.id.im_family_header;
        RoundImageView r7 = (RoundImageView) androidx.viewbinding.b.a(r17, R.id.im_family_header);
        if (r7 == null) goto L29;
        r1 = R.id.im_family_member;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.im_family_member);
        if (r8 == null) goto L29;
        r1 = R.id.im_family_name;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.im_family_name);
        if (r9 == null) goto L29;
        r1 = R.id.im_family_rank;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.im_family_rank);
        if (r10 == null) goto L29;
        r1 = R.id.im_family_rank_first;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.im_family_rank_first);
        if (r11 == null) goto L29;
        r1 = R.id.im_family_rank_second;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.im_family_rank_second);
        if (r12 == null) goto L29;
        r1 = R.id.im_family_score;
        YYConstraintLayout r13 = (YYConstraintLayout) androidx.viewbinding.b.a(r17, R.id.im_family_score);
        if (r13 == null) goto L29;
        r1 = R.id.im_family_title;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.im_family_title);
        if (r14 == null) goto L29;
        r1 = R.id.rankLayout;
        YYLinearLayout r15 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.rankLayout);
        if (r15 == null) goto L29;
        r1 = R.id.tv_more;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tv_more);
        if (r16 == null) goto L29;
        return new b((YYConstraintLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.im_family_result_receive, r3, false);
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
