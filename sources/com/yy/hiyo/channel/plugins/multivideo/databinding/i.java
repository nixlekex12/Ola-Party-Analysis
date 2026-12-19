package com.yy.hiyo.channel.plugins.multivideo.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final Guideline b;

    @NonNull
    public final Guideline c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final RoundImageView g;

    private i(@NonNull YYConstraintLayout r1, @NonNull Guideline r2, @NonNull Guideline r3, @NonNull RoundImageView r4, @NonNull RecycleImageView r5, @NonNull RoundImageView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static i a(@NonNull View r9) {
        int r0 = R.id.guideline;
        Guideline r4 = (Guideline) androidx.viewbinding.b.a(r9, R.id.guideline);
        if (r4 == null) goto L15;
        r0 = R.id.guideline2;
        Guideline r5 = (Guideline) androidx.viewbinding.b.a(r9, R.id.guideline2);
        if (r5 == null) goto L15;
        r0 = R.id.iv_avatar;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r9, R.id.iv_avatar);
        if (r6 == null) goto L15;
        r0 = R.id.ivMic;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.ivMic);
        if (r7 == null) goto L15;
        r0 = R.id.ivRingBg;
        RoundImageView r8 = (RoundImageView) androidx.viewbinding.b.a(r9, R.id.ivRingBg);
        if (r8 == null) goto L15;
        return new i((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_round_mic_view, r3, false);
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
