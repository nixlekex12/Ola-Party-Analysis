package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.relation.base.symbol.FriendSymbolView;

/* JADX INFO: loaded from: classes9.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final Space c;

    @NonNull
    public final HeadFrameImageView d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYRecyclerView k;

    @NonNull
    public final YYView l;

    @NonNull
    public final YYImageView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final FriendSymbolView p;

    private m(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull Space r3, @NonNull HeadFrameImageView r4, @NonNull YYLinearLayout r5, @NonNull YYView r6, @NonNull YYImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYRecyclerView r10, @NonNull YYView r11, @NonNull YYImageView r12, @NonNull YYTextView r13, @NonNull YYTextView r14, @NonNull FriendSymbolView r15) {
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
    public static m a(@NonNull View r19) {
        int r1 = R.id.bgView;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r19, R.id.bgView);
        if (r5 == null) goto L33;
        r1 = R.id.bottomSpace;
        Space r6 = (Space) androidx.viewbinding.b.a(r19, R.id.bottomSpace);
        if (r6 == null) goto L33;
        r1 = R.id.headImg;
        HeadFrameImageView r7 = (HeadFrameImageView) androidx.viewbinding.b.a(r19, R.id.headImg);
        if (r7 == null) goto L33;
        r1 = R.id.labelLayout;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r19, R.id.labelLayout);
        if (r8 == null) goto L33;
        r1 = R.id.locationBg;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r19, R.id.locationBg);
        if (r9 == null) goto L33;
        r1 = R.id.locationImg;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.locationImg);
        if (r10 == null) goto L33;
        r1 = R.id.locationTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.locationTv);
        if (r11 == null) goto L33;
        r1 = R.id.nickTv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.nickTv);
        if (r12 == null) goto L33;
        r1 = R.id.rvList;
        YYRecyclerView r13 = (YYRecyclerView) androidx.viewbinding.b.a(r19, R.id.rvList);
        if (r13 == null) goto L33;
        r1 = R.id.sexBg;
        YYView r14 = (YYView) androidx.viewbinding.b.a(r19, R.id.sexBg);
        if (r14 == null) goto L33;
        r1 = R.id.sexImg;
        YYImageView r15 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.sexImg);
        if (r15 == null) goto L33;
        r1 = R.id.sexTv;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.sexTv);
        if (r16 == null) goto L33;
        r1 = R.id.signatureTv;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.signatureTv);
        if (r17 == null) goto L33;
        r1 = R.id.symbolImg;
        FriendSymbolView r18 = (FriendSymbolView) androidx.viewbinding.b.a(r19, R.id.symbolImg);
        if (r18 == null) goto L33;
        return new m((YYConstraintLayout) r19, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    L33:
        throw new NullPointerException("Missing required view with ID: ".concat(r19.getResources().getResourceName(r1)));
    }

    @NonNull
    public static m c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.im_profile_card_item, r3, false);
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
