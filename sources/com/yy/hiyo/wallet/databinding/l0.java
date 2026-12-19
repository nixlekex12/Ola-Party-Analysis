package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class l0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYTextView f;

    private l0(@NonNull YYConstraintLayout r1, @NonNull YYFrameLayout r2, @NonNull YYImageView r3, @NonNull YYImageView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static l0 a(@NonNull View r8) {
        int r0 = R.id.flClose;
        YYFrameLayout r4 = (YYFrameLayout) androidx.viewbinding.b.a(r8, R.id.flClose);
        if (r4 == null) goto L13;
        r0 = R.id.ivClose;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.ivClose);
        if (r5 == null) goto L13;
        r0 = R.id.ivImage;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.ivImage);
        if (r6 == null) goto L13;
        r0 = R.id.tvCountdown;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvCountdown);
        if (r7 == null) goto L13;
        return new l0((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_lc_ad, r3, false);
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
