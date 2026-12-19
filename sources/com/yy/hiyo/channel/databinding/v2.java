package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class v2 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYButton b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYProgressBar d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYView i;

    private v2(@NonNull YYConstraintLayout r1, @NonNull YYButton r2, @NonNull RecycleImageView r3, @NonNull YYProgressBar r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYView r8) {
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
    public static v2 a(@NonNull View r11) {
        int r0 = R.id.btnJump;
        YYButton r4 = (YYButton) androidx.viewbinding.b.a(r11, R.id.btnJump);
        if (r4 == null) goto L19;
        r0 = R.id.imIcon;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.imIcon);
        if (r5 == null) goto L19;
        r0 = R.id.tipProgressBar;
        YYProgressBar r6 = (YYProgressBar) androidx.viewbinding.b.a(r11, R.id.tipProgressBar);
        if (r6 == null) goto L19;
        r0 = R.id.tipProgressTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tipProgressTv);
        if (r7 == null) goto L19;
        r0 = R.id.tvDesc;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvDesc);
        if (r8 == null) goto L19;
        r0 = R.id.tvTitle;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvTitle);
        if (r9 == null) goto L19;
        r0 = R.id.viewBg;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r11, R.id.viewBg);
        if (r10 == null) goto L19;
        return new v2((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_face_tab_tips, r3, false);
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
