package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final RoundConerImageView c;

    @NonNull
    public final RoundConerImageView d;

    @NonNull
    public final RoundConerImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYSvgaImageView h;

    @NonNull
    public final CircleImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final RecycleImageView n;

    private a0(@NonNull YYConstraintLayout r1, @NonNull YYLinearLayout r2, @NonNull RoundConerImageView r3, @NonNull RoundConerImageView r4, @NonNull RoundConerImageView r5, @NonNull YYTextView r6, @NonNull YYSvgaImageView r7, @NonNull CircleImageView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull RecycleImageView r13) {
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
    }

    @NonNull
    public static a0 a(@NonNull View r17) {
        int r1 = R.id.mAlbumLayout;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.mAlbumLayout);
        if (r5 == null) goto L29;
        r1 = R.id.mImageFirst;
        RoundConerImageView r6 = (RoundConerImageView) androidx.viewbinding.b.a(r17, R.id.mImageFirst);
        if (r6 == null) goto L29;
        r1 = R.id.mImageSecond;
        RoundConerImageView r7 = (RoundConerImageView) androidx.viewbinding.b.a(r17, R.id.mImageSecond);
        if (r7 == null) goto L29;
        r1 = R.id.mImageThird;
        RoundConerImageView r8 = (RoundConerImageView) androidx.viewbinding.b.a(r17, R.id.mImageThird);
        if (r8 == null) goto L29;
        r1 = R.id.mLocation;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.mLocation);
        if (r9 == null) goto L29;
        r1 = R.id.mLocationAvatarSvga;
        YYSvgaImageView r10 = (YYSvgaImageView) androidx.viewbinding.b.a(r17, R.id.mLocationAvatarSvga);
        if (r10 == null) goto L29;
        r1 = R.id.mLocationHeader;
        CircleImageView r11 = (CircleImageView) androidx.viewbinding.b.a(r17, R.id.mLocationHeader);
        if (r11 == null) goto L29;
        r1 = R.id.mNick;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.mNick);
        if (r12 == null) goto L29;
        r1 = R.id.mSex;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.mSex);
        if (r13 == null) goto L29;
        r1 = R.id.mSign;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.mSign);
        if (r14 == null) goto L29;
        r1 = R.id.mXingZuo;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.mXingZuo);
        if (r15 == null) goto L29;
        r1 = R.id.statusIv;
        RecycleImageView r16 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.statusIv);
        if (r16 == null) goto L29;
        return new a0((YYConstraintLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static a0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_location_more, r3, false);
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
