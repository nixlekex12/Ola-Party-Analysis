package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class z implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYFrameLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYFrameLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final RecycleImageView k;

    private z(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull RecycleImageView r3, @NonNull YYFrameLayout r4, @NonNull YYTextView r5, @NonNull YYFrameLayout r6, @NonNull YYTextView r7, @NonNull RecycleImageView r8, @NonNull YYTextView r9, @NonNull RecycleImageView r10) {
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
    public static z a(@NonNull View r13) {
        int r0 = R.id.musicListAvatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r13, R.id.musicListAvatar);
        if (r4 == null) goto L23;
        r0 = R.id.musicListBand;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.musicListBand);
        if (r5 == null) goto L23;
        r0 = R.id.musicListBandLayout;
        YYFrameLayout r6 = (YYFrameLayout) androidx.viewbinding.b.a(r13, R.id.musicListBandLayout);
        if (r6 == null) goto L23;
        r0 = R.id.musicListBandNum;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.musicListBandNum);
        if (r7 == null) goto L23;
        r0 = R.id.musicListHeaderLayout;
        YYFrameLayout r8 = (YYFrameLayout) androidx.viewbinding.b.a(r13, R.id.musicListHeaderLayout);
        if (r8 == null) goto L23;
        r0 = R.id.musicListLike;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.musicListLike);
        if (r9 == null) goto L23;
        r0 = R.id.musicListMedal;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.musicListMedal);
        if (r10 == null) goto L23;
        r0 = R.id.musicListName;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.musicListName);
        if (r11 == null) goto L23;
        r0 = R.id.musicListSex;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.musicListSex);
        if (r12 == null) goto L23;
        return new z((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static z c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_ktv_music_list, r3, false);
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
