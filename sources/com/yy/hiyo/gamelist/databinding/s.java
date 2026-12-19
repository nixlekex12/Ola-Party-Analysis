package com.yy.hiyo.gamelist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class s implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final YYTextView h;

    private s(@NonNull YYConstraintLayout r1, @NonNull YYFrameLayout r2, @NonNull YYConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull RecycleImageView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static s a(@NonNull View r10) {
        int r0 = R.id.layout_coin;
        YYFrameLayout r4 = (YYFrameLayout) androidx.viewbinding.b.a(r10, R.id.layout_coin);
        if (r4 == null) goto L17;
        r0 = R.id.layout_first_item;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r10, R.id.layout_first_item);
        if (r5 == null) goto L17;
        r0 = R.id.riv_first_icon;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.riv_first_icon);
        if (r6 == null) goto L17;
        r0 = R.id.riv_more_icon;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.riv_more_icon);
        if (r7 == null) goto L17;
        r0 = R.id.riv_second_icon;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.riv_second_icon);
        if (r8 == null) goto L17;
        r0 = R.id.tv_coin;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_coin);
        if (r9 == null) goto L17;
        return new s((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static s d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_operate_game, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
