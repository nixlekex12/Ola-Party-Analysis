package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes2.dex */
public final class o1 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYTextView f;

    private o1(@NonNull View r1, @NonNull YYView r2, @NonNull RecycleImageView r3, @NonNull RecycleImageView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static o1 a(@NonNull View r8) {
        int r0 = R.id.bgPalette;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r8, R.id.bgPalette);
        if (r4 == null) goto L13;
        r0 = R.id.iconCurColor;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.iconCurColor);
        if (r5 == null) goto L13;
        r0 = R.id.iconPalette;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.iconPalette);
        if (r6 == null) goto L13;
        r0 = R.id.tvPalette;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvPalette);
        if (r7 == null) goto L13;
        return new o1(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o1 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_item_paint_enter, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
