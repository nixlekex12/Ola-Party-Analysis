package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.legacy.widget.Space;
import com.duowan.hiyo.dress.innner.business.mall.widget.DressItemTimeout;
import com.duowan.hiyo.dress.innner.business.paint.ui.TabPaletteEnterView;
import com.duowan.hiyo.dress.innner.business.shopcart.DressLabelView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class a2 implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final Space b;

    @NonNull
    public final Space c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final Space f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final DressLabelView h;

    @NonNull
    public final TabPaletteEnterView i;

    @NonNull
    public final Space j;

    @NonNull
    public final DressItemTimeout k;

    private a2(@NonNull ConstraintLayout r1, @NonNull Space r2, @NonNull Space r3, @NonNull RecycleImageView r4, @NonNull Space r5, @NonNull RecycleImageView r6, @NonNull DressLabelView r7, @NonNull TabPaletteEnterView r8, @NonNull Space r9, @NonNull DressItemTimeout r10) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
    }

    @NonNull
    public static a2 a(@NonNull View r13) {
        int r0 = R.id.bottomHeight;
        Space r4 = (Space) androidx.viewbinding.b.a(r13, R.id.bottomHeight);
        if (r4 == null) goto L23;
        r0 = R.id.bottomSpace;
        Space r5 = (Space) androidx.viewbinding.b.a(r13, R.id.bottomSpace);
        if (r5 == null) goto L23;
        r0 = R.id.dressIcon;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.dressIcon);
        if (r6 == null) goto L23;
        r0 = R.id.endSpace;
        Space r7 = (Space) androidx.viewbinding.b.a(r13, R.id.endSpace);
        if (r7 == null) goto L23;
        r0 = R.id.isBuyIcon;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r13, R.id.isBuyIcon);
        if (r8 == null) goto L23;
        r0 = R.id.label;
        DressLabelView r9 = (DressLabelView) androidx.viewbinding.b.a(r13, R.id.label);
        if (r9 == null) goto L23;
        r0 = R.id.palette;
        TabPaletteEnterView r10 = (TabPaletteEnterView) androidx.viewbinding.b.a(r13, R.id.palette);
        if (r10 == null) goto L23;
        r0 = R.id.startSpace;
        Space r11 = (Space) androidx.viewbinding.b.a(r13, R.id.startSpace);
        if (r11 == null) goto L23;
        r0 = R.id.timeOutText;
        DressItemTimeout r12 = (DressItemTimeout) androidx.viewbinding.b.a(r13, R.id.timeOutText);
        if (r12 == null) goto L23;
        return new a2((ConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.mall_list_wardrobe_item_view, r3, false);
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
