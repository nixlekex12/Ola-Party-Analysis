package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final FrameLayout b;

    @NonNull
    public final LinearLayout c;

    @NonNull
    public final View d;

    private a0(@NonNull ConstraintLayout r1, @NonNull FrameLayout r2, @NonNull LinearLayout r3, @NonNull View r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static a0 a(@NonNull View r4) {
        int r0 = R.id.animContainer;
        FrameLayout r1 = (FrameLayout) androidx.viewbinding.b.a(r4, R.id.animContainer);
        if (r1 == null) goto L11;
        r0 = R.id.animCountLayout;
        LinearLayout r2 = (LinearLayout) androidx.viewbinding.b.a(r4, R.id.animCountLayout);
        if (r2 == null) goto L11;
        r0 = R.id.centerOfAnim;
        View r3 = androidx.viewbinding.b.a(r4, R.id.centerOfAnim);
        if (r3 == null) goto L11;
        return new a0((ConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.pkgame_tool_anim, r3, false);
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
