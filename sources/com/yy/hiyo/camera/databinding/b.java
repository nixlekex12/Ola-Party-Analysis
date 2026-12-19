package com.yy.hiyo.camera.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.hiyo.camera.album.views.MyViewPager;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final c b;

    @NonNull
    public final YYRelativeLayout c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final MyViewPager f;

    private b(@NonNull YYRelativeLayout r1, @NonNull c r2, @NonNull YYRelativeLayout r3, @NonNull YYImageView r4, @NonNull MyViewPager r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static b a(@NonNull View r8) {
        int r0 = R.id.bottom_actions;
        View r1 = androidx.viewbinding.b.a(r8, R.id.bottom_actions);
        if (r1 == null) goto L11;
        c r4 = c.a(r1);
        YYRelativeLayout r5 = (YYRelativeLayout) r8;
        r0 = R.id.top_shadow;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.top_shadow);
        if (r6 == null) goto L11;
        r0 = R.id.view_pager;
        MyViewPager r7 = (MyViewPager) androidx.viewbinding.b.a(r8, R.id.view_pager);
        if (r7 == null) goto L11;
        return new b(r5, r4, r5, r6, r7);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.activity_medium, r3, false);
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
