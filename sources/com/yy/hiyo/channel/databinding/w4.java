package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundedImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class w4 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final RoundedImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    private w4(@NonNull YYConstraintLayout r1, @NonNull YYPlaceHolderView r2, @NonNull RoundedImageView r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull RecycleImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10) {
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
    public static w4 a(@NonNull View r13) {
        int r0 = R.id.avatar_holder;
        YYPlaceHolderView r4 = (YYPlaceHolderView) androidx.viewbinding.b.a(r13, R.id.avatar_holder);
        if (r4 == null) goto L23;
        r0 = R.id.coverView;
        RoundedImageView r5 = (RoundedImageView) androidx.viewbinding.b.a(r13, R.id.coverView);
        if (r5 == null) goto L23;
        r0 = R.id.diamondImg;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.diamondImg);
        if (r6 == null) goto L23;
        r0 = R.id.expandImg;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.expandImg);
        if (r7 == null) goto L23;
        r0 = R.id.icon_anim;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.icon_anim);
        if (r8 == null) goto L23;
        r0 = R.id.tvExpire;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvExpire);
        if (r9 == null) goto L23;
        r0 = R.id.tvName;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvName);
        if (r10 == null) goto L23;
        r0 = R.id.tvPrice;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvPrice);
        if (r11 == null) goto L23;
        r0 = R.id.tvUser;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvUser);
        if (r12 == null) goto L23;
        return new w4((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static w4 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_theme_item_vh, r3, false);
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
