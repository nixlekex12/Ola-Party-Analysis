package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYView j;

    @NonNull
    public final CircleImageView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    private b(@NonNull YYRelativeLayout r1, @NonNull RecycleImageView r2, @NonNull YYLinearLayout r3, @NonNull RecycleImageView r4, @NonNull YYView r5, @NonNull RoundImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYView r9, @NonNull CircleImageView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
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
    public static b a(@NonNull View r17) {
        int r1 = R.id.backgroundIv;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.backgroundIv);
        if (r5 == null) goto L29;
        r1 = R.id.channelContainer;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.channelContainer);
        if (r6 == null) goto L29;
        r1 = R.id.closeIv;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.closeIv);
        if (r7 == null) goto L29;
        r1 = R.id.contentBg;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r17, R.id.contentBg);
        if (r8 == null) goto L29;
        r1 = R.id.contentIcon;
        RoundImageView r9 = (RoundImageView) androidx.viewbinding.b.a(r17, R.id.contentIcon);
        if (r9 == null) goto L29;
        r1 = R.id.contentLink;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.contentLink);
        if (r10 == null) goto L29;
        r1 = R.id.contentTitle;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.contentTitle);
        if (r11 == null) goto L29;
        r1 = R.id.divider;
        YYView r12 = (YYView) androidx.viewbinding.b.a(r17, R.id.divider);
        if (r12 == null) goto L29;
        r1 = R.id.gameIcon;
        CircleImageView r13 = (CircleImageView) androidx.viewbinding.b.a(r17, R.id.gameIcon);
        if (r13 == null) goto L29;
        r1 = R.id.gameName;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.gameName);
        if (r14 == null) goto L29;
        r1 = R.id.shareToTv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.shareToTv);
        if (r15 == null) goto L29;
        r1 = R.id.shareTv;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.shareTv);
        if (r16 == null) goto L29;
        return new b((YYRelativeLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_game_share, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
