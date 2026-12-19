package com.yy.hiyo.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final View b;

    @NonNull
    public final YYSvgaImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYSvgaImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYLinearLayout h;

    private l(@NonNull YYRelativeLayout r1, @NonNull View r2, @NonNull YYSvgaImageView r3, @NonNull YYTextView r4, @NonNull YYSvgaImageView r5, @NonNull YYTextView r6, @NonNull YYLinearLayout r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static l a(@NonNull View r9) {
        int r0 = R.id.imLike;
        View r3 = androidx.viewbinding.b.a(r9, R.id.imLike);
        if (r3 == null) goto L17;
        r0 = R.id.likeSvgaAnimation;
        YYSvgaImageView r4 = (YYSvgaImageView) androidx.viewbinding.b.a(r9, R.id.likeSvgaAnimation);
        if (r4 == null) goto L17;
        r0 = R.id.newLikeCount;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.newLikeCount);
        if (r5 == null) goto L17;
        r0 = R.id.newSvgaLike;
        YYSvgaImageView r6 = (YYSvgaImageView) androidx.viewbinding.b.a(r9, R.id.newSvgaLike);
        if (r6 == null) goto L17;
        r0 = R.id.tvLike;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvLike);
        if (r7 == null) goto L17;
        r0 = R.id.tvLikeLayout;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r9, R.id.tvLikeLayout);
        if (r8 == null) goto L17;
        return new l((YYRelativeLayout) r9, r3, r4, r5, r6, r7, r8);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_profile_like_layout, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
