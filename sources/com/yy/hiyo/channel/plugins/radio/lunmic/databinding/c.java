package com.yy.hiyo.channel.plugins.radio.lunmic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYView i;

    private c(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull RoundImageView r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYView r8) {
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
    public static c a(@NonNull View r11) {
        int r0 = R.id.headLine;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r11, R.id.headLine);
        if (r4 == null) goto L19;
        r0 = R.id.headerIcon;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r11, R.id.headerIcon);
        if (r5 == null) goto L19;
        r0 = R.id.iconDelete;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.iconDelete);
        if (r6 == null) goto L19;
        r0 = R.id.iconEdit;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.iconEdit);
        if (r7 == null) goto L19;
        r0 = R.id.nickname;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.nickname);
        if (r8 == null) goto L19;
        r0 = R.id.timeShow;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.timeShow);
        if (r9 == null) goto L19;
        r0 = R.id.timeState;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r11, R.id.timeState);
        if (r10 == null) goto L19;
        return new c((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_anchor_schedule_item, r3, false);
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
