package com.hago.android.discover.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final ConstraintLayout c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private d(@NonNull ConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull ConstraintLayout r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static d a(@NonNull View r8) {
        int r0 = R.id.closeIcon;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.closeIcon);
        if (r4 == null) goto L11;
        ConstraintLayout r5 = (ConstraintLayout) r8;
        r0 = R.id.openBtn;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.openBtn);
        if (r6 == null) goto L11;
        r0 = R.id.tips;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tips);
        if (r7 == null) goto L11;
        return new d(r5, r4, r5, r6, r7);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.discovery_link_apps_privacy_tips, r3, false);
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
