package com.yy.hiyo.ktvtool.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.ktvtool.widget.KTVPanelAvatarView;
import com.yy.hiyo.ktvtool.widget.lyric.KTVLyricView;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final KTVLyricView c;

    @NonNull
    public final YYProgressBar d;

    @NonNull
    public final KTVPanelAvatarView f;

    @NonNull
    public final YYLinearLayout g;

    @NonNull
    public final YYLinearLayout h;

    @NonNull
    public final YYSvgaImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    private g(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull KTVLyricView r3, @NonNull YYProgressBar r4, @NonNull KTVPanelAvatarView r5, @NonNull YYLinearLayout r6, @NonNull YYLinearLayout r7, @NonNull YYSvgaImageView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11) {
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
    }

    @NonNull
    public static g a(@NonNull View r14) {
        int r0 = R.id.guide_line;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r14, R.id.guide_line);
        if (r4 == null) goto L25;
        r0 = R.id.ktv_audience_lyric;
        KTVLyricView r5 = (KTVLyricView) androidx.viewbinding.b.a(r14, R.id.ktv_audience_lyric);
        if (r5 == null) goto L25;
        r0 = R.id.ktv_progress_bar;
        YYProgressBar r6 = (YYProgressBar) androidx.viewbinding.b.a(r14, R.id.ktv_progress_bar);
        if (r6 == null) goto L25;
        r0 = R.id.layout_avatar;
        KTVPanelAvatarView r7 = (KTVPanelAvatarView) androidx.viewbinding.b.a(r14, R.id.layout_avatar);
        if (r7 == null) goto L25;
        r0 = R.id.lrc_mode_song_name;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r14, R.id.lrc_mode_song_name);
        if (r8 == null) goto L25;
        r0 = R.id.song_name_layout;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r14, R.id.song_name_layout);
        if (r9 == null) goto L25;
        r0 = R.id.svga_sound_note;
        YYSvgaImageView r10 = (YYSvgaImageView) androidx.viewbinding.b.a(r14, R.id.svga_sound_note);
        if (r10 == null) goto L25;
        r0 = R.id.tv_lrc_mode_song_name;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tv_lrc_mode_song_name);
        if (r11 == null) goto L25;
        r0 = R.id.tv_singer_name;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tv_singer_name);
        if (r12 == null) goto L25;
        r0 = R.id.tv_song_name;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tv_song_name);
        if (r13 == null) goto L25;
        return new g((YYConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_ktv_audience_panel_channel, r3, false);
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
