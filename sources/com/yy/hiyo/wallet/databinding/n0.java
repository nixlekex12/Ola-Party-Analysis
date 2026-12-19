package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class n0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYSvgaImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYSvgaImageView d;

    @NonNull
    public final Guideline f;

    @NonNull
    public final Guideline g;

    @NonNull
    public final Guideline h;

    @NonNull
    public final YYTextView i;

    private n0(@NonNull View r1, @NonNull YYSvgaImageView r2, @NonNull YYTextView r3, @NonNull YYSvgaImageView r4, @NonNull Guideline r5, @NonNull Guideline r6, @NonNull Guideline r7, @NonNull YYTextView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static n0 a(@NonNull View r11) {
        int r0 = R.id.background;
        YYSvgaImageView r4 = (YYSvgaImageView) androidx.viewbinding.b.a(r11, R.id.background);
        if (r4 == null) goto L19;
        r0 = R.id.gift_desc;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.gift_desc);
        if (r5 == null) goto L19;
        r0 = R.id.gift_img;
        YYSvgaImageView r6 = (YYSvgaImageView) androidx.viewbinding.b.a(r11, R.id.gift_img);
        if (r6 == null) goto L19;
        r0 = R.id.guide_line;
        Guideline r7 = (Guideline) androidx.viewbinding.b.a(r11, R.id.guide_line);
        if (r7 == null) goto L19;
        r0 = R.id.guide_line_2;
        Guideline r8 = (Guideline) androidx.viewbinding.b.a(r11, R.id.guide_line_2);
        if (r8 == null) goto L19;
        r0 = R.id.guide_line_3;
        Guideline r9 = (Guideline) androidx.viewbinding.b.a(r11, R.id.guide_line_3);
        if (r9 == null) goto L19;
        r0 = R.id.progressTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.progressTv);
        if (r10 == null) goto L19;
        return new n0(r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_new_gift_desc_svga, r2);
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
