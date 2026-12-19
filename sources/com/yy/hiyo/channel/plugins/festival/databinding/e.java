package com.yy.hiyo.channel.plugins.festival.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final c b;

    @NonNull
    public final d c;

    private e(@NonNull View r1, @NonNull c r2, @NonNull d r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static e a(@NonNull View r3) {
        int r0 = R.id.lockedLayout;
        View r1 = androidx.viewbinding.b.a(r3, R.id.lockedLayout);
        if (r1 == null) goto L10;
        c r2 = c.a(r1);
        View r4 = androidx.viewbinding.b.a(r3, R.id.unlockLayout);
        if (r4 != null) goto L7;
        r0 = R.id.unlockLayout;
        goto L10
    L7:
        return new e(r3, r2, d.a(r4));
    L10:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_screen_custom_bg_view, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
