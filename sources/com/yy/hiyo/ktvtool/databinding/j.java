package com.yy.hiyo.ktvtool.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.ktvtool.widget.KTVMusicBar;
import com.yy.hiyo.ktvtool.widget.KTVPanelAvatarView;
import com.yy.hiyo.ktvtool.widget.lyric.KTVLyricView;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final KTVPanelAvatarView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYSvgaImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final KTVLyricView g;

    @NonNull
    public final KTVMusicBar h;

    @NonNull
    public final YYView i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final AppCompatSeekBar k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    private j(@NonNull View r1, @NonNull KTVPanelAvatarView r2, @NonNull YYImageView r3, @NonNull YYSvgaImageView r4, @NonNull YYTextView r5, @NonNull KTVLyricView r6, @NonNull KTVMusicBar r7, @NonNull YYView r8, @NonNull YYImageView r9, @NonNull AppCompatSeekBar r10, @NonNull YYImageView r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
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
        this.l = r11;
        this.m = r12;
        this.n = r13;
    }

    @NonNull
    public static j a(@NonNull View r15) {
        int r0 = R.id.avatarView;
        KTVPanelAvatarView r2 = (KTVPanelAvatarView) androidx.viewbinding.b.a(r15, R.id.avatarView);
        if (r2 == null) goto L29;
        r0 = R.id.backIv;
        YYImageView r3 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.backIv);
        if (r3 == null) goto L29;
        r0 = R.id.bgSvga;
        YYSvgaImageView r4 = (YYSvgaImageView) androidx.viewbinding.b.a(r15, R.id.bgSvga);
        if (r4 == null) goto L29;
        r0 = R.id.currentTimeTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.currentTimeTv);
        if (r5 == null) goto L29;
        r0 = R.id.lyricView;
        KTVLyricView r6 = (KTVLyricView) androidx.viewbinding.b.a(r15, R.id.lyricView);
        if (r6 == null) goto L29;
        r0 = R.id.musicBar;
        KTVMusicBar r7 = (KTVMusicBar) androidx.viewbinding.b.a(r15, R.id.musicBar);
        if (r7 == null) goto L29;
        r0 = R.id.operationBg;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r15, R.id.operationBg);
        if (r8 == null) goto L29;
        r0 = R.id.playIv;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.playIv);
        if (r9 == null) goto L29;
        r0 = R.id.progressSb;
        AppCompatSeekBar r10 = (AppCompatSeekBar) androidx.viewbinding.b.a(r15, R.id.progressSb);
        if (r10 == null) goto L29;
        r0 = R.id.songIconIv;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.songIconIv);
        if (r11 == null) goto L29;
        r0 = R.id.songNameTv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.songNameTv);
        if (r12 == null) goto L29;
        r0 = R.id.totalTimeTv;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.totalTimeTv);
        if (r13 == null) goto L29;
        return new j(r15, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_ktv_player, r2);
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
