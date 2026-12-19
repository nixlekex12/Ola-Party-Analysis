package com.yy.hiyo.channel.creator.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final FrameLayout a;

    @NonNull
    public final LinearLayout b;

    @NonNull
    public final ConstraintLayout c;

    @NonNull
    public final View d;

    @NonNull
    public final View f;

    @NonNull
    public final TextView g;

    private c(@NonNull FrameLayout r1, @NonNull LinearLayout r2, @NonNull ConstraintLayout r3, @NonNull View r4, @NonNull View r5, @NonNull TextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static c a(@NonNull View r9) {
        int r0 = R.id.conditionsLayout;
        LinearLayout r4 = (LinearLayout) androidx.viewbinding.b.a(r9, R.id.conditionsLayout);
        if (r4 == null) goto L15;
        r0 = R.id.content;
        ConstraintLayout r5 = (ConstraintLayout) androidx.viewbinding.b.a(r9, R.id.content);
        if (r5 == null) goto L15;
        r0 = R.id.divider1;
        View r6 = androidx.viewbinding.b.a(r9, R.id.divider1);
        if (r6 == null) goto L15;
        r0 = R.id.divider3;
        View r7 = androidx.viewbinding.b.a(r9, R.id.divider3);
        if (r7 == null) goto L15;
        r0 = R.id.title;
        TextView r8 = (TextView) androidx.viewbinding.b.a(r9, R.id.title);
        if (r8 == null) goto L15;
        return new c((FrameLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.create_family_themes_panel, r3, false);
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
