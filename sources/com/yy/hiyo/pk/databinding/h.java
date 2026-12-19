package com.yy.hiyo.pk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final c0 b;

    @NonNull
    public final c0 c;

    private h(@NonNull YYConstraintLayout r1, @NonNull c0 r2, @NonNull c0 r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static h a(@NonNull View r3) {
        int r0 = R.id.oppentFollow;
        View r1 = androidx.viewbinding.b.a(r3, R.id.oppentFollow);
        if (r1 == null) goto L10;
        c0 r2 = c0.a(r1);
        View r4 = androidx.viewbinding.b.a(r3, R.id.ownerFollow);
        if (r4 == null) goto L8;
        YYConstraintLayout r5 = (YYConstraintLayout) r3;
        return new h(r5, r2, c0.a(r4));
    L8:
        r0 = R.id.ownerFollow;
    L10:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_pk_follow, r3, false);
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
