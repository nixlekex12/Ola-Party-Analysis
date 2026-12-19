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
import com.yy.base.imageloader.view.RecycleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final FrameLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final LinearLayout c;

    @NonNull
    public final ConstraintLayout d;

    @NonNull
    public final View f;

    @NonNull
    public final View g;

    @NonNull
    public final TextView h;

    private d(@NonNull FrameLayout r1, @NonNull RecycleImageView r2, @NonNull LinearLayout r3, @NonNull ConstraintLayout r4, @NonNull View r5, @NonNull View r6, @NonNull TextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static d a(@NonNull View r10) {
        int r0 = R.id.backBtn;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.backBtn);
        if (r4 == null) goto L17;
        r0 = R.id.conditionsLayout;
        LinearLayout r5 = (LinearLayout) androidx.viewbinding.b.a(r10, R.id.conditionsLayout);
        if (r5 == null) goto L17;
        r0 = R.id.content;
        ConstraintLayout r6 = (ConstraintLayout) androidx.viewbinding.b.a(r10, R.id.content);
        if (r6 == null) goto L17;
        r0 = R.id.divider1;
        View r7 = androidx.viewbinding.b.a(r10, R.id.divider1);
        if (r7 == null) goto L17;
        r0 = R.id.divider3;
        View r8 = androidx.viewbinding.b.a(r10, R.id.divider3);
        if (r8 == null) goto L17;
        r0 = R.id.title;
        TextView r9 = (TextView) androidx.viewbinding.b.a(r10, R.id.title);
        if (r9 == null) goto L17;
        return new d((FrameLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.create_family_themes_second_panel, r3, false);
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
