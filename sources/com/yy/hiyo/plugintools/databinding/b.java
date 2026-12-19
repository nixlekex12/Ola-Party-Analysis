package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.plugintools.bomb.ui.rank.MyRankView;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final MyRankView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYTextView g;

    private b(@NonNull YYConstraintLayout r1, @NonNull MyRankView r2, @NonNull YYRecyclerView r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static b a(@NonNull View r9) {
        int r0 = R.id.myRankV;
        MyRankView r4 = (MyRankView) androidx.viewbinding.b.a(r9, R.id.myRankV);
        if (r4 == null) goto L15;
        r0 = R.id.rankListRv;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.rankListRv);
        if (r5 == null) goto L15;
        r0 = R.id.ruleIv;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.ruleIv);
        if (r6 == null) goto L15;
        r0 = R.id.wordBackIv;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.wordBackIv);
        if (r7 == null) goto L15;
        r0 = R.id.wordTitleTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.wordTitleTv);
        if (r8 == null) goto L15;
        return new b((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_bomb_rank_panel, r3, false);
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
