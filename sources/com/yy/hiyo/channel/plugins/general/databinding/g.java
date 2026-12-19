package com.yy.hiyo.channel.plugins.general.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.widget.MarqueeTextView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.plugins.family.base.component.FamilyBadgeView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RoundConerImageView d;

    @NonNull
    public final YYFrameLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYPlaceHolderView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final FamilyBadgeView j;

    @NonNull
    public final RecycleImageView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYPlaceHolderView m;

    @NonNull
    public final YYLinearLayout n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final CircleImageView p;

    @NonNull
    public final RecycleImageView q;

    @NonNull
    public final RecycleImageView r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final YYFrameLayout t;

    @NonNull
    public final MarqueeTextView u;

    @NonNull
    public final YYLinearLayout v;

    @NonNull
    public final YYTextView w;

    private g(@NonNull View r3, @NonNull YYImageView r4, @NonNull RecycleImageView r5, @NonNull RoundConerImageView r6, @NonNull YYFrameLayout r7, @NonNull YYTextView r8, @NonNull YYPlaceHolderView r9, @NonNull RecycleImageView r10, @NonNull FamilyBadgeView r11, @NonNull RecycleImageView r12, @NonNull YYTextView r13, @NonNull YYPlaceHolderView r14, @NonNull YYLinearLayout r15, @NonNull YYTextView r16, @NonNull CircleImageView r17, @NonNull RecycleImageView r18, @NonNull RecycleImageView r19, @NonNull YYTextView r20, @NonNull YYFrameLayout r21, @NonNull MarqueeTextView r22, @NonNull YYLinearLayout r23, @NonNull YYTextView r24) {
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
        this.r = r19;
        this.s = r20;
        this.t = r21;
        this.u = r22;
        this.v = r23;
        this.w = r24;
    }

    @NonNull
    public static g a(@NonNull View r24) {
        int r0 = R.id.backIv;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.backIv);
        if (r2 == null) goto L47;
        r0 = R.id.channel_tag;
        RecycleImageView r3 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.channel_tag);
        if (r3 == null) goto L47;
        r0 = R.id.coverIv;
        RoundConerImageView r4 = (RoundConerImageView) androidx.viewbinding.b.a(r24, R.id.coverIv);
        if (r4 == null) goto L47;
        r0 = R.id.coverLayout;
        YYFrameLayout r5 = (YYFrameLayout) androidx.viewbinding.b.a(r24, R.id.coverLayout);
        if (r5 == null) goto L47;
        r0 = R.id.crawlerMoreTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.crawlerMoreTv);
        if (r6 == null) goto L47;
        r0 = R.id.familyOfficialHolder;
        YYPlaceHolderView r7 = (YYPlaceHolderView) androidx.viewbinding.b.a(r24, R.id.familyOfficialHolder);
        if (r7 == null) goto L47;
        r0 = R.id.iv_bottom_right;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.iv_bottom_right);
        if (r8 == null) goto L47;
        r0 = R.id.ivFamilyBadge;
        FamilyBadgeView r9 = (FamilyBadgeView) androidx.viewbinding.b.a(r24, R.id.ivFamilyBadge);
        if (r9 == null) goto L47;
        r0 = R.id.iv_member;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.iv_member);
        if (r10 == null) goto L47;
        r0 = R.id.joinTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.joinTv);
        if (r11 == null) goto L47;
        r0 = R.id.partyHolder;
        YYPlaceHolderView r12 = (YYPlaceHolderView) androidx.viewbinding.b.a(r24, R.id.partyHolder);
        if (r12 == null) goto L47;
        r0 = R.id.rightLayout;
        YYLinearLayout r13 = (YYLinearLayout) androidx.viewbinding.b.a(r24, R.id.rightLayout);
        if (r13 == null) goto L47;
        r0 = R.id.roomNameTv;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.roomNameTv);
        if (r14 == null) goto L47;
        r0 = R.id.settingPageRedPoint;
        CircleImageView r15 = (CircleImageView) androidx.viewbinding.b.a(r24, R.id.settingPageRedPoint);
        if (r15 == null) goto L47;
        r0 = R.id.shareIv;
        RecycleImageView r16 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.shareIv);
        if (r16 == null) goto L47;
        r0 = R.id.spaceIv;
        RecycleImageView r17 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.spaceIv);
        if (r17 == null) goto L47;
        r0 = R.id.spaceIvRedPoint;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.spaceIvRedPoint);
        if (r18 == null) goto L47;
        r0 = R.id.spaceLayout;
        YYFrameLayout r19 = (YYFrameLayout) androidx.viewbinding.b.a(r24, R.id.spaceLayout);
        if (r19 == null) goto L47;
        r0 = R.id.tipNewPost;
        MarqueeTextView r20 = (MarqueeTextView) androidx.viewbinding.b.a(r24, R.id.tipNewPost);
        if (r20 == null) goto L47;
        r0 = R.id.topContent;
        YYLinearLayout r21 = (YYLinearLayout) androidx.viewbinding.b.a(r24, R.id.topContent);
        if (r21 == null) goto L47;
        r0 = R.id.tv_member_num;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tv_member_num);
        if (r22 == null) goto L47;
        return new g(r24, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
    L47:
        throw new NullPointerException("Missing required view with ID: ".concat(r24.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_channel_top_general, r2);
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
