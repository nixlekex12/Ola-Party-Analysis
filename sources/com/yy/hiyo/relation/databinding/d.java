package com.yy.hiyo.relation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.banner.Banner;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final Banner b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private d(@NonNull YYConstraintLayout r1, @NonNull Banner r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static d a(@NonNull View r8) {
        int r0 = R.id.banner;
        Banner r4 = (Banner) androidx.viewbinding.b.a(r8, R.id.banner);
        if (r4 == null) goto L13;
        r0 = R.id.btnConfirm;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.btnConfirm);
        if (r5 == null) goto L13;
        r0 = R.id.tvSubTitle;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvSubTitle);
        if (r6 == null) goto L13;
        r0 = R.id.tvTitle;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvTitle);
        if (r7 == null) goto L13;
        return new d((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.friend_symbol_wear_guide_panel, r3, false);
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
