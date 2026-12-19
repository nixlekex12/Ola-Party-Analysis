package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class u implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYSvgaImageView d;

    private u(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull YYTextView r3, @NonNull YYSvgaImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static u a(@NonNull View r4) {
        int r0 = R.id.bgImg;
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.bgImg);
        if (r1 == null) goto L11;
        r0 = R.id.contentTv;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.contentTv);
        if (r2 == null) goto L11;
        r0 = R.id.leftSvga;
        YYSvgaImageView r3 = (YYSvgaImageView) androidx.viewbinding.b.a(r4, R.id.leftSvga);
        if (r3 == null) goto L11;
        return new u((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static u c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_top_progress_view_new, r3, false);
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
