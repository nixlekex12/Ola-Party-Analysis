package com.yy.hiyo.channel.plugins.audiopk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class p implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYSvgaImageView d;

    @NonNull
    public final Space f;

    @NonNull
    public final YYSvgaImageView g;

    @NonNull
    public final YYSvgaImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYSvgaImageView k;

    private p(@NonNull View r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYSvgaImageView r4, @NonNull Space r5, @NonNull YYSvgaImageView r6, @NonNull YYSvgaImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYSvgaImageView r10) {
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
    public static p a(@NonNull View r13) {
        int r0 = R.id.leftGiftPropActionShadowTv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.leftGiftPropActionShadowTv);
        if (r4 == null) goto L23;
        r0 = R.id.leftGiftPropActionTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.leftGiftPropActionTv);
        if (r5 == null) goto L23;
        r0 = R.id.leftGiftSvga;
        YYSvgaImageView r6 = (YYSvgaImageView) androidx.viewbinding.b.a(r13, R.id.leftGiftSvga);
        if (r6 == null) goto L23;
        r0 = R.id.pk_gift_center;
        Space r7 = (Space) androidx.viewbinding.b.a(r13, R.id.pk_gift_center);
        if (r7 == null) goto L23;
        r0 = R.id.pkGiftLeftBgSvga;
        YYSvgaImageView r8 = (YYSvgaImageView) androidx.viewbinding.b.a(r13, R.id.pkGiftLeftBgSvga);
        if (r8 == null) goto L23;
        r0 = R.id.pkGiftRightBgSvga;
        YYSvgaImageView r9 = (YYSvgaImageView) androidx.viewbinding.b.a(r13, R.id.pkGiftRightBgSvga);
        if (r9 == null) goto L23;
        r0 = R.id.rightGiftPropActionShadowTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.rightGiftPropActionShadowTv);
        if (r10 == null) goto L23;
        r0 = R.id.rightGiftPropActionTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.rightGiftPropActionTv);
        if (r11 == null) goto L23;
        r0 = R.id.rightGiftSvga;
        YYSvgaImageView r12 = (YYSvgaImageView) androidx.viewbinding.b.a(r13, R.id.rightGiftSvga);
        if (r12 == null) goto L23;
        return new p(r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static p b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_seat_bg_svga, r2);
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
