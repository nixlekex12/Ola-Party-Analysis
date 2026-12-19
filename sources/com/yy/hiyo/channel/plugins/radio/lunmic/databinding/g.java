package com.yy.hiyo.channel.plugins.radio.lunmic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.FlowLayout;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RoundImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final FlowLayout j;

    @NonNull
    public final YYTextView k;

    private g(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYLinearLayout r3, @NonNull RecycleImageView r4, @NonNull RoundImageView r5, @NonNull YYImageView r6, @NonNull YYTextView r7, @NonNull YYImageView r8, @NonNull FlowLayout r9, @NonNull YYTextView r10) {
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
    public static g a(@NonNull View r13) {
        int r0 = R.id.ageTv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.ageTv);
        if (r4 == null) goto L23;
        r0 = R.id.genderAndAgeLy;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.genderAndAgeLy);
        if (r5 == null) goto L23;
        r0 = R.id.genderIv;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.genderIv);
        if (r6 == null) goto L23;
        r0 = R.id.headerIcon;
        RoundImageView r7 = (RoundImageView) androidx.viewbinding.b.a(r13, R.id.headerIcon);
        if (r7 == null) goto L23;
        r0 = R.id.headerLogoIv;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.headerLogoIv);
        if (r8 == null) goto L23;
        r0 = R.id.headerLogoTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.headerLogoTv);
        if (r9 == null) goto L23;
        r0 = R.id.iconOperationIv;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.iconOperationIv);
        if (r10 == null) goto L23;
        r0 = R.id.medalsFlowLayout;
        FlowLayout r11 = (FlowLayout) androidx.viewbinding.b.a(r13, R.id.medalsFlowLayout);
        if (r11 == null) goto L23;
        r0 = R.id.nickname;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.nickname);
        if (r12 == null) goto L23;
        return new g((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_loop_mic_panel_tab_item, r3, false);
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
