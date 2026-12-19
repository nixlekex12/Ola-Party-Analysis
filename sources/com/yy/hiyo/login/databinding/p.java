package com.yy.hiyo.login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements androidx.viewbinding.a {

    @NonNull
    private final FrameLayout a;

    @NonNull
    public final LinearLayout b;

    @NonNull
    public final TextView c;

    private p(@NonNull FrameLayout r1, @NonNull LinearLayout r2, @NonNull TextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static p a(@NonNull View r3) {
        int r0 = R.id.container;
        LinearLayout r1 = (LinearLayout) androidx.viewbinding.b.a(r3, R.id.container);
        if (r1 == null) goto L9;
        r0 = R.id.title;
        TextView r2 = (TextView) androidx.viewbinding.b.a(r3, R.id.title);
        if (r2 == null) goto L9;
        return new p((FrameLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.login_change_bind_phone_others_step_two_platform_panel, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public FrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
