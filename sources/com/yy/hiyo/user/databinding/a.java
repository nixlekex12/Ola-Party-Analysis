package com.yy.hiyo.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYSvgaImageView i;

    private a(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYSvgaImageView r8) {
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
    public static a a(@NonNull View r11) {
        int r0 = R.id.imgLeft;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.imgLeft);
        if (r4 == null) goto L19;
        r0 = R.id.imgRight;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.imgRight);
        if (r5 == null) goto L19;
        r0 = R.id.tvBtnGet;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvBtnGet);
        if (r6 == null) goto L19;
        r0 = R.id.tvIntroduceContent;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvIntroduceContent);
        if (r7 == null) goto L19;
        r0 = R.id.tvIntroduceTittle;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvIntroduceTittle);
        if (r8 == null) goto L19;
        r0 = R.id.tvTittle;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvTittle);
        if (r9 == null) goto L19;
        r0 = R.id.upgradeSvga;
        YYSvgaImageView r10 = (YYSvgaImageView) androidx.viewbinding.b.a(r11, R.id.upgradeSvga);
        if (r10 == null) goto L19;
        return new a((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_user_upgrade, r3, false);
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
