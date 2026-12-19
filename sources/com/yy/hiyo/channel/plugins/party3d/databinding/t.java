package com.yy.hiyo.channel.plugins.party3d.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class t implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final Space g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private t(@NonNull ConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull Space r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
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
    public static t a(@NonNull View r11) {
        int r0 = R.id.bgBlue;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.bgBlue);
        if (r4 == null) goto L19;
        r0 = R.id.bgRed;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.bgRed);
        if (r5 == null) goto L19;
        r0 = R.id.ivBlue;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.ivBlue);
        if (r6 == null) goto L19;
        r0 = R.id.ivRed;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.ivRed);
        if (r7 == null) goto L19;
        r0 = R.id.middle;
        Space r8 = (Space) androidx.viewbinding.b.a(r11, R.id.middle);
        if (r8 == null) goto L19;
        r0 = R.id.tvBlue;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvBlue);
        if (r9 == null) goto L19;
        r0 = R.id.tvRed;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvRed);
        if (r10 == null) goto L19;
        return new t((ConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static t d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_scoreboard_view, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
