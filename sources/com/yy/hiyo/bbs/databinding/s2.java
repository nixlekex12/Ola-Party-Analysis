package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.CreateTagBtn;

/* JADX INFO: loaded from: classes6.dex */
public final class s2 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final Barrier b;

    @NonNull
    public final YYView c;

    @NonNull
    public final CreateTagBtn d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final CommonStatusLayout i;

    @NonNull
    public final YYRecyclerView j;

    @NonNull
    public final YYFrameLayout k;

    @NonNull
    public final YYToolBar l;

    @NonNull
    public final YYTextView m;

    private s2(@NonNull YYConstraintLayout r1, @NonNull Barrier r2, @NonNull YYView r3, @NonNull CreateTagBtn r4, @NonNull YYTextView r5, @NonNull RecycleImageView r6, @NonNull YYTextView r7, @NonNull CommonStatusLayout r8, @NonNull YYRecyclerView r9, @NonNull YYFrameLayout r10, @NonNull YYToolBar r11, @NonNull YYTextView r12) {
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
    public static s2 a(@NonNull View r15) {
        int r0 = R.id.bottomBarrier;
        Barrier r4 = (Barrier) androidx.viewbinding.b.a(r15, R.id.bottomBarrier);
        if (r4 == null) goto L27;
        r0 = R.id.channelBottomLine;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r15, R.id.channelBottomLine);
        if (r5 == null) goto L27;
        r0 = R.id.createTagBtn;
        CreateTagBtn r6 = (CreateTagBtn) androidx.viewbinding.b.a(r15, R.id.createTagBtn);
        if (r6 == null) goto L27;
        r0 = R.id.linkChannelTips;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.linkChannelTips);
        if (r7 == null) goto L27;
        r0 = R.id.searchBtn;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.searchBtn);
        if (r8 == null) goto L27;
        r0 = R.id.selectedTagText;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.selectedTagText);
        if (r9 == null) goto L27;
        r0 = R.id.statusLayout;
        CommonStatusLayout r10 = (CommonStatusLayout) androidx.viewbinding.b.a(r15, R.id.statusLayout);
        if (r10 == null) goto L27;
        r0 = R.id.tabLayout;
        YYRecyclerView r11 = (YYRecyclerView) androidx.viewbinding.b.a(r15, R.id.tabLayout);
        if (r11 == null) goto L27;
        r0 = R.id.tabPageContainer;
        YYFrameLayout r12 = (YYFrameLayout) androidx.viewbinding.b.a(r15, R.id.tabPageContainer);
        if (r12 == null) goto L27;
        r0 = R.id.titleBar;
        YYToolBar r13 = (YYToolBar) androidx.viewbinding.b.a(r15, R.id.titleBar);
        if (r13 == null) goto L27;
        r0 = R.id.unLinkBtn;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.unLinkBtn);
        if (r14 == null) goto L27;
        return new s2((YYConstraintLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.topic_square_page2, r3, false);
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
