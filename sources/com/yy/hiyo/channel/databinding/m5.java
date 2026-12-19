package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class m5 implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYFrameLayout c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYView h;

    private m5(@NonNull YYFrameLayout r1, @NonNull YYView r2, @NonNull YYFrameLayout r3, @NonNull RecycleImageView r4, @NonNull YYView r5, @NonNull YYView r6, @NonNull YYView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static m5 a(@NonNull View r10) {
        int r0 = R.id.collapsedBtn;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r10, R.id.collapsedBtn);
        if (r4 == null) goto L15;
        YYFrameLayout r5 = (YYFrameLayout) r10;
        r0 = R.id.dragBarIndicator;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.dragBarIndicator);
        if (r6 == null) goto L15;
        r0 = R.id.dragBarNewBg;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r10, R.id.dragBarNewBg);
        if (r7 == null) goto L15;
        r0 = R.id.dragBarView;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r10, R.id.dragBarView);
        if (r8 == null) goto L15;
        r0 = R.id.expandBtn;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r10, R.id.expandBtn);
        if (r9 == null) goto L15;
        return new m5(r5, r4, r5, r6, r7, r8, r9);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m5 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_channel_public_screen_drag_bar, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
