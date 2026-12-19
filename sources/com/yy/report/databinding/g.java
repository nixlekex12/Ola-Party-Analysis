package com.yy.report.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes10.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private g(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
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
    public static g a(@NonNull View r11) {
        int r0 = R.id.imgAvatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r11, R.id.imgAvatar);
        if (r4 == null) goto L19;
        r0 = R.id.tvAgree;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvAgree);
        if (r5 == null) goto L19;
        r0 = R.id.tvCancel;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvCancel);
        if (r6 == null) goto L19;
        r0 = R.id.tvClose;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvClose);
        if (r7 == null) goto L19;
        r0 = R.id.tvContent;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvContent);
        if (r8 == null) goto L19;
        r0 = R.id.tvNick;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvNick);
        if (r9 == null) goto L19;
        r0 = R.id.tvTittle;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvTittle);
        if (r10 == null) goto L19;
        return new g((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_sit_down_unbanned_apply_dialog, r3, false);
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
