package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class u4 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYSvgaImageView f;

    @NonNull
    public final YYLinearLayout g;

    @NonNull
    public final YYTextView h;

    private u4(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull RecycleImageView r3, @NonNull YYLinearLayout r4, @NonNull YYSvgaImageView r5, @NonNull YYLinearLayout r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static u4 a(@NonNull View r10) {
        int r0 = R.id.cancelMatchIv;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.cancelMatchIv);
        if (r4 == null) goto L17;
        r0 = R.id.matchIv;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.matchIv);
        if (r5 == null) goto L17;
        r0 = R.id.matchLayout;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r10, R.id.matchLayout);
        if (r6 == null) goto L17;
        r0 = R.id.matchSvga;
        YYSvgaImageView r7 = (YYSvgaImageView) androidx.viewbinding.b.a(r10, R.id.matchSvga);
        if (r7 == null) goto L17;
        r0 = R.id.modifyLayout;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r10, R.id.modifyLayout);
        if (r8 == null) goto L17;
        r0 = R.id.quickMatchTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.quickMatchTv);
        if (r9 == null) goto L17;
        return new u4(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static u4 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_teamup_macth_view, r2);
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
