package com.yy.hiyo.channel.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class d3 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final c3 b;

    @NonNull
    public final c3 c;

    @NonNull
    public final c3 d;

    private d3(@NonNull YYConstraintLayout r1, @NonNull c3 r2, @NonNull c3 r3, @NonNull c3 r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static d3 a(@NonNull View r4) {
        int r0 = R.id.avatar_first;
        View r1 = androidx.viewbinding.b.a(r4, R.id.avatar_first);
        if (r1 == null) goto L13;
        c3 r2 = c3.a(r1);
        View r3 = androidx.viewbinding.b.a(r4, R.id.avatar_second);
        if (r3 == null) goto L11;
        c3 r5 = c3.a(r3);
        View r6 = androidx.viewbinding.b.a(r4, R.id.avatar_third);
        if (r6 == null) goto L10;
        YYConstraintLayout r7 = (YYConstraintLayout) r4;
        return new d3(r7, r2, r5, c3.a(r6));
    L10:
        r0 = R.id.avatar_third;
        goto L13
    L11:
        r0 = R.id.avatar_second;
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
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
