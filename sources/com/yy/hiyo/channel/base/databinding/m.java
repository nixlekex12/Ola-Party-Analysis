package com.yy.hiyo.channel.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.flexbox.FlexboxLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundConerImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final FlexboxLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYFrameLayout i;

    @NonNull
    public final RoundConerImageView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final RecycleImageView n;

    @NonNull
    public final YYLinearLayout o;

    @NonNull
    public final YYImageView p;

    @NonNull
    public final YYTextView q;

    private m(@NonNull YYConstraintLayout r3, @NonNull YYTextView r4, @NonNull RoundImageView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull FlexboxLayout r8, @NonNull YYTextView r9, @NonNull YYFrameLayout r10, @NonNull RoundConerImageView r11, @NonNull YYTextView r12, @NonNull YYTextView r13, @NonNull YYTextView r14, @NonNull RecycleImageView r15, @NonNull YYLinearLayout r16, @NonNull YYImageView r17, @NonNull YYTextView r18) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
        this.n = r15;
        this.o = r16;
        this.p = r17;
        this.q = r18;
    }

    @NonNull
    public static m a(@NonNull View r20) {
        int r1 = R.id.categoryTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.categoryTv);
        if (r5 == null) goto L35;
        r1 = R.id.channelAvatarIv;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r20, R.id.channelAvatarIv);
        if (r6 == null) goto L35;
        r1 = R.id.channelNameTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.channelNameTv);
        if (r7 == null) goto L35;
        r1 = R.id.distanceTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.distanceTv);
        if (r8 == null) goto L35;
        r1 = R.id.extraInfoContainer;
        FlexboxLayout r9 = (FlexboxLayout) androidx.viewbinding.b.a(r20, R.id.extraInfoContainer);
        if (r9 == null) goto L35;
        r1 = R.id.followTis;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.followTis);
        if (r10 == null) goto L35;
        r1 = R.id.followTisLayout;
        YYFrameLayout r11 = (YYFrameLayout) androidx.viewbinding.b.a(r20, R.id.followTisLayout);
        if (r11 == null) goto L35;
        r1 = R.id.followUserIcon;
        RoundConerImageView r12 = (RoundConerImageView) androidx.viewbinding.b.a(r20, R.id.followUserIcon);
        if (r12 == null) goto L35;
        r1 = R.id.groupTag;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.groupTag);
        if (r13 == null) goto L35;
        r1 = R.id.hotActiveTv;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.hotActiveTv);
        if (r14 == null) goto L35;
        r1 = R.id.newTagTv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.newTagTv);
        if (r15 == null) goto L35;
        r1 = R.id.tagIv;
        RecycleImageView r16 = (RecycleImageView) androidx.viewbinding.b.a(r20, R.id.tagIv);
        if (r16 == null) goto L35;
        r1 = R.id.totalPeople;
        YYLinearLayout r17 = (YYLinearLayout) androidx.viewbinding.b.a(r20, R.id.totalPeople);
        if (r17 == null) goto L35;
        r1 = R.id.totalPeopleStartDrawable;
        YYImageView r18 = (YYImageView) androidx.viewbinding.b.a(r20, R.id.totalPeopleStartDrawable);
        if (r18 == null) goto L35;
        r1 = R.id.totalPeopleTv;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r20, R.id.totalPeopleTv);
        if (r19 == null) goto L35;
        return new m((YYConstraintLayout) r20, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    L35:
        throw new NullPointerException("Missing required view with ID: ".concat(r20.getResources().getResourceName(r1)));
    }

    @NonNull
    public static m c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_item_channel_v4, r3, false);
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
