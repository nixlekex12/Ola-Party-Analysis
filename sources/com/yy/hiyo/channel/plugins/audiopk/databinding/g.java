package com.yy.hiyo.channel.plugins.audiopk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.plugins.audiopk.widget.theme.ThemeImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final ThemeImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private g(@NonNull View r1, @NonNull ThemeImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static g a(@NonNull View r10) {
        int r0 = R.id.audio_bottom_bg_v;
        ThemeImageView r4 = (ThemeImageView) androidx.viewbinding.b.a(r10, R.id.audio_bottom_bg_v);
        if (r4 == null) goto L17;
        r0 = R.id.btnLeft;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.btnLeft);
        if (r5 == null) goto L17;
        r0 = R.id.btnRight;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.btnRight);
        if (r6 == null) goto L17;
        r0 = R.id.pkStatusTips;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.pkStatusTips);
        if (r7 == null) goto L17;
        r0 = R.id.pkStatusTipsTimer;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.pkStatusTipsTimer);
        if (r8 == null) goto L17;
        r0 = R.id.punishText;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.punishText);
        if (r9 == null) goto L17;
        return new g(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_channel_audio_pk_bottom, r2);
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
