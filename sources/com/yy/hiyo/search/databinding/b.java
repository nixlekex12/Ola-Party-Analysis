package com.yy.hiyo.search.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.game.base.widget.label.GameFlowLayout;
import com.yy.hiyo.search.ui.newui.NSearchInputAssociateView;
import com.yy.hiyo.search.ui.window.NewSearchHistoryFlowLayout;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final NewSearchHistoryFlowLayout c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final GameFlowLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final GameFlowLayout h;

    @NonNull
    public final YYLinearLayout i;

    @NonNull
    public final NSearchInputAssociateView j;

    @NonNull
    public final NestedScrollView k;

    @NonNull
    public final YYPlaceHolderView l;

    @NonNull
    public final YYPlaceHolderView m;

    private b(@NonNull YYLinearLayout r1, @NonNull YYImageView r2, @NonNull NewSearchHistoryFlowLayout r3, @NonNull YYTextView r4, @NonNull GameFlowLayout r5, @NonNull YYTextView r6, @NonNull GameFlowLayout r7, @NonNull YYLinearLayout r8, @NonNull NSearchInputAssociateView r9, @NonNull NestedScrollView r10, @NonNull YYPlaceHolderView r11, @NonNull YYPlaceHolderView r12) {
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
    }

    @NonNull
    public static b a(@NonNull View r15) {
        int r0 = R.id.delete_history_iv;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.delete_history_iv);
        if (r4 == null) goto L27;
        r0 = R.id.history_flow_layout;
        NewSearchHistoryFlowLayout r5 = (NewSearchHistoryFlowLayout) androidx.viewbinding.b.a(r15, R.id.history_flow_layout);
        if (r5 == null) goto L27;
        r0 = R.id.hotSearchTitleTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.hotSearchTitleTv);
        if (r6 == null) goto L27;
        r0 = R.id.hotTagFl;
        GameFlowLayout r7 = (GameFlowLayout) androidx.viewbinding.b.a(r15, R.id.hotTagFl);
        if (r7 == null) goto L27;
        r0 = R.id.hotTagTitleTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.hotTagTitleTv);
        if (r8 == null) goto L27;
        r0 = R.id.hot_word_flow_layout;
        GameFlowLayout r9 = (GameFlowLayout) androidx.viewbinding.b.a(r15, R.id.hot_word_flow_layout);
        if (r9 == null) goto L27;
        r0 = R.id.lhsp_history_layout;
        YYLinearLayout r10 = (YYLinearLayout) androidx.viewbinding.b.a(r15, R.id.lhsp_history_layout);
        if (r10 == null) goto L27;
        r0 = R.id.lhspn_associate;
        NSearchInputAssociateView r11 = (NSearchInputAssociateView) androidx.viewbinding.b.a(r15, R.id.lhspn_associate);
        if (r11 == null) goto L27;
        r0 = R.id.main_content;
        NestedScrollView r12 = (NestedScrollView) androidx.viewbinding.b.a(r15, R.id.main_content);
        if (r12 == null) goto L27;
        r0 = R.id.recommendChannelContainer;
        YYPlaceHolderView r13 = (YYPlaceHolderView) androidx.viewbinding.b.a(r15, R.id.recommendChannelContainer);
        if (r13 == null) goto L27;
        r0 = R.id.recommend_voice_room;
        YYPlaceHolderView r14 = (YYPlaceHolderView) androidx.viewbinding.b.a(r15, R.id.recommend_voice_room);
        if (r14 == null) goto L27;
        return new b((YYLinearLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_home_search_page_new, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
