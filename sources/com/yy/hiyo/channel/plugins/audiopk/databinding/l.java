package com.yy.hiyo.channel.plugins.audiopk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.plugins.audiopk.widget.theme.ThemeImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYSvgaImageView b;

    @NonNull
    public final ThemeImageView c;

    @NonNull
    public final YYTextView d;

    private l(@NonNull View r1, @NonNull YYSvgaImageView r2, @NonNull ThemeImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static l a(@NonNull View r4) {
        int r0 = R.id.audio_pk_last_timer_tv;
        YYSvgaImageView r1 = (YYSvgaImageView) androidx.viewbinding.b.a(r4, R.id.audio_pk_last_timer_tv);
        if (r1 == null) goto L11;
        r0 = R.id.audio_pk_timer_bg_iv;
        ThemeImageView r2 = (ThemeImageView) androidx.viewbinding.b.a(r4, R.id.audio_pk_timer_bg_iv);
        if (r2 == null) goto L11;
        r0 = R.id.audio_pk_timer_tv;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.audio_pk_timer_tv);
        if (r3 == null) goto L11;
        return new l(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_channel_audio_pk_timer, r2);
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
