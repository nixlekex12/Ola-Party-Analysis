package com.yy.hiyo.ktvtool.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.ktvtool.widget.lyric.KTVLyricView;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYProgressBar b;

    @NonNull
    public final KTVLyricView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final YYLinearLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private k(@NonNull View r1, @NonNull YYProgressBar r2, @NonNull KTVLyricView r3, @NonNull YYImageView r4, @NonNull YYLinearLayout r5, @NonNull YYLinearLayout r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static k a(@NonNull View r11) {
        int r0 = R.id.ktv_progress_bar;
        YYProgressBar r4 = (YYProgressBar) androidx.viewbinding.b.a(r11, R.id.ktv_progress_bar);
        if (r4 == null) goto L19;
        r0 = R.id.ktv_singer_lyric;
        KTVLyricView r5 = (KTVLyricView) androidx.viewbinding.b.a(r11, R.id.ktv_singer_lyric);
        if (r5 == null) goto L19;
        r0 = R.id.recordingIv;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.recordingIv);
        if (r6 == null) goto L19;
        r0 = R.id.recordingLayout;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r11, R.id.recordingLayout);
        if (r7 == null) goto L19;
        r0 = R.id.song_name_layout;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r11, R.id.song_name_layout);
        if (r8 == null) goto L19;
        r0 = R.id.tv_singer_name;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tv_singer_name);
        if (r9 == null) goto L19;
        r0 = R.id.tv_song_name;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tv_song_name);
        if (r10 == null) goto L19;
        return new k(r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_ktv_singer_singing_panel_channel, r2);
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
