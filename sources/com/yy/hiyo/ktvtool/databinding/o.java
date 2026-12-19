package com.yy.hiyo.ktvtool.databinding;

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
import com.yy.hiyo.ktvtool.widget.lyric.KTVLyricView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final Guideline f;

    @NonNull
    public final KTVLyricView g;

    @NonNull
    public final YYSvgaImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYView k;

    private o(@NonNull View r1, @NonNull RoundImageView r2, @NonNull YYImageView r3, @NonNull CircleImageView r4, @NonNull Guideline r5, @NonNull KTVLyricView r6, @NonNull YYSvgaImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYView r10) {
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
    public static o a(@NonNull View r13) {
        int r0 = R.id.ivMiniAvatar;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r13, R.id.ivMiniAvatar);
        if (r4 == null) goto L23;
        r0 = R.id.ivMiniMusic;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.ivMiniMusic);
        if (r5 == null) goto L23;
        r0 = R.id.ktvImage;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r13, R.id.ktvImage);
        if (r6 == null) goto L23;
        r0 = R.id.lyricEnd;
        Guideline r7 = (Guideline) androidx.viewbinding.b.a(r13, R.id.lyricEnd);
        if (r7 == null) goto L23;
        r0 = R.id.miniLyricView;
        KTVLyricView r8 = (KTVLyricView) androidx.viewbinding.b.a(r13, R.id.miniLyricView);
        if (r8 == null) goto L23;
        r0 = R.id.miniSvga;
        YYSvgaImageView r9 = (YYSvgaImageView) androidx.viewbinding.b.a(r13, R.id.miniSvga);
        if (r9 == null) goto L23;
        r0 = R.id.tvMiniNick;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvMiniNick);
        if (r10 == null) goto L23;
        r0 = R.id.tvMiniSongInfo;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvMiniSongInfo);
        if (r11 == null) goto L23;
        r0 = R.id.vMiniBg;
        YYView r12 = (YYView) androidx.viewbinding.b.a(r13, R.id.vMiniBg);
        if (r12 == null) goto L23;
        return new o(r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.radio_ktv_mini_view, r2);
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
