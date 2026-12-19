package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class z implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final TextView f;

    @NonNull
    public final SVGAImageView g;

    @NonNull
    public final CircleImageView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final TextView j;

    @NonNull
    public final TextView k;

    @NonNull
    public final CircleImageView l;

    @NonNull
    public final RecycleImageView m;

    @NonNull
    public final TextView n;

    @NonNull
    public final TextView o;

    @NonNull
    public final Space p;

    @NonNull
    public final Space q;

    private z(@NonNull ConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull YYImageView r5, @NonNull RecycleImageView r6, @NonNull TextView r7, @NonNull SVGAImageView r8, @NonNull CircleImageView r9, @NonNull RecycleImageView r10, @NonNull TextView r11, @NonNull TextView r12, @NonNull CircleImageView r13, @NonNull RecycleImageView r14, @NonNull TextView r15, @NonNull TextView r16, @NonNull Space r17, @NonNull Space r18) {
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
    public static z a(@NonNull View r20) {
        int r1 = R.id.backgroundView;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r20, R.id.backgroundView);
        if (r5 == null) goto L35;
        r1 = R.id.btn_cancel;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r20, R.id.btn_cancel);
        if (r6 == null) goto L35;
        r1 = R.id.centerIcon;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r20, R.id.centerIcon);
        if (r7 == null) goto L35;
        r1 = R.id.daoju_text;
        TextView r8 = (TextView) androidx.viewbinding.b.a(r20, R.id.daoju_text);
        if (r8 == null) goto L35;
        r1 = R.id.matchAnim;
        SVGAImageView r9 = (SVGAImageView) androidx.viewbinding.b.a(r20, R.id.matchAnim);
        if (r9 == null) goto L35;
        r1 = R.id.myAvatar;
        CircleImageView r10 = (CircleImageView) androidx.viewbinding.b.a(r20, R.id.myAvatar);
        if (r10 == null) goto L35;
        r1 = R.id.myBG;
        RecycleImageView r11 = (RecycleImageView) androidx.viewbinding.b.a(r20, R.id.myBG);
        if (r11 == null) goto L35;
        r1 = R.id.myLevel;
        TextView r12 = (TextView) androidx.viewbinding.b.a(r20, R.id.myLevel);
        if (r12 == null) goto L35;
        r1 = R.id.myName;
        TextView r13 = (TextView) androidx.viewbinding.b.a(r20, R.id.myName);
        if (r13 == null) goto L35;
        r1 = R.id.otherAvatar;
        CircleImageView r14 = (CircleImageView) androidx.viewbinding.b.a(r20, R.id.otherAvatar);
        if (r14 == null) goto L35;
        r1 = R.id.otherBG;
        RecycleImageView r15 = (RecycleImageView) androidx.viewbinding.b.a(r20, R.id.otherBG);
        if (r15 == null) goto L35;
        r1 = R.id.otherLevel;
        TextView r16 = (TextView) androidx.viewbinding.b.a(r20, R.id.otherLevel);
        if (r16 == null) goto L35;
        r1 = R.id.otherName;
        TextView r17 = (TextView) androidx.viewbinding.b.a(r20, R.id.otherName);
        if (r17 == null) goto L35;
        r1 = R.id.spaceMyAvatarTop;
        Space r18 = (Space) androidx.viewbinding.b.a(r20, R.id.spaceMyAvatarTop);
        if (r18 == null) goto L35;
        r1 = R.id.spaceOtherAvatarTop;
        Space r19 = (Space) androidx.viewbinding.b.a(r20, R.id.spaceOtherAvatarTop);
        if (r19 == null) goto L35;
        return new z((ConstraintLayout) r20, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    L35:
        throw new NullPointerException("Missing required view with ID: ".concat(r20.getResources().getResourceName(r1)));
    }

    @NonNull
    public static z c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static z d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_pk_event_match_page, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
