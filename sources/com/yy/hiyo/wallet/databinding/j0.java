package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class j0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYProgressBar f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private j0(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull RecycleImageView r4, @NonNull YYProgressBar r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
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
    public static j0 a(@NonNull View r11) {
        int r0 = R.id.bgView;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.bgView);
        if (r4 == null) goto L19;
        r0 = R.id.btn_action;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.btn_action);
        if (r5 == null) goto L19;
        r0 = R.id.giftImg;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.giftImg);
        if (r6 == null) goto L19;
        r0 = R.id.progressBar;
        YYProgressBar r7 = (YYProgressBar) androidx.viewbinding.b.a(r11, R.id.progressBar);
        if (r7 == null) goto L19;
        r0 = R.id.progressTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.progressTv);
        if (r8 == null) goto L19;
        r0 = R.id.timeDownTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.timeDownTv);
        if (r9 == null) goto L19;
        r0 = R.id.tv_desc;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tv_desc);
        if (r10 == null) goto L19;
        return new j0((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_gift_upgrade_decs_v2, r3, false);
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
