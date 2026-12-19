package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class k0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private k0(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static k0 a(@NonNull View r9) {
        int r0 = R.id.tvBtnOk;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvBtnOk);
        if (r4 == null) goto L15;
        r0 = R.id.tvTipOne;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvTipOne);
        if (r5 == null) goto L15;
        r0 = R.id.tvTipThree;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvTipThree);
        if (r6 == null) goto L15;
        r0 = R.id.tvTipTwo;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvTipTwo);
        if (r7 == null) goto L15;
        r0 = R.id.tvTitle;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvTitle);
        if (r8 == null) goto L15;
        return new k0((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k0 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static k0 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_party_master_help, r3, false);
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
