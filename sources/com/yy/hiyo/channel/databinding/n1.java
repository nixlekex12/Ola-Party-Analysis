package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.weight.bubble.BubbleFrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class n1 implements androidx.viewbinding.a {

    @NonNull
    private final BubbleFrameLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final YYImageView k;

    private n1(@NonNull BubbleFrameLayout r1, @NonNull YYConstraintLayout r2, @NonNull YYConstraintLayout r3, @NonNull YYConstraintLayout r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYImageView r8, @NonNull YYImageView r9, @NonNull YYImageView r10) {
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
    }

    @NonNull
    public static n1 a(@NonNull View r13) {
        int r0 = R.id.campView;
        YYConstraintLayout r4 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.campView);
        if (r4 == null) goto L23;
        r0 = R.id.fishingView;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.fishingView);
        if (r5 == null) goto L23;
        r0 = R.id.footballView;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.footballView);
        if (r6 == null) goto L23;
        r0 = R.id.ivCamp;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.ivCamp);
        if (r7 == null) goto L23;
        r0 = R.id.ivCampChosen;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.ivCampChosen);
        if (r8 == null) goto L23;
        r0 = R.id.ivFishing;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.ivFishing);
        if (r9 == null) goto L23;
        r0 = R.id.ivFishingChosen;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.ivFishingChosen);
        if (r10 == null) goto L23;
        r0 = R.id.ivFootball;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.ivFootball);
        if (r11 == null) goto L23;
        r0 = R.id.ivFootballChosen;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.ivFootballChosen);
        if (r12 == null) goto L23;
        return new n1((BubbleFrameLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_change_vision_menu, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public BubbleFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
