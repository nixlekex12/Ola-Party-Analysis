package com.yy.hiyo.channel.plugins.radio.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private k(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static k a(@NonNull View r9) {
        int r0 = R.id.btn_to_pay;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.btn_to_pay);
        if (r4 == null) goto L15;
        r0 = R.id.root_background;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r9, R.id.root_background);
        if (r5 == null) goto L15;
        r0 = R.id.subtitle;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.subtitle);
        if (r6 == null) goto L15;
        r0 = R.id.tips_cost;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tips_cost);
        if (r7 == null) goto L15;
        r0 = R.id.title;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.title);
        if (r8 == null) goto L15;
        return new k((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_preview_block, r3, false);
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
