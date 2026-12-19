package com.yy.hiyo.videorecord.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.record.view.MusicWaveLayout;

/* JADX INFO: loaded from: classes9.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final MusicWaveLayout g;

    private h(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull MusicWaveLayout r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static h a(@NonNull View r9) {
        int r0 = R.id.clipDeleteMusicBtn;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.clipDeleteMusicBtn);
        if (r4 == null) goto L15;
        r0 = R.id.clipOkBtn;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.clipOkBtn);
        if (r5 == null) goto L15;
        r0 = R.id.clipStartTimeTextView;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.clipStartTimeTextView);
        if (r6 == null) goto L15;
        r0 = R.id.clipTopsTextView;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.clipTopsTextView);
        if (r7 == null) goto L15;
        r0 = R.id.musicWaveLayout;
        MusicWaveLayout r8 = (MusicWaveLayout) androidx.viewbinding.b.a(r9, R.id.musicWaveLayout);
        if (r8 == null) goto L15;
        return new h(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_music_clip_page, r2);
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
