package com.yy.hiyo.channel.plugins.party3d.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYSvgaImageView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private f(@NonNull YYConstraintLayout r1, @NonNull YYSvgaImageView r2, @NonNull CircleImageView r3, @NonNull YYConstraintLayout r4, @NonNull YYConstraintLayout r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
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
    public static f a(@NonNull View r12) {
        int r0 = R.id.bgSvga;
        YYSvgaImageView r4 = (YYSvgaImageView) androidx.viewbinding.b.a(r12, R.id.bgSvga);
        if (r4 == null) goto L21;
        r0 = R.id.ivAvatar;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.ivAvatar);
        if (r5 == null) goto L21;
        r0 = R.id.playerView;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r12, R.id.playerView);
        if (r6 == null) goto L21;
        r0 = R.id.scoreView;
        YYConstraintLayout r7 = (YYConstraintLayout) androidx.viewbinding.b.a(r12, R.id.scoreView);
        if (r7 == null) goto L21;
        r0 = R.id.tvNick;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvNick);
        if (r8 == null) goto L21;
        r0 = R.id.tvResetTip;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvResetTip);
        if (r9 == null) goto L21;
        r0 = R.id.tvScore;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvScore);
        if (r10 == null) goto L21;
        r0 = R.id.tvTeam;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvTeam);
        if (r11 == null) goto L21;
        return new f((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_camp_goal_anim_view, r3, false);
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
