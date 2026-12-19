package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.tools.revenue.cp.privilege.ui.CpMicEffectPreviewViewpager;

/* JADX INFO: loaded from: classes9.dex */
public final class q implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final CpMicEffectPreviewViewpager j;

    @NonNull
    public final YYTextView k;

    private q(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull YYTextView r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull RecycleImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull CpMicEffectPreviewViewpager r9, @NonNull YYTextView r10) {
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
    }

    @NonNull
    public static q a(@NonNull View r13) {
        int r0 = R.id.bgImg;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.bgImg);
        if (r4 == null) goto L23;
        r0 = R.id.contentTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.contentTv);
        if (r5 == null) goto L23;
        r0 = R.id.giftImg1;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.giftImg1);
        if (r6 == null) goto L23;
        r0 = R.id.giftImg2;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.giftImg2);
        if (r7 == null) goto L23;
        r0 = R.id.giftImg3;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.giftImg3);
        if (r8 == null) goto L23;
        r0 = R.id.giftPreviewTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.giftPreviewTv);
        if (r9 == null) goto L23;
        r0 = R.id.okTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.okTv);
        if (r10 == null) goto L23;
        r0 = R.id.previewVp;
        CpMicEffectPreviewViewpager r11 = (CpMicEffectPreviewViewpager) androidx.viewbinding.b.a(r13, R.id.previewVp);
        if (r11 == null) goto L23;
        r0 = R.id.tittleTv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tittleTv);
        if (r12 == null) goto L23;
        return new q((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_cp_mic_effect_dialog, r3, false);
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
