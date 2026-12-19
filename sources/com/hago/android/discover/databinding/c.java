package com.hago.android.discover.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final FrameLayout a;

    @NonNull
    public final View b;

    @NonNull
    public final TextView c;

    @NonNull
    public final Space d;

    @NonNull
    public final TextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final RecycleImageView i;

    private c(@NonNull FrameLayout r1, @NonNull View r2, @NonNull TextView r3, @NonNull Space r4, @NonNull TextView r5, @NonNull YYTextView r6, @NonNull RecycleImageView r7, @NonNull RecycleImageView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static c a(@NonNull View r10) {
        int r0 = R.id.background;
        View r3 = androidx.viewbinding.b.a(r10, R.id.background);
        if (r3 == null) goto L19;
        r0 = R.id.bottomContent;
        TextView r4 = (TextView) androidx.viewbinding.b.a(r10, R.id.bottomContent);
        if (r4 == null) goto L19;
        r0 = R.id.bottomSpace;
        Space r5 = (Space) androidx.viewbinding.b.a(r10, R.id.bottomSpace);
        if (r5 == null) goto L19;
        r0 = R.id.centerContent;
        TextView r6 = (TextView) androidx.viewbinding.b.a(r10, R.id.centerContent);
        if (r6 == null) goto L19;
        r0 = R.id.okBtn;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.okBtn);
        if (r7 == null) goto L19;
        r0 = R.id.rightCloseIcon;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.rightCloseIcon);
        if (r8 == null) goto L19;
        r0 = R.id.topCenterIcon;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.topCenterIcon);
        if (r9 == null) goto L19;
        return new c((FrameLayout) r10, r3, r4, r5, r6, r7, r8, r9);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.discover_rank_list_dialog, r3, false);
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
