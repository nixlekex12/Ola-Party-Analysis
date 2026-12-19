package com.yy.hiyo.camera.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final c b;

    @NonNull
    public final YYRelativeLayout c;

    @NonNull
    public final YYFrameLayout d;

    @NonNull
    public final YYImageView f;

    private q(@NonNull YYRelativeLayout r1, @NonNull c r2, @NonNull YYRelativeLayout r3, @NonNull YYFrameLayout r4, @NonNull YYImageView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static q a(@NonNull View r8) {
        int r0 = R.id.bottom_actions;
        View r1 = androidx.viewbinding.b.a(r8, R.id.bottom_actions);
        if (r1 == null) goto L11;
        c r4 = c.a(r1);
        YYRelativeLayout r5 = (YYRelativeLayout) r8;
        r0 = R.id.fragment_placeholder;
        YYFrameLayout r6 = (YYFrameLayout) androidx.viewbinding.b.a(r8, R.id.fragment_placeholder);
        if (r6 == null) goto L11;
        r0 = R.id.top_shadow;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.top_shadow);
        if (r7 == null) goto L11;
        return new q(r5, r4, r5, r6, r7);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.fragment_holder, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
