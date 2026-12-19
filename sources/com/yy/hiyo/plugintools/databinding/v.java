package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class v implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundConerImageView b;

    @NonNull
    public final Guideline c;

    @NonNull
    public final YYView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private v(@NonNull YYConstraintLayout r1, @NonNull RoundConerImageView r2, @NonNull Guideline r3, @NonNull YYView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static v a(@NonNull View r10) {
        int r0 = R.id.avatarIv;
        RoundConerImageView r4 = (RoundConerImageView) androidx.viewbinding.b.a(r10, R.id.avatarIv);
        if (r4 == null) goto L17;
        r0 = R.id.guideline;
        Guideline r5 = (Guideline) androidx.viewbinding.b.a(r10, R.id.guideline);
        if (r5 == null) goto L17;
        r0 = R.id.myRankBg;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r10, R.id.myRankBg);
        if (r6 == null) goto L17;
        r0 = R.id.nickTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.nickTv);
        if (r7 == null) goto L17;
        r0 = R.id.rankNumTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.rankNumTv);
        if (r8 == null) goto L17;
        r0 = R.id.scoreTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.scoreTv);
        if (r9 == null) goto L17;
        return new v((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_vh_bomb_rank_item, r3, false);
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
