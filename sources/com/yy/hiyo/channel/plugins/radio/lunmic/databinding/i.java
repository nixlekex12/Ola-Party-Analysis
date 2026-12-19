package com.yy.hiyo.channel.plugins.radio.lunmic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.plugins.radio.lunmic.topcard.LoopMicTopFollowView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final LoopMicTopFollowView d;

    @NonNull
    public final RoundImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private i(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull RecycleImageView r3, @NonNull LoopMicTopFollowView r4, @NonNull RoundImageView r5, @NonNull RecycleImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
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
    public static i a(@NonNull View r11) {
        int r0 = R.id.bgCount;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r11, R.id.bgCount);
        if (r4 == null) goto L19;
        r0 = R.id.cardBg;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.cardBg);
        if (r5 == null) goto L19;
        r0 = R.id.followView;
        LoopMicTopFollowView r6 = (LoopMicTopFollowView) androidx.viewbinding.b.a(r11, R.id.followView);
        if (r6 == null) goto L19;
        r0 = R.id.ivHeader;
        RoundImageView r7 = (RoundImageView) androidx.viewbinding.b.a(r11, R.id.ivHeader);
        if (r7 == null) goto L19;
        r0 = R.id.ivIcon;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.ivIcon);
        if (r8 == null) goto L19;
        r0 = R.id.tvCount;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvCount);
        if (r9 == null) goto L19;
        r0 = R.id.tvName;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvName);
        if (r10 == null) goto L19;
        return new i((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_lun_mic_top_card, r3, false);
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
