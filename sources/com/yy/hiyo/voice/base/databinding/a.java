package com.yy.hiyo.voice.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.b;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYSvgaImageView d;

    private a(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull RecycleImageView r3, @NonNull YYSvgaImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static a a(@NonNull View r4) {
        int r0 = R.id.musicInfoName;
        YYTextView r1 = (YYTextView) b.a(r4, R.id.musicInfoName);
        if (r1 == null) goto L11;
        r0 = R.id.musicProgressClose;
        RecycleImageView r2 = (RecycleImageView) b.a(r4, R.id.musicProgressClose);
        if (r2 == null) goto L11;
        r0 = R.id.playSvga;
        YYSvgaImageView r3 = (YYSvgaImageView) b.a(r4, R.id.playSvga);
        if (r3 == null) goto L11;
        return new a((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_ktv_progress_bar, r3, false);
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
