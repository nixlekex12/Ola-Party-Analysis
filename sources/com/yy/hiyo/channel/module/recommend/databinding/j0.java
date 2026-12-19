package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.module.recommend.multivideo.MatchTabView;

/* JADX INFO: loaded from: classes7.dex */
public final class j0 implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final MatchTabView c;

    @NonNull
    public final MatchTabView d;

    @NonNull
    public final MatchTabView f;

    @NonNull
    public final YYConstraintLayout g;

    private j0(@NonNull YYFrameLayout r1, @NonNull YYFrameLayout r2, @NonNull MatchTabView r3, @NonNull MatchTabView r4, @NonNull MatchTabView r5, @NonNull YYConstraintLayout r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static j0 a(@NonNull View r9) {
        int r0 = R.id.btn_goto_match;
        YYFrameLayout r4 = (YYFrameLayout) androidx.viewbinding.b.a(r9, R.id.btn_goto_match);
        if (r4 == null) goto L15;
        r0 = R.id.fl_hot;
        MatchTabView r5 = (MatchTabView) androidx.viewbinding.b.a(r9, R.id.fl_hot);
        if (r5 == null) goto L15;
        r0 = R.id.fl_love;
        MatchTabView r6 = (MatchTabView) androidx.viewbinding.b.a(r9, R.id.fl_love);
        if (r6 == null) goto L15;
        r0 = R.id.fl_nearby;
        MatchTabView r7 = (MatchTabView) androidx.viewbinding.b.a(r9, R.id.fl_nearby);
        if (r7 == null) goto L15;
        r0 = R.id.tab_container;
        YYConstraintLayout r8 = (YYConstraintLayout) androidx.viewbinding.b.a(r9, R.id.tab_container);
        if (r8 == null) goto L15;
        return new j0((YYFrameLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_multi_video_match_view, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
