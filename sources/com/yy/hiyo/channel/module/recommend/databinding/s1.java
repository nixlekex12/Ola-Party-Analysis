package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class s1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final v1 b;

    @NonNull
    public final v1 c;

    @NonNull
    public final v1 d;

    private s1(@NonNull YYConstraintLayout r1, @NonNull v1 r2, @NonNull v1 r3, @NonNull v1 r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static s1 a(@NonNull View r4) {
        int r0 = R.id.itemOne;
        View r1 = androidx.viewbinding.b.a(r4, R.id.itemOne);
        if (r1 == null) goto L13;
        v1 r2 = v1.a(r1);
        View r3 = androidx.viewbinding.b.a(r4, R.id.itemThree);
        if (r3 == null) goto L11;
        v1 r5 = v1.a(r3);
        View r6 = androidx.viewbinding.b.a(r4, R.id.itemTwo);
        if (r6 == null) goto L10;
        YYConstraintLayout r7 = (YYConstraintLayout) r4;
        return new s1(r7, r2, r5, v1.a(r6));
    L10:
        r0 = R.id.itemTwo;
        goto L13
    L11:
        r0 = R.id.itemThree;
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_line_party_master, r3, false);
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
