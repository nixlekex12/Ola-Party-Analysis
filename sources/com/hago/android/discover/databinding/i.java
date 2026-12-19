package com.hago.android.discover.databinding;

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
import com.yy.weight.advance.SimpleMarqueeView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.textview.MarqueeTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final RoundImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final SimpleMarqueeView i;

    @NonNull
    public final MarqueeTextView j;

    @NonNull
    public final YYSvgaImageView k;

    private i(@NonNull YYConstraintLayout r1, @NonNull YYLinearLayout r2, @NonNull RecycleImageView r3, @NonNull CircleImageView r4, @NonNull RoundImageView r5, @NonNull YYTextView r6, @NonNull RecycleImageView r7, @NonNull SimpleMarqueeView r8, @NonNull MarqueeTextView r9, @NonNull YYSvgaImageView r10) {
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
    public static i a(@NonNull View r13) {
        int r0 = R.id.actionArea;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.actionArea);
        if (r4 == null) goto L23;
        r0 = R.id.arrowIv;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.arrowIv);
        if (r5 == null) goto L23;
        r0 = R.id.avatarIv;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r13, R.id.avatarIv);
        if (r6 == null) goto L23;
        r0 = R.id.medalIv;
        RoundImageView r7 = (RoundImageView) androidx.viewbinding.b.a(r13, R.id.medalIv);
        if (r7 == null) goto L23;
        r0 = R.id.nickTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.nickTv);
        if (r8 == null) goto L23;
        r0 = R.id.sexIv;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.sexIv);
        if (r9 == null) goto L23;
        r0 = R.id.simpleMarqueeView;
        SimpleMarqueeView r10 = (SimpleMarqueeView) androidx.viewbinding.b.a(r13, R.id.simpleMarqueeView);
        if (r10 == null) goto L23;
        r0 = R.id.songNameTv;
        MarqueeTextView r11 = (MarqueeTextView) androidx.viewbinding.b.a(r13, R.id.songNameTv);
        if (r11 == null) goto L23;
        r0 = R.id.svgaIv;
        YYSvgaImageView r12 = (YYSvgaImageView) androidx.viewbinding.b.a(r13, R.id.svgaIv);
        if (r12 == null) goto L23;
        return new i((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_discover_ktv, r3, false);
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
