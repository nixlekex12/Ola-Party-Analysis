package com.yy.hiyo.pk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.pk.video.business.pkgift.PkActEntranceView;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final Space b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYSvgaImageView f;

    @NonNull
    public final PkActEntranceView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYSvgaImageView i;

    @NonNull
    public final YYLinearLayout j;

    @NonNull
    public final YYLinearLayout k;

    @NonNull
    public final YYSvgaImageView l;

    @NonNull
    public final YYLinearLayout m;

    @NonNull
    public final YYLinearLayout n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYSvgaImageView q;

    private i(@NonNull View r3, @NonNull Space r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYSvgaImageView r7, @NonNull PkActEntranceView r8, @NonNull YYImageView r9, @NonNull YYSvgaImageView r10, @NonNull YYLinearLayout r11, @NonNull YYLinearLayout r12, @NonNull YYSvgaImageView r13, @NonNull YYLinearLayout r14, @NonNull YYLinearLayout r15, @NonNull YYTextView r16, @NonNull YYTextView r17, @NonNull YYSvgaImageView r18) {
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
    public static i a(@NonNull View r18) {
        int r0 = R.id.center;
        Space r2 = (Space) androidx.viewbinding.b.a(r18, R.id.center);
        if (r2 == null) goto L35;
        r0 = R.id.leftGiftPropActionShadowTv;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.leftGiftPropActionShadowTv);
        if (r3 == null) goto L35;
        r0 = R.id.leftGiftPropActionTv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.leftGiftPropActionTv);
        if (r4 == null) goto L35;
        r0 = R.id.leftGiftSvga;
        YYSvgaImageView r5 = (YYSvgaImageView) androidx.viewbinding.b.a(r18, R.id.leftGiftSvga);
        if (r5 == null) goto L35;
        r0 = R.id.pkActView;
        PkActEntranceView r6 = (PkActEntranceView) androidx.viewbinding.b.a(r18, R.id.pkActView);
        if (r6 == null) goto L35;
        r0 = R.id.pkAudioMuteIv;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.pkAudioMuteIv);
        if (r7 == null) goto L35;
        r0 = R.id.pkGiftLeftBgSvga;
        YYSvgaImageView r8 = (YYSvgaImageView) androidx.viewbinding.b.a(r18, R.id.pkGiftLeftBgSvga);
        if (r8 == null) goto L35;
        r0 = R.id.pkGiftLeftBottomLayout;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r18, R.id.pkGiftLeftBottomLayout);
        if (r9 == null) goto L35;
        r0 = R.id.pkGiftLeftLayout;
        YYLinearLayout r10 = (YYLinearLayout) androidx.viewbinding.b.a(r18, R.id.pkGiftLeftLayout);
        if (r10 == null) goto L35;
        r0 = R.id.pkGiftRightBgSvga;
        YYSvgaImageView r11 = (YYSvgaImageView) androidx.viewbinding.b.a(r18, R.id.pkGiftRightBgSvga);
        if (r11 == null) goto L35;
        r0 = R.id.pkGiftRightBottomLayout;
        YYLinearLayout r12 = (YYLinearLayout) androidx.viewbinding.b.a(r18, R.id.pkGiftRightBottomLayout);
        if (r12 == null) goto L35;
        r0 = R.id.pkGiftRightLayout;
        YYLinearLayout r13 = (YYLinearLayout) androidx.viewbinding.b.a(r18, R.id.pkGiftRightLayout);
        if (r13 == null) goto L35;
        r0 = R.id.rightGiftPropActionShadowTv;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.rightGiftPropActionShadowTv);
        if (r14 == null) goto L35;
        r0 = R.id.rightGiftPropActionTv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.rightGiftPropActionTv);
        if (r15 == null) goto L35;
        r0 = R.id.rightGiftSvga;
        YYSvgaImageView r16 = (YYSvgaImageView) androidx.viewbinding.b.a(r18, R.id.rightGiftSvga);
        if (r16 == null) goto L35;
        return new i(r18, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L35:
        throw new NullPointerException("Missing required view with ID: ".concat(r18.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_pk_gift_container, r2);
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
