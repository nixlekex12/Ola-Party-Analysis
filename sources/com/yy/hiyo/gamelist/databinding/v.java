package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.gamelist.home.ui.widget.GameGradientProgressView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class v implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final GameGradientProgressView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private v(@NonNull View r1, @NonNull CircleImageView r2, @NonNull YYImageView r3, @NonNull GameGradientProgressView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static v a(@NonNull View r12) {
        int r0 = R.id.ivAvatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.ivAvatar);
        if (r4 == null) goto L21;
        r0 = R.id.ivLevelIcon;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.ivLevelIcon);
        if (r5 == null) goto L21;
        r0 = R.id.progressBar;
        GameGradientProgressView r6 = (GameGradientProgressView) androidx.viewbinding.b.a(r12, R.id.progressBar);
        if (r6 == null) goto L21;
        r0 = R.id.tvExpCur;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvExpCur);
        if (r7 == null) goto L21;
        r0 = R.id.tvExpNext;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvExpNext);
        if (r8 == null) goto L21;
        r0 = R.id.tvExpTitle;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvExpTitle);
        if (r9 == null) goto L21;
        r0 = R.id.tvLevel;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvLevel);
        if (r10 == null) goto L21;
        r0 = R.id.tvName;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvName);
        if (r11 == null) goto L21;
        return new v(r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_game_growth, r2);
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
