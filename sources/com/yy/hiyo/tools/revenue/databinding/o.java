package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class o implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYFrameLayout f;

    private o(@NonNull ConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYView r3, @NonNull YYTextView r4, @NonNull YYFrameLayout r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static o a(@NonNull View r8) {
        int r0 = R.id.arrowImg;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.arrowImg);
        if (r4 == null) goto L13;
        r0 = R.id.btnBgView;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r8, R.id.btnBgView);
        if (r5 == null) goto L13;
        r0 = R.id.contentTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.contentTv);
        if (r6 == null) goto L13;
        r0 = R.id.webContainer;
        YYFrameLayout r7 = (YYFrameLayout) androidx.viewbinding.b.a(r8, R.id.webContainer);
        if (r7 == null) goto L13;
        return new o((ConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_ad_remove_container, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
