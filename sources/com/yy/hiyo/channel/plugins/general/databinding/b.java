package com.yy.hiyo.channel.plugins.general.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import android.widget.TextSwitcher;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final Space f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final RoundImageView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final TextSwitcher j;

    @NonNull
    public final YYView k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final View n;

    @NonNull
    public final YYImageView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYLinearLayout q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final YYImageView u;

    private b(@NonNull YYConstraintLayout r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull RoundImageView r6, @NonNull Space r7, @NonNull RoundImageView r8, @NonNull RoundImageView r9, @NonNull RecycleImageView r10, @NonNull TextSwitcher r11, @NonNull YYView r12, @NonNull YYImageView r13, @NonNull YYTextView r14, @NonNull View r15, @NonNull YYImageView r16, @NonNull YYTextView r17, @NonNull YYLinearLayout r18, @NonNull YYTextView r19, @NonNull YYTextView r20, @NonNull YYTextView r21, @NonNull YYImageView r22) {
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
    }

    @NonNull
    public static b a(@NonNull View r24) {
        int r1 = R.id.onLineNumTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.onLineNumTv);
        if (r5 == null) goto L43;
        r1 = R.id.onLineTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.onLineTv);
        if (r6 == null) goto L43;
        r1 = R.id.partyAvatar;
        RoundImageView r7 = (RoundImageView) androidx.viewbinding.b.a(r24, R.id.partyAvatar);
        if (r7 == null) goto L43;
        r1 = R.id.partyAvatar_end_view;
        Space r8 = (Space) androidx.viewbinding.b.a(r24, R.id.partyAvatar_end_view);
        if (r8 == null) goto L43;
        r1 = R.id.partyAvatarRing;
        RoundImageView r9 = (RoundImageView) androidx.viewbinding.b.a(r24, R.id.partyAvatarRing);
        if (r9 == null) goto L43;
        r1 = R.id.partyAvatarShade;
        RoundImageView r10 = (RoundImageView) androidx.viewbinding.b.a(r24, R.id.partyAvatarShade);
        if (r10 == null) goto L43;
        r1 = R.id.partyBg;
        RecycleImageView r11 = (RecycleImageView) androidx.viewbinding.b.a(r24, R.id.partyBg);
        if (r11 == null) goto L43;
        r1 = R.id.partyContentTip;
        TextSwitcher r12 = (TextSwitcher) androidx.viewbinding.b.a(r24, R.id.partyContentTip);
        if (r12 == null) goto L43;
        r1 = R.id.partyGuideline;
        YYView r13 = (YYView) androidx.viewbinding.b.a(r24, R.id.partyGuideline);
        if (r13 == null) goto L43;
        r1 = R.id.partyIcon;
        YYImageView r14 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.partyIcon);
        if (r14 == null) goto L43;
        r1 = R.id.partyLabel;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.partyLabel);
        if (r15 == null) goto L43;
        r1 = R.id.partyLabelBg;
        View r16 = androidx.viewbinding.b.a(r24, R.id.partyLabelBg);
        if (r16 == null) goto L43;
        r1 = R.id.partyLabelIcon;
        YYImageView r17 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.partyLabelIcon);
        if (r17 == null) goto L43;
        r1 = R.id.partyNameTv;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.partyNameTv);
        if (r18 == null) goto L43;
        r1 = R.id.partyStatusLayout;
        YYLinearLayout r19 = (YYLinearLayout) androidx.viewbinding.b.a(r24, R.id.partyStatusLayout);
        if (r19 == null) goto L43;
        r1 = R.id.partyStatusTv;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.partyStatusTv);
        if (r20 == null) goto L43;
        r1 = R.id.partyStatusTvPrefix;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.partyStatusTvPrefix);
        if (r21 == null) goto L43;
        r1 = R.id.partyStatusTvSuffix;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.partyStatusTvSuffix);
        if (r22 == null) goto L43;
        r1 = R.id.partyStickyOnTop;
        YYImageView r23 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.partyStickyOnTop);
        if (r23 == null) goto L43;
        return new b((YYConstraintLayout) r24, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23);
    L43:
        throw new NullPointerException("Missing required view with ID: ".concat(r24.getResources().getResourceName(r1)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.general_channel_party_item_b, r3, false);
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
