package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class t implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYSvgaImageView d;

    @NonNull
    public final YYImageView f;

    private t(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull YYTextView r3, @NonNull YYSvgaImageView r4, @NonNull YYImageView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static t a(@NonNull View r8) {
        int r0 = R.id.bgImg;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.bgImg);
        if (r4 == null) goto L13;
        r0 = R.id.contentTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.contentTv);
        if (r5 == null) goto L13;
        r0 = R.id.leftSvga;
        YYSvgaImageView r6 = (YYSvgaImageView) androidx.viewbinding.b.a(r8, R.id.leftSvga);
        if (r6 == null) goto L13;
        r0 = R.id.rightArrow;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.rightArrow);
        if (r7 == null) goto L13;
        return new t((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_top_progress_view, r3, false);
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
