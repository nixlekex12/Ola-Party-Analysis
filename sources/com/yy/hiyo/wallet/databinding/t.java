package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class t implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYSvgaImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final Guideline g;

    @NonNull
    public final YYImageView h;

    private t(@NonNull View r1, @NonNull YYSvgaImageView r2, @NonNull YYView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull Guideline r6, @NonNull YYImageView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static t a(@NonNull View r10) {
        int r0 = R.id.background;
        YYSvgaImageView r4 = (YYSvgaImageView) androidx.viewbinding.b.a(r10, R.id.background);
        if (r4 == null) goto L17;
        r0 = R.id.bg_arrow;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r10, R.id.bg_arrow);
        if (r5 == null) goto L17;
        r0 = R.id.content;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.content);
        if (r6 == null) goto L17;
        r0 = R.id.countdown;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.countdown);
        if (r7 == null) goto L17;
        r0 = R.id.guide_line;
        Guideline r8 = (Guideline) androidx.viewbinding.b.a(r10, R.id.guide_line);
        if (r8 == null) goto L17;
        r0 = R.id.icon_arrow;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.icon_arrow);
        if (r9 == null) goto L17;
        return new t(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_gift_activity_item, r2);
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
