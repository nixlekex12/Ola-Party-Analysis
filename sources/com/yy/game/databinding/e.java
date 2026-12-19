package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.viewpager.YYViewPager;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final YYSvgaImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYViewPager k;

    private e(@NonNull View r1, @NonNull YYView r2, @NonNull YYLinearLayout r3, @NonNull YYSvgaImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYViewPager r10) {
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
    public static e a(@NonNull View r13) {
        int r0 = R.id.mGalleryBottomLayout;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r13, R.id.mGalleryBottomLayout);
        if (r4 == null) goto L23;
        r0 = R.id.mLayoutBtnSayHello;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.mLayoutBtnSayHello);
        if (r5 == null) goto L23;
        r0 = R.id.mSvgaSayHelloHand;
        YYSvgaImageView r6 = (YYSvgaImageView) androidx.viewbinding.b.a(r13, R.id.mSvgaSayHelloHand);
        if (r6 == null) goto L23;
        r0 = R.id.mTvAge;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.mTvAge);
        if (r7 == null) goto L23;
        r0 = R.id.mTvGalleryIndex;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.mTvGalleryIndex);
        if (r8 == null) goto L23;
        r0 = R.id.mTvHelloTips;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.mTvHelloTips);
        if (r9 == null) goto L23;
        r0 = R.id.mTvSayHelloTitle;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.mTvSayHelloTitle);
        if (r10 == null) goto L23;
        r0 = R.id.mTvTopOthersNickname;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.mTvTopOthersNickname);
        if (r11 == null) goto L23;
        r0 = R.id.mVpGallery;
        YYViewPager r12 = (YYViewPager) androidx.viewbinding.b.a(r13, R.id.mVpGallery);
        if (r12 == null) goto L23;
        return new e(r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.game_result_gallery_layout, r2);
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
