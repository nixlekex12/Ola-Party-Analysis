package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class t implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private t(@NonNull YYConstraintLayout r1, @NonNull YYConstraintLayout r2, @NonNull YYTextView r3, @NonNull RoundImageView r4, @NonNull RecycleImageView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static t a(@NonNull View r8) {
        YYConstraintLayout r2 = (YYConstraintLayout) r8;
        int r0 = R.id.desc;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.desc);
        if (r3 == null) goto L15;
        r0 = R.id.leftIcon;
        RoundImageView r4 = (RoundImageView) androidx.viewbinding.b.a(r8, R.id.leftIcon);
        if (r4 == null) goto L15;
        r0 = R.id.leftSmallIcon;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.leftSmallIcon);
        if (r5 == null) goto L15;
        r0 = R.id.rightBtn;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.rightBtn);
        if (r6 == null) goto L15;
        r0 = R.id.title;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.title);
        if (r7 == null) goto L15;
        return new t(r2, r2, r3, r4, r5, r6, r7);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_float_notice_view, r3, false);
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
